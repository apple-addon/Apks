package com.fasterxml.jackson.core;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC16299c {
    UTF8(0, false, 8),
    UTF16_BE(1, true, 16),
    UTF16_LE(2, false, 16),
    UTF32_BE(3, true, 32),
    UTF32_LE(4, false, 32);

    private final boolean _bigEndian;
    private final int _bits;
    private final String _javaName;

    EnumC16299c(int i10, boolean z10, int i11) {
        this._javaName = str;
        this._bigEndian = z10;
        this._bits = i11;
    }

    /* JADX INFO: renamed from: a */
    public final String m20131a() {
        return this._javaName;
    }
}
