package com.apple.mediaservices.amskit.ageassurance;

import com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional;
import com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0003"}, m26487d2 = {"toNativeExternalSignals", "Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;", "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExternalAgeSignalsNativeKt {
    public static final ExternalAgeSignalsOptional toNativeExternalSignals(ExternalAgeSignals externalAgeSignals) {
        if (externalAgeSignals == null) {
            return ExternalAgeSignalsHelpers.none();
        }
        Integer ageLower = externalAgeSignals.getAgeLower();
        if (ageLower == null) {
            return ExternalAgeSignalsHelpers.none();
        }
        int iIntValue = ageLower.intValue();
        Integer ageUpper = externalAgeSignals.getAgeUpper();
        return ageUpper != null ? ExternalAgeSignalsHelpers.make((byte) iIntValue, (byte) ageUpper.intValue()) : ExternalAgeSignalsHelpers.make((byte) iIntValue);
    }
}
