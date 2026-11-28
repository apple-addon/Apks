package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        a(boolean z10) {
            this.isComplete = z10;
        }

        public final boolean a() {
            return this.isComplete;
        }
    }

    boolean b();

    boolean c(d dVar);

    boolean d(d dVar);

    void e(d dVar);

    e getRoot();

    void h(d dVar);

    boolean i(d dVar);
}
