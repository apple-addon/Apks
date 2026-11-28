package com.apple.mediaservices.amskit.utils;

import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p047C3.C0496J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"stringOrEmpty", "", "Lorg/bytedeco/javacpp/BytePointer;", "stringOrNull", "withSizeToByteArray", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BytePointerUtilsKt {
    public static final String stringOrEmpty(BytePointer bytePointer) {
        if (bytePointer == null || bytePointer.isNull()) {
            return "";
        }
        String string = bytePointer.getString();
        C19981l.m26524f(string, "getString(...)");
        return string;
    }

    public static final String stringOrNull(BytePointer bytePointer) {
        if (bytePointer == null || bytePointer.isNull()) {
            return null;
        }
        return bytePointer.getString();
    }

    public static final byte[] withSizeToByteArray(BytePointer bytePointer, long j10) {
        C19981l.m26525g(bytePointer, "<this>");
        if (j10 == 0) {
            return new byte[0];
        }
        bytePointer.position(0L).limit(j10);
        if (0 > j10 || j10 >= 2147483648L) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "Size must be between 0 and Int.MAX_VALUE, was ").toString());
        }
        byte[] bArr = new byte[(int) j10];
        bytePointer.get(bArr);
        return bArr;
    }
}
