package com.apple.android.music.storeapi.modelprivate;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p174I3.C2212d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015JH\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R \u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "", "hashAlgo", "", "sessionDuration", "", "order", "", "signedActions", "Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "<init>", "(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)V", "getHashAlgo", "()Ljava/lang/String;", "getSessionDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOrder", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getSignedActions", "()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FpdiConfig {

    @SerializedName("hash-algo")
    private final String hashAlgo;
    private final String[] order;

    @SerializedName("session-duration")
    private final Long sessionDuration;

    @SerializedName("signed-actions")
    private final SignedAction[] signedActions;

    public FpdiConfig(String str, Long l, String[] order, SignedAction[] signedActionArr) {
        C19981l.m26525g(order, "order");
        this.hashAlgo = str;
        this.sessionDuration = l;
        this.order = order;
        this.signedActions = signedActionArr;
    }

    public static /* synthetic */ FpdiConfig copy$default(FpdiConfig fpdiConfig, String str, Long l, String[] strArr, SignedAction[] signedActionArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fpdiConfig.hashAlgo;
        }
        if ((i10 & 2) != 0) {
            l = fpdiConfig.sessionDuration;
        }
        if ((i10 & 4) != 0) {
            strArr = fpdiConfig.order;
        }
        if ((i10 & 8) != 0) {
            signedActionArr = fpdiConfig.signedActions;
        }
        return fpdiConfig.copy(str, l, strArr, signedActionArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHashAlgo() {
        return this.hashAlgo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getSessionDuration() {
        return this.sessionDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String[] getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SignedAction[] getSignedActions() {
        return this.signedActions;
    }

    public final FpdiConfig copy(String hashAlgo, Long sessionDuration, String[] order, SignedAction[] signedActions) {
        C19981l.m26525g(order, "order");
        return new FpdiConfig(hashAlgo, sessionDuration, order, signedActions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FpdiConfig)) {
            return false;
        }
        FpdiConfig fpdiConfig = (FpdiConfig) other;
        return C19981l.m26521c(this.hashAlgo, fpdiConfig.hashAlgo) && C19981l.m26521c(this.sessionDuration, fpdiConfig.sessionDuration) && C19981l.m26521c(this.order, fpdiConfig.order) && C19981l.m26521c(this.signedActions, fpdiConfig.signedActions);
    }

    public final String getHashAlgo() {
        return this.hashAlgo;
    }

    public final String[] getOrder() {
        return this.order;
    }

    public final Long getSessionDuration() {
        return this.sessionDuration;
    }

    public final SignedAction[] getSignedActions() {
        return this.signedActions;
    }

    public int hashCode() {
        String str = this.hashAlgo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.sessionDuration;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Arrays.hashCode(this.order)) * 31;
        SignedAction[] signedActionArr = this.signedActions;
        return iHashCode2 + (signedActionArr != null ? Arrays.hashCode(signedActionArr) : 0);
    }

    public String toString() {
        String str = this.hashAlgo;
        Long l = this.sessionDuration;
        String string = Arrays.toString(this.order);
        String string2 = Arrays.toString(this.signedActions);
        StringBuilder sb2 = new StringBuilder("FpdiConfig(hashAlgo=");
        sb2.append(str);
        sb2.append(", sessionDuration=");
        sb2.append(l);
        sb2.append(", order=");
        return C2212d.m3578e(sb2, string, ", signedActions=", string2, ")");
    }
}
