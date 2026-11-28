package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8950r {

    /* JADX INFO: renamed from: a */
    public static final C8948q f31206a = new C8948q();

    /* JADX INFO: renamed from: b */
    public static final AbstractC8946p<?> f31207b;

    static {
        AbstractC8946p<?> abstractC8946p;
        C8921c0 c8921c0 = C8921c0.f31102c;
        try {
            abstractC8946p = (AbstractC8946p) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC8946p = null;
        }
        f31207b = abstractC8946p;
    }
}
