public class FastPassGuest extends Guest {
        private boolean isGold;

        public FastPassGuest(String name, boolean isGold) {
            super(name);// Calls method to access name.
            this.isGold = isGold; // Defaults to not gold fast pass guest.
        }

        public boolean isGoldFastPass() {
            return isGold;
        }

        @Override
        public String toString() {
            return "FastPassGuest: " + getName() + ", Gold: " + isGoldFastPass();
        }
}
