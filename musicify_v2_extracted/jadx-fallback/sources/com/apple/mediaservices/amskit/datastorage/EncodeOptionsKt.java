package com.apple.mediaservices.amskit.datastorage;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¨\u0006\u0004"}, d2 = {"toByte", "", "Ljava/util/EnumSet;", "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EncodeOptionsKt {
    public static final byte toByte(java.util.EnumSet<com.apple.mediaservices.amskit.datastorage.EncodeOptions> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$EncodeOptions r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.EncodeOptions.None
            byte r0 = r0.value
            java.util.Iterator r2 = r2.iterator()
        Ld:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r2.next()
            com.apple.mediaservices.amskit.datastorage.EncodeOptions r1 = (com.apple.mediaservices.amskit.datastorage.EncodeOptions) r1
            byte r1 = r1.getValue$AMSKit_fullRelease()
            r0 = r0 | r1
            byte r0 = (byte) r0
            goto Ld
        L20:
            return r0
    }
}
