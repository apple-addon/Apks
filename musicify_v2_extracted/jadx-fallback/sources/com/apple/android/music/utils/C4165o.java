package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4165o extends Sh.a<O7.d> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f51348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O7.g f51349c;

    public C4165o(androidx.fragment.app.ActivityC2871t r1, O7.g r2) {
            r0 = this;
            r0.f51348b = r1
            r0.f51349c = r2
            r0.<init>()
            return
    }

    @Override // p522zh.k
    public final void b() {
            r3 = this;
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60595G
            r0.h(r2, r1)
            r3.d()
            return
    }

    @Override // p522zh.k
    public final void c(java.lang.Object r10) {
            r9 = this;
            O7.d r10 = (O7.d) r10
            java.lang.String r0 = "assetArtworkEvent"
            kotlin.jvm.internal.l.g(r10, r0)
            int r0 = r10.f14783a
            r1 = 2
            if (r0 != r1) goto L83
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            int r1 = r10.f14784b
            if (r1 <= 0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            androidx.fragment.app.t r4 = r9.f51348b
            r5 = 2132019111(0x7f1407a7, float:1.9676548E38)
            if (r2 == 0) goto L49
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            r7 = 2132018636(0x7f1405cc, float:1.9675584E38)
            java.lang.String r7 = r4.getString(r7)
            com.apple.android.music.utils.m r8 = new com.apple.android.music.utils.m
            r8.<init>(r9)
            r6.<init>(r7, r8)
            r3.add(r6)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r5 = r4.getString(r5)
            com.apple.android.music.utils.n r7 = new com.apple.android.music.utils.n
            O7.g r8 = r9.f51349c
            r7.<init>(r10, r8)
            r6.<init>(r5, r7)
            r3.add(r6)
            goto L5d
        L49:
            com.apple.android.music.commerce.fragments.b$d r10 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r5 = r4.getString(r5)
            com.apple.android.music.collection.mediaapi.fragment.V r6 = new com.apple.android.music.collection.mediaapi.fragment.V
            r6.<init>()
            r10.<init>(r5, r6)
            r3.add(r10)
            r9.d()
        L5d:
            r10 = r4
            com.apple.android.music.common.activity.BaseActivity r10 = (com.apple.android.music.common.activity.BaseActivity) r10
            r5 = 2132018268(0x7f14045c, float:1.9674838E38)
            java.lang.String r5 = r4.getString(r5)
            if (r2 == 0) goto L79
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2132018265(0x7f140459, float:1.9674832E38)
            java.lang.String r1 = r4.getString(r2, r1)
            goto L80
        L79:
            r1 = 2132018267(0x7f14045b, float:1.9674836E38)
            java.lang.String r1 = r4.getString(r1)
        L80:
            r10.n0(r5, r3, r1)
        L83:
            r10 = 4
            if (r0 != r10) goto L9b
            com.apple.android.music.utils.i r10 = com.apple.android.music.utils.C4153i.f51285a
            ja.Y r10 = p202ja.Y.f60604a
            r10.getClass()
            ja.E0 r10 = p202ja.Y.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.Y.f60595G
            r10.h(r2, r1)
            r9.d()
        L9b:
            if (r0 != 0) goto La0
            r9.d()
        La0:
            return
    }

    public final void d() {
            r1 = this;
            r1.dispose()
            com.apple.android.music.utils.o r0 = com.apple.android.music.utils.C4153i.f51287c
            if (r0 != r1) goto Lc
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            r1 = 0
            com.apple.android.music.utils.C4153i.f51287c = r1
        Lc:
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            r2.<init>()
            r2.a()
            r1.d()
            return
    }
}
