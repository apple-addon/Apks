package p244lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class h extends com.apple.android.music.common.C3568x {
    @Override // com.apple.android.music.common.C3568x
    public int a(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            if (r1 == 0) goto L7
            int r1 = r1.getContentType()
            goto L8
        L7:
            r1 = 0
        L8:
            int r0 = r0.b(r1)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public int b(int r1) {
            r0 = this;
            r0 = 6
            if (r1 == r0) goto L26
            r0 = 27
            if (r1 == r0) goto L22
            r0 = 31
            if (r1 == r0) goto L1e
            r0 = 37
            if (r1 == r0) goto L26
            r0 = 38
            if (r1 == r0) goto L1a
            switch(r1) {
                case 10: goto L26;
                case 11: goto L26;
                case 12: goto L26;
                default: goto L16;
            }
        L16:
            r0 = 2131559318(0x7f0d0396, float:1.8743977E38)
            return r0
        L1a:
            r0 = 2131560274(0x7f0d0752, float:1.8745916E38)
            return r0
        L1e:
            r0 = 2131560309(0x7f0d0775, float:1.8745987E38)
            return r0
        L22:
            r0 = 2131560282(0x7f0d075a, float:1.8745932E38)
            return r0
        L26:
            r0 = 2131559319(0x7f0d0397, float:1.8743979E38)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            if (r2 == 0) goto L7
            int r0 = r2.getContentType()
            return r0
        L7:
            r0 = -1
            return r0
    }
}
