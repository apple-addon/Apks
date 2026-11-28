package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f25918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f25920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f25923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f25924h;

    public /* synthetic */ J(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2, com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.music.common.C3492t0 r4, int r5, java.lang.String r6, X8.m0 r7, java.lang.String r8) {
            r0 = this;
            r0.<init>()
            r0.f25917a = r1
            r0.f25918b = r2
            r0.f25919c = r3
            r0.f25920d = r4
            r0.f25921e = r5
            r0.f25922f = r6
            r0.f25923g = r7
            r0.f25924h = r8
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r11) {
            r10 = this;
            java.lang.String r0 = "327"
            java.lang.String r1 = r10.f25917a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r10.f25919c
            com.apple.android.music.common.t0 r2 = r10.f25920d
            int r3 = r10.f25921e
            java.lang.String r7 = r10.f25924h
            if (r0 == 0) goto L5b
            p7.a r4 = new p7.a
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r10.f25918b
            r5 = 0
            r4.<init>(r0, r5, r5)
            int r0 = r1.getContentType()
            r1 = 9
            if (r0 != r1) goto L2a
            com.apple.android.music.model.CollectionItemView r10 = r4.getItemAtIndex(r3)
            r2.a0(r10, r11, r3, r5)
            return
        L2a:
            java.lang.String r11 = r10.f25922f
            X8.m0 r10 = r10.f25923g
            if (r11 == 0) goto L4d
            int r0 = r11.length()
            if (r0 != 0) goto L37
            goto L4d
        L37:
            com.apple.android.music.model.CollectionItemView r5 = r4.getItemAtIndex(r3)
            e.i r6 = r10.f26051a
            android.util.Pair r10 = new android.util.Pair
            java.lang.String r0 = "sectionName"
            r10.<init>(r0, r11)
            android.util.Pair[] r9 = new android.util.Pair[]{r10}
            r8 = 0
            com.apple.android.music.player.L0.v(r4, r5, r6, r7, r8, r9)
            return
        L4d:
            com.apple.android.music.model.CollectionItemView r5 = r4.getItemAtIndex(r3)
            e.i r6 = r10.f26051a
            r10 = 0
            android.util.Pair[] r9 = new android.util.Pair[r10]
            r8 = 0
            com.apple.android.music.player.L0.v(r4, r5, r6, r7, r8, r9)
            return
        L5b:
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            java.lang.String r0 = "KEY_RECOMMENDATION_ID"
            r10.putString(r0, r7)
            kotlin.jvm.internal.l.d(r11)
            r2.j(r1, r11, r3, r10)
            return
    }
}
