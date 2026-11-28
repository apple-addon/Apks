package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum g extends java.lang.Enum<com.bumptech.glide.g> {
    private static final /* synthetic */ com.bumptech.glide.g[] $VALUES = null;
    public static final com.bumptech.glide.g HIGH = null;
    public static final com.bumptech.glide.g IMMEDIATE = null;
    public static final com.bumptech.glide.g LOW = null;
    public static final com.bumptech.glide.g NORMAL = null;

    static {
            com.bumptech.glide.g r0 = new com.bumptech.glide.g
            java.lang.String r1 = "IMMEDIATE"
            r2 = 0
            r0.<init>(r1, r2)
            com.bumptech.glide.g.IMMEDIATE = r0
            com.bumptech.glide.g r1 = new com.bumptech.glide.g
            java.lang.String r2 = "HIGH"
            r3 = 1
            r1.<init>(r2, r3)
            com.bumptech.glide.g.HIGH = r1
            com.bumptech.glide.g r2 = new com.bumptech.glide.g
            java.lang.String r3 = "NORMAL"
            r4 = 2
            r2.<init>(r3, r4)
            com.bumptech.glide.g.NORMAL = r2
            com.bumptech.glide.g r3 = new com.bumptech.glide.g
            java.lang.String r4 = "LOW"
            r5 = 3
            r3.<init>(r4, r5)
            com.bumptech.glide.g.LOW = r3
            com.bumptech.glide.g[] r0 = new com.bumptech.glide.g[]{r0, r1, r2, r3}
            com.bumptech.glide.g.$VALUES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.bumptech.glide.g valueOf(java.lang.String r1) {
            java.lang.Class<com.bumptech.glide.g> r0 = com.bumptech.glide.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.bumptech.glide.g r1 = (com.bumptech.glide.g) r1
            return r1
    }

    public static com.bumptech.glide.g[] values() {
            com.bumptech.glide.g[] r0 = com.bumptech.glide.g.$VALUES
            java.lang.Object r0 = r0.clone()
            com.bumptech.glide.g[] r0 = (com.bumptech.glide.g[]) r0
            return r0
    }
}
