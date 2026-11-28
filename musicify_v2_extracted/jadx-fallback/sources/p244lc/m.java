package p244lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends com.apple.android.music.common.C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int a(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            int r1 = r1.getContentType()
            int r0 = r0.b(r1)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r1) {
            r0 = this;
            r0 = 2
            if (r1 == r0) goto L12
            r0 = 4
            if (r1 == r0) goto Le
            r0 = 14
            if (r1 == r0) goto L12
            r0 = 2131559319(0x7f0d0397, float:1.8743979E38)
            return r0
        Le:
            r0 = 2131559318(0x7f0d0396, float:1.8743977E38)
            return r0
        L12:
            r0 = 2131559397(0x7f0d03e5, float:1.8744137E38)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = r2.getContentType()
            return r0
    }
}
