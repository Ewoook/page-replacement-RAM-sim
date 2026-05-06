import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Parametry symulacji
        int sequenceLength = 1000; // Długość ciągu odwołań (min. 1000)
        int maxPages = 50;         // Rozmiar pamięci wirtualnej (z ilu stron korzysta proces)
        int[] frameSizes = {3, 5, 10, 20}; // Różne rozmiary pamięci fizycznej (RAM)

        System.out.println("=== SYMULACJA ZASTĘPOWANIA STRON ===");
        System.out.println("Długość ciągu odwołań: " + sequenceLength);
        System.out.println("Zakres stron: od 0 do " + (maxPages - 1));
        System.out.println("Generowanie z uwzględnieniem ZASADY LOKALNOŚCI...\n");

        List<Integer> referenceString = PageGenerator.generateReferenceString(sequenceLength, maxPages);

        System.out.printf("%-10s | %-6s | %-6s | %-6s | %-6s | %-6s\n", "Ramki", "FIFO", "LRU", "SCA", "RAND", "OPT");
        System.out.println("-------------------------------------------------------------");

        for (int frames : frameSizes) {

            PageReplacer fifo = new PageFIFO(referenceString, frames);
            fifo.runSimulation();

            PageReplacer lru = new PageLRU(referenceString, frames);
            lru.runSimulation();

            PageReplacer sca = new PageSCA(referenceString, frames);
            sca.runSimulation();

            PageReplacer rand = new PageRAND(referenceString, frames);
            rand.runSimulation();

            PageReplacer opt = new PageOPT(referenceString, frames);
            opt.runSimulation();

            System.out.printf("%-10d | %-6d | %-6d | %-6d | %-6d | %-6d\n",
                    frames,
                    fifo.getPageFaults(),
                    lru.getPageFaults(),
                    sca.getPageFaults(),
                    rand.getPageFaults(),
                    opt.getPageFaults());
        }
        System.out.println("-------------------------------------------------------------");
        System.out.println("* OPT jest algorytmem teoretycznym (niemożliwym do realizacji), służącym jako punkt odniesienia.");
    }
}