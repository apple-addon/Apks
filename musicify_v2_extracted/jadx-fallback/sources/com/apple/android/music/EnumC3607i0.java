package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC3607i0 extends java.lang.Enum<com.apple.android.music.EnumC3607i0> {
    private static final /* synthetic */ com.apple.android.music.EnumC3607i0[] $VALUES = null;
    public static final com.apple.android.music.EnumC3607i0 CIRCLE = null;
    public static final com.apple.android.music.EnumC3607i0 SQUARE = null;

    static {
            com.apple.android.music.i0 r0 = new com.apple.android.music.i0
            java.lang.String r1 = "CIRCLE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.EnumC3607i0.CIRCLE = r0
            com.apple.android.music.i0 r1 = new com.apple.android.music.i0
            java.lang.String r2 = "SQUARE"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.EnumC3607i0.SQUARE = r1
            com.apple.android.music.i0[] r0 = new com.apple.android.music.EnumC3607i0[]{r0, r1}
            com.apple.android.music.EnumC3607i0.$VALUES = r0
            return
    }

    public EnumC3607i0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.EnumC3607i0 a(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.AppleCurator
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.AppleCurator r1 = (com.apple.android.music.mediaapi.models.AppleCurator) r1
            com.apple.android.music.model.Editor$BrandType r1 = r1.getAppleCuratorKind()
            com.apple.android.music.model.Editor$BrandType r0 = com.apple.android.music.model.Editor.BrandType.CURATOR
            if (r1 != r0) goto L11
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.CIRCLE
            return r1
        L11:
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.SQUARE
            return r1
        L14:
            int r1 = r1.getContentType()
            r0 = 6
            if (r1 == r0) goto L2a
            r0 = 11
            if (r1 == r0) goto L2a
            r0 = 37
            if (r1 == r0) goto L2a
            r0 = 45
            if (r1 == r0) goto L2a
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.SQUARE
            return r1
        L2a:
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.CIRCLE
            return r1
    }

    public static com.apple.android.music.EnumC3607i0 e(com.apple.android.music.model.CollectionItemView r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.extensions.DelegatingCollectionItemView
            if (r0 == 0) goto La
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r1 = (com.apple.android.music.model.extensions.DelegatingCollectionItemView) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.getDelegate()
        La:
            boolean r0 = r1 instanceof com.apple.android.music.model.Editor
            if (r0 == 0) goto L1e
            com.apple.android.music.model.Editor r1 = (com.apple.android.music.model.Editor) r1
            com.apple.android.music.model.Editor$BrandType r1 = r1.getBrandType()
            com.apple.android.music.model.Editor$BrandType r0 = com.apple.android.music.model.Editor.BrandType.CURATOR
            if (r1 != r0) goto L1b
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.CIRCLE
            return r1
        L1b:
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.SQUARE
            return r1
        L1e:
            int r1 = r1.getContentType()
            r0 = 6
            if (r1 == r0) goto L34
            r0 = 11
            if (r1 == r0) goto L34
            r0 = 37
            if (r1 == r0) goto L34
            r0 = 45
            if (r1 == r0) goto L34
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.SQUARE
            return r1
        L34:
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.CIRCLE
            return r1
    }

    public static com.apple.android.music.EnumC3607i0 valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.i0> r0 = com.apple.android.music.EnumC3607i0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.i0 r1 = (com.apple.android.music.EnumC3607i0) r1
            return r1
    }

    public static com.apple.android.music.EnumC3607i0[] values() {
            com.apple.android.music.i0[] r0 = com.apple.android.music.EnumC3607i0.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.i0[] r0 = (com.apple.android.music.EnumC3607i0[]) r0
            return r0
    }
}
