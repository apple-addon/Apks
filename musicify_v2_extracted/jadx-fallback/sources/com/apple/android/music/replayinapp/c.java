package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements p308oi.r<X.K, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.internals.Comparison> f48503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f48504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<android.graphics.Bitmap> f48506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<android.graphics.Bitmap> f48507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f48508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<com.apple.android.music.replayinapp.a, kotlin.Unit> f48509g;

    public c(java.util.List<com.apple.android.music.mediaapi.models.internals.Comparison> r1, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r2, int r3, java.util.List<android.graphics.Bitmap> r4, java.util.List<android.graphics.Bitmap> r5, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r6, p308oi.l<? super com.apple.android.music.replayinapp.a, kotlin.Unit> r7) {
            r0 = this;
            r0.<init>()
            r0.f48503a = r1
            r0.f48504b = r2
            r0.f48505c = r3
            r0.f48506d = r4
            r0.f48507e = r5
            r0.f48508f = r6
            r0.f48509g = r7
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(X.K r12, java.lang.Integer r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r11 = this;
            X.K r12 = (X.K) r12
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            r9 = r14
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r15 = (java.lang.Number) r15
            r15.intValue()
            java.lang.String r14 = "$this$HorizontalPager"
            kotlin.jvm.internal.l.g(r12, r14)
            java.util.List<com.apple.android.music.mediaapi.models.internals.Comparison> r12 = r11.f48503a
            java.lang.Object r12 = r12.get(r13)
            com.apple.android.music.mediaapi.models.internals.Comparison r12 = (com.apple.android.music.mediaapi.models.internals.Comparison) r12
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r13 = r11.f48504b
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r13 = r13.iterator()
        L2a:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L3c
            java.lang.Object r15 = r13.next()
            boolean r0 = r15 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r0 == 0) goto L2a
            r14.add(r15)
            goto L2a
        L3c:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r14 = r14.iterator()
        L45:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L64
            java.lang.Object r15 = r14.next()
            r0 = r15
            com.apple.android.music.mediaapi.models.MusicSummaries r0 = (com.apple.android.music.mediaapi.models.MusicSummaries) r0
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = r12.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L45
            r13.add(r15)
            goto L45
        L64:
            int r14 = r13.size()
            r15 = 2
            if (r14 != r15) goto Lb9
            r14 = 0
            java.lang.Object r14 = r13.get(r14)
            r2 = r14
            com.apple.android.music.mediaapi.models.MusicSummaries r2 = (com.apple.android.music.mediaapi.models.MusicSummaries) r2
            r14 = 1
            java.lang.Object r13 = r13.get(r14)
            r3 = r13
            com.apple.android.music.mediaapi.models.MusicSummaries r3 = (com.apple.android.music.mediaapi.models.MusicSummaries) r3
            java.lang.String r0 = r12.getTitle()
            java.lang.String r1 = r12.getType()
            r13 = 1871512681(0x6f8d0469, float:8.728544E28)
            r9.P(r13)
            boolean r13 = r9.C(r12)
            oi.l<com.apple.android.music.replayinapp.a, kotlin.Unit> r14 = r11.f48509g
            boolean r15 = r9.O(r14)
            r13 = r13 | r15
            java.lang.Object r15 = r9.A()
            if (r13 != 0) goto L9e
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r13) goto La7
        L9e:
            Ta.Y r15 = new Ta.Y
            r13 = 3
            r15.<init>(r12, r13, r14)
            r9.t(r15)
        La7:
            r8 = r15
            oi.a r8 = (p308oi.a) r8
            r9.J()
            java.util.List<android.graphics.Bitmap> r5 = r11.f48506d
            java.util.List<android.graphics.Bitmap> r6 = r11.f48507e
            oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r7 = r11.f48508f
            int r4 = r11.f48505c
            r10 = 0
            p456wa.C6703v.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        Lb9:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
