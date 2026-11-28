package com.apple.android.music.storeapi.bplist;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum d {
    kCFBinaryPlistMarkerNull(0, true, 0),
    kCFBinaryPlistMarkerFalse(1, true, 8),
    kCFBinaryPlistMarkerTrue(2, true, 9),
    kCFBinaryPlistMarkerFill(3, true, 15),
    kCFBinaryPlistMarkerInt(4, true, 16),
    kCFBinaryPlistMarkerReal(5, true, 32),
    kCFBinaryPlistMarkerDate(6, true, 48),
    kCFBinaryPlistMarkerData(7, false, 64),
    kCFBinaryPlistMarkerASCIIString(8, false, 80),
    kCFBinaryPlistMarkerUnicode16String(9, false, 96),
    kCFBinaryPlistMarkerUID(10, true, 128),
    kCFBinaryPlistMarkerArray(11, false, BR.hasVariation),
    kCFBinaryPlistMarkerSet(12, false, 192),
    kCFBinaryPlistMarkerDict(13, false, BR.isButtonEnabled);

    boolean _fixedLength;
    String _name;
    int _value;

    d(int i10, boolean z10, int i11) {
        this._value = i11;
        this._name = str;
        this._fixedLength = z10;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this._name;
    }
}
