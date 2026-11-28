package p244lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends com.apple.android.music.common.C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int a(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            int r1 = r1.getContentType()
            int r0 = r0.b(r1)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int r2) {
            r1 = this;
            r1 = 2
            r0 = 2131559318(0x7f0d0396, float:1.8743977E38)
            if (r2 == r1) goto L14
            r1 = 4
            if (r2 == r1) goto L14
            r1 = 6
            if (r2 == r1) goto L10
            r1 = 2131558959(0x7f0d022f, float:1.8743249E38)
            return r1
        L10:
            r1 = 2131559396(0x7f0d03e4, float:1.8744135E38)
            return r1
        L14:
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = r2.getContentType()
            return r0
    }
}
