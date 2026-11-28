package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.String> f4080a;

    public f(kotlin.jvm.internal.F<java.lang.String> r1) {
            r0 = this;
            r0.<init>()
            r0.f4080a = r1
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r2) {
            r1 = this;
            com.apple.android.music.metrics.f$d r2 = (com.apple.android.music.metrics.f.d) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r2.a()
            kotlin.jvm.internal.F<java.lang.String> r1 = r1.f4080a
            r1.f62969a = r2
            java.lang.String r0 = "UNKNOWN"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L35
            T r2 = r1.f62969a
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "IWLAN"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L24
            goto L35
        L24:
            T r2 = r1.f62969a
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "LTE"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L34
            java.lang.String r2 = "4G"
            r1.f62969a = r2
        L34:
            return
        L35:
            java.lang.String r2 = ""
            r1.f62969a = r2
            return
    }
}
