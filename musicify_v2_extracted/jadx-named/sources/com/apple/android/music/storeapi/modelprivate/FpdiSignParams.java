package com.apple.android.music.storeapi.modelprivate;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;", "", "signedAction", "Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "fpdiConfig", "Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "<init>", "(Lcom/apple/android/music/storeapi/modelprivate/SignedAction;Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;)V", "getSignedAction", "()Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "getFpdiConfig", "()Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FpdiSignParams {
    private final FpdiConfig fpdiConfig;
    private final SignedAction signedAction;

    public FpdiSignParams(SignedAction signedAction, FpdiConfig fpdiConfig) {
        C19981l.m26525g(signedAction, "signedAction");
        C19981l.m26525g(fpdiConfig, "fpdiConfig");
        this.signedAction = signedAction;
        this.fpdiConfig = fpdiConfig;
    }

    public static /* synthetic */ FpdiSignParams copy$default(FpdiSignParams fpdiSignParams, SignedAction signedAction, FpdiConfig fpdiConfig, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            signedAction = fpdiSignParams.signedAction;
        }
        if ((i10 & 2) != 0) {
            fpdiConfig = fpdiSignParams.fpdiConfig;
        }
        return fpdiSignParams.copy(signedAction, fpdiConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SignedAction getSignedAction() {
        return this.signedAction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FpdiConfig getFpdiConfig() {
        return this.fpdiConfig;
    }

    public final FpdiSignParams copy(SignedAction signedAction, FpdiConfig fpdiConfig) {
        C19981l.m26525g(signedAction, "signedAction");
        C19981l.m26525g(fpdiConfig, "fpdiConfig");
        return new FpdiSignParams(signedAction, fpdiConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FpdiSignParams)) {
            return false;
        }
        FpdiSignParams fpdiSignParams = (FpdiSignParams) other;
        return C19981l.m26521c(this.signedAction, fpdiSignParams.signedAction) && C19981l.m26521c(this.fpdiConfig, fpdiSignParams.fpdiConfig);
    }

    public final FpdiConfig getFpdiConfig() {
        return this.fpdiConfig;
    }

    public final SignedAction getSignedAction() {
        return this.signedAction;
    }

    public int hashCode() {
        return this.fpdiConfig.hashCode() + (this.signedAction.hashCode() * 31);
    }

    public String toString() {
        return "FpdiSignParams(signedAction=" + this.signedAction + ", fpdiConfig=" + this.fpdiConfig + ")";
    }
}
