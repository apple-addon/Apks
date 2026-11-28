package p020Ak;

/* JADX INFO: renamed from: Ak.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0172A {

    /* JADX INFO: renamed from: a */
    public static final C0173B f546a;

    /* JADX INFO: renamed from: b */
    public static final C0185c f547b;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f546a = new C0173B();
            f547b = new C0185c();
        } else if (!property.equals("Dalvik")) {
            f546a = new C0173B.b();
            f547b = new C0185c.a();
        } else {
            new ExecutorC0183a();
            f546a = new C0173B.a();
            f547b = new C0185c.a();
        }
    }
}
