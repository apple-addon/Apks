package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2895s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f31370a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC2894q<?> f31371b;

    static {
        AbstractC2894q<?> abstractC2894q;
        d0 d0Var = d0.f31265c;
        try {
            abstractC2894q = (AbstractC2894q) Class.forName("androidx.glance.appwidget.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC2894q = null;
        }
        f31371b = abstractC2894q;
    }
}
