package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends androidx.paging.e0.c<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.e0.d f32743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.e0<java.lang.Object> f32744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f32745c;

    public g0(androidx.paging.e0.d r1, androidx.paging.e0 r2, Nj.C1709l r3) {
            r0 = this;
            r0.f32743a = r1
            r0.f32744b = r2
            r0.f32745c = r3
            r0.<init>()
            return
    }

    @Override // androidx.paging.e0.c
    public final void a(java.util.List<? extends java.lang.Object> r12) {
            r11 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r12, r0)
            androidx.paging.e0$d r0 = r11.f32743a
            int r0 = r0.f32719a
            if (r0 != 0) goto Le
            r1 = 0
        Lc:
            r4 = r1
            goto L13
        Le:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto Lc
        L13:
            androidx.paging.e0<java.lang.Object> r1 = r11.f32744b
            boolean r1 = r1.d()
            Nj.l r11 = r11.f32745c
            if (r1 == 0) goto L2c
            androidx.paging.h$a r5 = new androidx.paging.h$a
            bi.x r6 = p042bi.x.f36258a
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r11.resumeWith(r5)
            return
        L2c:
            androidx.paging.h$a r2 = new androidx.paging.h$a
            int r1 = r12.size()
            int r1 = r1 + r0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r11.resumeWith(r2)
            return
    }
}
