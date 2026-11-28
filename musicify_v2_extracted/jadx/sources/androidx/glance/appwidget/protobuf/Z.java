package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f31260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y f31261b;

    static {
        X x10;
        d0 d0Var = d0.f31265c;
        try {
            x10 = (X) Class.forName("androidx.glance.appwidget.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            x10 = null;
        }
        f31260a = x10;
        f31261b = new Y();
    }
}
