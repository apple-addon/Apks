package M2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.n implements p308oi.a<android.content.SharedPreferences> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f11963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f11964b;

    public a(android.content.Context r1, java.lang.String r2) {
            r0 = this;
            r0.f11963a = r1
            r0.f11964b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final android.content.SharedPreferences invoke() {
            r2 = this;
            r0 = 0
            android.content.Context r1 = r2.f11963a
            java.lang.String r2 = r2.f11964b
            android.content.SharedPreferences r2 = r1.getSharedPreferences(r2, r0)
            java.lang.String r0 = "context.getSharedPrefere…me, Context.MODE_PRIVATE)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
