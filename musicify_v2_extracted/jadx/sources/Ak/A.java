package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0949c f573b;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f572a = new B();
            f573b = new C0949c();
        } else if (!property.equals("Dalvik")) {
            f572a = new B.b();
            f573b = new C0949c.a();
        } else {
            new ExecutorC0947a();
            f572a = new B.a();
            f573b = new C0949c.a();
        }
    }
}
