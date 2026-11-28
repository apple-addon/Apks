package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X extends kotlin.jvm.internal.n implements p308oi.l<java.lang.ref.WeakReference<p308oi.p<? super T4.D, ? super androidx.paging.AbstractC2950x, ? extends kotlin.Unit>>, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C2929b f20915a;

    public X(androidx.paging.C2929b r1) {
            r0 = this;
            r0.f20915a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(java.lang.ref.WeakReference<p308oi.p<? super T4.D, ? super androidx.paging.AbstractC2950x, ? extends kotlin.Unit>> r2) {
            r1 = this;
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r2.get()
            if (r0 == 0) goto L18
            java.lang.Object r2 = r2.get()
            androidx.paging.b r1 = r1.f20915a
            if (r2 != r1) goto L16
            goto L18
        L16:
            r1 = 0
            goto L19
        L18:
            r1 = 1
        L19:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
