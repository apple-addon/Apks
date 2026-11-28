package com.apple.mediaservices.amskit.utils;

import C3.J;
import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"stringOrEmpty", "", "Lorg/bytedeco/javacpp/BytePointer;", "stringOrNull", "withSizeToByteArray", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BytePointerUtilsKt {
    public static final String stringOrEmpty(BytePointer bytePointer) {
        if (bytePointer == null || bytePointer.isNull()) {
            return "";
        }
        String string = bytePointer.getString();
        l.f(string, "getString(...)");
        return string;
    }

    public static final String stringOrNull(BytePointer bytePointer) {
        if (bytePointer == null || bytePointer.isNull()) {
            return null;
        }
        return bytePointer.getString();
    }

    public static final byte[] withSizeToByteArray(BytePointer bytePointer, long j10) {
        l.g(bytePointer, "<this>");
        if (j10 == 0) {
            return new byte[0];
        }
        bytePointer.position(0L).limit(j10);
        if (0 > j10 || j10 >= 2147483648L) {
            throw new IllegalArgumentException(J.b(j10, "Size must be between 0 and Int.MAX_VALUE, was ").toString());
        }
        byte[] bArr = new byte[(int) j10];
        bytePointer.get(bArr);
        return bArr;
    }
}
