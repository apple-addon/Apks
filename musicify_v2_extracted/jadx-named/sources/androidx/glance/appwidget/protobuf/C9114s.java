package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9114s {

    /* JADX INFO: renamed from: a */
    public static final C9112r f31835a = new C9112r();

    /* JADX INFO: renamed from: b */
    public static final AbstractC9110q<?> f31836b;

    static {
        AbstractC9110q<?> abstractC9110q;
        C9085d0 c9085d0 = C9085d0.f31729c;
        try {
            abstractC9110q = (AbstractC9110q) Class.forName("androidx.glance.appwidget.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC9110q = null;
        }
        f31836b = abstractC9110q;
    }
}
