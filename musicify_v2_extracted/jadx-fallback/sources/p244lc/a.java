package p244lc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.apple.android.music.common.C3568x {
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
            r1 = 4
            r0 = 2131559318(0x7f0d0396, float:1.8743977E38)
            if (r2 == r1) goto Ld
            r1 = 5
            if (r2 == r1) goto Ld
            r1 = 2131560316(0x7f0d077c, float:1.8746E38)
            return r1
        Ld:
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = r2.getContentType()
            r1 = 1
            if (r0 == r1) goto L1e
            r1 = 2
            if (r0 == r1) goto L1c
            r1 = 9
            if (r0 == r1) goto L1e
            r1 = 14
            if (r0 == r1) goto L1c
            r1 = 36
            if (r0 == r1) goto L1e
            r1 = 42
            if (r0 == r1) goto L1e
            r0 = 4
            return r0
        L1c:
            r0 = 5
            return r0
        L1e:
            r0 = 3
            return r0
    }
}
