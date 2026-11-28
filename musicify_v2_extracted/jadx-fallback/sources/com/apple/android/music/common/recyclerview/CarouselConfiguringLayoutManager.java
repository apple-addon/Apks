package com.apple.android.music.common.recyclerview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$n;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselConfiguringLayoutManager extends androidx.recyclerview.widget.RecyclerView.n {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final float f41713M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f41714Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f41715T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f41716U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f41717V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f41718W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final java.lang.Integer f41719X;

    public CarouselConfiguringLayoutManager(float r8, android.content.Context r9) {
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r9, r0)
            r4 = 0
            r5 = 0
            r6 = 508(0x1fc, float:7.12E-43)
            r1 = r7
            r3 = r8
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public CarouselConfiguringLayoutManager(android.content.Context r1, float r2, int r3, int r4, int r5, int r6, int r7, java.lang.Integer r8, R6.b r9) {
            r0 = this;
            java.lang.String r9 = "context"
            kotlin.jvm.internal.l.g(r1, r9)
            r0.<init>()
            r0.f41713M = r2
            r0.f41714Q = r3
            r0.f41715T = r4
            r0.f41716U = r5
            r0.f41717V = r6
            r0.f41718W = r7
            r0.f41719X = r8
            r2 = -1
            if (r7 != r2) goto L37
            boolean r4 = com.apple.android.music.utils.f1.j(r1)
            r6 = 2131166195(0x7f0703f3, float:1.7946628E38)
            if (r4 == 0) goto L2b
            android.content.res.Resources r4 = r1.getResources()
            int r4 = r4.getDimensionPixelSize(r6)
            goto L35
        L2b:
            android.content.res.Resources r4 = r1.getResources()
            int r4 = r4.getDimensionPixelSize(r6)
            int r4 = r4 / 2
        L35:
            r0.f41718W = r4
        L37:
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            if (r3 != r2) goto L46
            android.content.res.Resources r3 = r1.getResources()
            int r3 = r3.getDimensionPixelSize(r4)
            r0.f41714Q = r3
        L46:
            if (r5 != r2) goto L52
            android.content.res.Resources r2 = r1.getResources()
            int r2 = r2.getDimensionPixelSize(r4)
            r0.f41716U = r2
        L52:
            if (r8 != 0) goto L64
            android.content.res.Resources r1 = r1.getResources()
            int r1 = r1.getDimensionPixelSize(r4)
            int r1 = r1 / 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.f41719X = r1
        L64:
            return
    }

    public /* synthetic */ CarouselConfiguringLayoutManager(android.content.Context r11, float r12, int r13, java.lang.Integer r14, int r15) {
            r10 = this;
            r0 = r15 & 4
            if (r0 == 0) goto L5
            r13 = -1
        L5:
            r3 = r13
            r13 = r15 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto Lb
            r14 = 0
        Lb:
            r8 = r14
            r4 = 0
            r5 = -1
            r6 = 0
            r7 = -1
            r9 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final androidx.recyclerview.widget.RecyclerView.o F() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "This is a dummy layout used ONLY to provide padding and peek values for an epoxy Carousel. DO NOT USE AS A NORMAL LAYOUT MANAGER!"
            r1.<init>(r0)
            throw r1
    }
}
