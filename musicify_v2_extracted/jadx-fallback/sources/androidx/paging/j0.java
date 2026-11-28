package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.n implements p308oi.l<androidx.paging.n0<java.lang.Object>, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p425ui.f f32777a;

    public j0(p425ui.f r1) {
            r0 = this;
            r0.f32777a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(androidx.paging.n0<java.lang.Object> r6) {
            r5 = this;
            androidx.paging.n0 r6 = (androidx.paging.n0) r6
            java.lang.String r0 = "stash"
            kotlin.jvm.internal.l.g(r6, r0)
            int[] r6 = r6.f32826a
            int r0 = r6.length
            r1 = 0
            r2 = r1
        Lc:
            if (r2 >= r0) goto L1d
            r3 = r6[r2]
            ui.f r4 = r5.f32777a
            boolean r3 = r4.g(r3)
            if (r3 == 0) goto L1a
            r1 = 1
            goto L1d
        L1a:
            int r2 = r2 + 1
            goto Lc
        L1d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            return r5
    }
}
