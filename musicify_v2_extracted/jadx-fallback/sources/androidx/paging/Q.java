package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends androidx.paging.O.b<java.lang.Object, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f32597a;

    public Q(Nj.C1709l r1) {
            r0 = this;
            r0.f32597a = r1
            r0.<init>()
            return
    }

    @Override // androidx.paging.O.b
    public final void a(java.util.List r7) {
            r6 = this;
            androidx.paging.h$a r0 = new androidx.paging.h$a
            int r1 = r7.size()
            int r5 = 0 - r1
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            Nj.l r6 = r6.f32597a
            r6.resumeWith(r0)
            return
    }
}
