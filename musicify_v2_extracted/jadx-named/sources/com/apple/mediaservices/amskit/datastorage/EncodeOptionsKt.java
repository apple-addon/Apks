package com.apple.mediaservices.amskit.datastorage;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¨\u0006\u0004"}, m26487d2 = {"toByte", "", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EncodeOptionsKt {
    public static final byte toByte(EnumSet<EncodeOptions> enumSet) {
        C19981l.m26525g(enumSet, "<this>");
        byte value = AppleMediaServicesCore.EncodeOptions.None.value;
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            value = (byte) (value | ((EncodeOptions) it.next()).getValue());
        }
        return value;
    }
}
