package ad;

/* JADX INFO: renamed from: ad.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8485e {

    /* JADX INFO: renamed from: ad.e$a */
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

        /* JADX INFO: renamed from: a */
        public final boolean m10995a() {
            return this.isComplete;
        }
    }

    /* JADX INFO: renamed from: b */
    boolean mo10985b();

    /* JADX INFO: renamed from: c */
    boolean mo10986c(InterfaceC8484d interfaceC8484d);

    /* JADX INFO: renamed from: d */
    boolean mo10987d(InterfaceC8484d interfaceC8484d);

    /* JADX INFO: renamed from: e */
    void mo10988e(InterfaceC8484d interfaceC8484d);

    InterfaceC8485e getRoot();

    /* JADX INFO: renamed from: h */
    void mo10991h(InterfaceC8484d interfaceC8484d);

    /* JADX INFO: renamed from: i */
    boolean mo10992i(InterfaceC8484d interfaceC8484d);
}
