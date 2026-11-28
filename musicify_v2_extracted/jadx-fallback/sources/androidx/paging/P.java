package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends androidx.paging.O.a<java.lang.Object, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f32596a;

    public P(Nj.C1709l r1, boolean r2) {
            r0 = this;
            r0.f32596a = r1
            r0.<init>()
            return
    }

    @Override // androidx.paging.O.a
    public final void a(java.util.List r8) {
            r7 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r8, r0)
            androidx.paging.h$a r1 = new androidx.paging.h$a
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 0
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            Nj.l r7 = r7.f32596a
            r7.resumeWith(r1)
            return
    }
}
