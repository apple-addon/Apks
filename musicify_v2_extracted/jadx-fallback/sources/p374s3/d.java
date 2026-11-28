package p374s3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p374s3.a {
    public /* synthetic */ d(java.lang.Object r1) {
            r0 = this;
            s3.a$a r1 = p374s3.a.C0822a.f75177b
            r0.<init>(r1)
            return
    }

    public d(p374s3.a r2) {
            r1 = this;
            java.lang.String r0 = "initialExtras"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r2 = r2.f75176a
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.util.LinkedHashMap r1 = r1.f75176a
            r1.putAll(r2)
            return
    }

    @Override // p374s3.a
    public final <T> T a(s3.a.b<T> r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f75176a
            java.lang.Object r0 = r0.get(r1)
            return r0
    }
}
