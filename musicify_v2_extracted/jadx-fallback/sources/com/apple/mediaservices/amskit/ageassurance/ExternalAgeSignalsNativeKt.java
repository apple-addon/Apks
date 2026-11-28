package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0003"}, d2 = {"toNativeExternalSignals", "Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ExternalAgeSignalsNativeKt {
    public static final com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional toNativeExternalSignals(com.apple.mediaservices.amskit.ageassurance.ExternalAgeSignals r1) {
            if (r1 != 0) goto L7
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r1 = com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers.none()
            return r1
        L7:
            java.lang.Integer r0 = r1.getAgeLower()
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            java.lang.Integer r1 = r1.getAgeUpper()
            if (r1 == 0) goto L22
            int r1 = r1.intValue()
            byte r0 = (byte) r0
            byte r1 = (byte) r1
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r1 = com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers.make(r0, r1)
            return r1
        L22:
            byte r1 = (byte) r0
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r1 = com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers.make(r1)
            return r1
        L28:
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional r1 = com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers.none()
            return r1
    }
}
