package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum c extends java.lang.Enum<com.fasterxml.jackson.core.c> {
    private static final /* synthetic */ com.fasterxml.jackson.core.c[] $VALUES = null;
    public static final com.fasterxml.jackson.core.c UTF16_BE = null;
    public static final com.fasterxml.jackson.core.c UTF16_LE = null;
    public static final com.fasterxml.jackson.core.c UTF32_BE = null;
    public static final com.fasterxml.jackson.core.c UTF32_LE = null;
    public static final com.fasterxml.jackson.core.c UTF8 = null;
    private final boolean _bigEndian;
    private final int _bits;
    private final java.lang.String _javaName;

    static {
            com.fasterxml.jackson.core.c r0 = new com.fasterxml.jackson.core.c
            r4 = 0
            r5 = 8
            java.lang.String r1 = "UTF8"
            r3 = 0
            java.lang.String r2 = "UTF-8"
            r0.<init>(r1, r2, r3, r4, r5)
            com.fasterxml.jackson.core.c.UTF8 = r0
            com.fasterxml.jackson.core.c r1 = new com.fasterxml.jackson.core.c
            r5 = 1
            r6 = 16
            java.lang.String r2 = "UTF16_BE"
            r4 = 1
            java.lang.String r3 = "UTF-16BE"
            r1.<init>(r2, r3, r4, r5, r6)
            com.fasterxml.jackson.core.c.UTF16_BE = r1
            com.fasterxml.jackson.core.c r2 = new com.fasterxml.jackson.core.c
            r6 = 0
            r7 = 16
            java.lang.String r3 = "UTF16_LE"
            r5 = 2
            java.lang.String r4 = "UTF-16LE"
            r2.<init>(r3, r4, r5, r6, r7)
            com.fasterxml.jackson.core.c.UTF16_LE = r2
            com.fasterxml.jackson.core.c r3 = new com.fasterxml.jackson.core.c
            r7 = 1
            r8 = 32
            java.lang.String r4 = "UTF32_BE"
            r6 = 3
            java.lang.String r5 = "UTF-32BE"
            r3.<init>(r4, r5, r6, r7, r8)
            com.fasterxml.jackson.core.c.UTF32_BE = r3
            com.fasterxml.jackson.core.c r4 = new com.fasterxml.jackson.core.c
            r8 = 0
            r9 = 32
            java.lang.String r5 = "UTF32_LE"
            r7 = 4
            java.lang.String r6 = "UTF-32LE"
            r4.<init>(r5, r6, r7, r8, r9)
            com.fasterxml.jackson.core.c.UTF32_LE = r4
            com.fasterxml.jackson.core.c[] r0 = new com.fasterxml.jackson.core.c[]{r0, r1, r2, r3, r4}
            com.fasterxml.jackson.core.c.$VALUES = r0
            return
    }

    public c(java.lang.String r1, java.lang.String r2, int r3, boolean r4, int r5) {
            r0 = this;
            r0.<init>(r1, r3)
            r0._javaName = r2
            r0._bigEndian = r4
            r0._bits = r5
            return
    }

    public static com.fasterxml.jackson.core.c valueOf(java.lang.String r1) {
            java.lang.Class<com.fasterxml.jackson.core.c> r0 = com.fasterxml.jackson.core.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.fasterxml.jackson.core.c r1 = (com.fasterxml.jackson.core.c) r1
            return r1
    }

    public static com.fasterxml.jackson.core.c[] values() {
            com.fasterxml.jackson.core.c[] r0 = com.fasterxml.jackson.core.c.$VALUES
            java.lang.Object r0 = r0.clone()
            com.fasterxml.jackson.core.c[] r0 = (com.fasterxml.jackson.core.c[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0._javaName
            return r0
    }
}
