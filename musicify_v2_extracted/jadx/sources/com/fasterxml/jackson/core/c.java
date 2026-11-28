package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public enum c {
    UTF8(0, false, 8),
    UTF16_BE(1, true, 16),
    UTF16_LE(2, false, 16),
    UTF32_BE(3, true, 32),
    UTF32_LE(4, false, 32);

    private final boolean _bigEndian;
    private final int _bits;
    private final String _javaName;

    c(int i10, boolean z10, int i11) {
        this._javaName = str;
        this._bigEndian = z10;
        this._bits = i11;
    }

    public final String a() {
        return this._javaName;
    }
}
