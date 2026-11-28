package Ra;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class a extends com.apple.android.music.common.C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int b(int r1) {
            r0 = this;
            r0 = 17
            if (r1 != r0) goto L8
            r0 = 2131560216(0x7f0d0718, float:1.8745798E38)
            return r0
        L8:
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r1 != r0) goto L10
            r0 = 2131560269(0x7f0d074d, float:1.8745906E38)
            return r0
        L10:
            r0 = 2131560264(0x7f0d0748, float:1.8745895E38)
            return r0
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            int r0 = r2.getContentType()
            if (r0 != 0) goto L9
            r0 = 10001(0x2711, float:1.4014E-41)
            return r0
        L9:
            int r0 = r2.getContentType()
            return r0
    }
}
