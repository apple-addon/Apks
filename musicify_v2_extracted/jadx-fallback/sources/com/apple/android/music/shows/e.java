package com.apple.android.music.shows;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.apple.android.music.common.C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p244lc.c f50023d;

    public e(boolean r2) {
            r1 = this;
            r1.<init>()
            lc.c r0 = new lc.c
            r0.<init>()
            r1.f50023d = r0
            r1.f50022c = r2
            return
    }

    @Override // com.apple.android.music.common.C3568x
    public final int a(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            int r1 = r1.getContentType()
            int r0 = r0.b(r1)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r3) {
            r2 = this;
            r0 = 6
            if (r3 == r0) goto L46
            r0 = 30
            r1 = 2131559344(0x7f0d03b0, float:1.874403E38)
            if (r3 == r0) goto L45
            r0 = 27
            if (r3 == r0) goto L3c
            r0 = 28
            if (r3 == r0) goto L38
            r0 = 33
            if (r3 == r0) goto L34
            r0 = 34
            if (r3 == r0) goto L30
            switch(r3) {
                case 397: goto L2c;
                case 398: goto L28;
                case 399: goto L24;
                default: goto L1d;
            }
        L1d:
            lc.c r2 = r2.f50023d
            int r2 = r2.b(r3)
            return r2
        L24:
            r2 = 2131558936(0x7f0d0218, float:1.8743202E38)
            return r2
        L28:
            r2 = 2131559355(0x7f0d03bb, float:1.8744052E38)
            return r2
        L2c:
            r2 = 2131560328(0x7f0d0788, float:1.8746025E38)
            return r2
        L30:
            r2 = 2131560329(0x7f0d0789, float:1.8746027E38)
            return r2
        L34:
            r2 = 2131559343(0x7f0d03af, float:1.8744027E38)
            return r2
        L38:
            r2 = 2131560330(0x7f0d078a, float:1.874603E38)
            return r2
        L3c:
            boolean r2 = r2.f50022c
            if (r2 == 0) goto L41
            return r1
        L41:
            r2 = 2131560283(0x7f0d075b, float:1.8745934E38)
            return r2
        L45:
            return r1
        L46:
            r2 = 2131560253(0x7f0d073d, float:1.8745873E38)
            return r2
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r2, com.apple.android.music.model.CollectionItemView r3) {
            r1 = this;
            boolean r0 = r3 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto Lb
            lc.c r1 = r1.f50023d
            int r1 = r1.d(r2, r3)
            return r1
        Lb:
            if (r3 == 0) goto L12
            int r1 = r3.getContentType()
            return r1
        L12:
            r1 = 0
            return r1
    }
}
