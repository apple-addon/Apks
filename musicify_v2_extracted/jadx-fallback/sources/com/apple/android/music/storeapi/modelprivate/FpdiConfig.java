package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015JH\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R \u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "", "hashAlgo", "", "sessionDuration", "", "order", "", "signedActions", "Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "<init>", "(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)V", "getHashAlgo", "()Ljava/lang/String;", "getSessionDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOrder", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getSignedActions", "()[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;[Ljava/lang/String;[Lcom/apple/android/music/storeapi/modelprivate/SignedAction;)Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FpdiConfig {

    @com.google.gson.annotations.SerializedName("hash-algo")
    private final java.lang.String hashAlgo;
    private final java.lang.String[] order;

    @com.google.gson.annotations.SerializedName("session-duration")
    private final java.lang.Long sessionDuration;

    @com.google.gson.annotations.SerializedName("signed-actions")
    private final com.apple.android.music.storeapi.modelprivate.SignedAction[] signedActions;

    public FpdiConfig(java.lang.String r2, java.lang.Long r3, java.lang.String[] r4, com.apple.android.music.storeapi.modelprivate.SignedAction[] r5) {
            r1 = this;
            java.lang.String r0 = "order"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.hashAlgo = r2
            r1.sessionDuration = r3
            r1.order = r4
            r1.signedActions = r5
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.modelprivate.FpdiConfig copy$default(com.apple.android.music.storeapi.modelprivate.FpdiConfig r0, java.lang.String r1, java.lang.Long r2, java.lang.String[] r3, com.apple.android.music.storeapi.modelprivate.SignedAction[] r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.hashAlgo
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Long r2 = r0.sessionDuration
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.String[] r3 = r0.order
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r4 = r0.signedActions
        L18:
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.hashAlgo
            return r0
    }

    public final java.lang.Long component2() {
            r0 = this;
            java.lang.Long r0 = r0.sessionDuration
            return r0
    }

    public final java.lang.String[] component3() {
            r0 = this;
            java.lang.String[] r0 = r0.order
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.SignedAction[] component4() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r0 = r0.signedActions
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.FpdiConfig copy(java.lang.String r1, java.lang.Long r2, java.lang.String[] r3, com.apple.android.music.storeapi.modelprivate.SignedAction[] r4) {
            r0 = this;
            java.lang.String r0 = "order"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r0 = new com.apple.android.music.storeapi.modelprivate.FpdiConfig
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.modelprivate.FpdiConfig
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r5 = (com.apple.android.music.storeapi.modelprivate.FpdiConfig) r5
            java.lang.String r1 = r4.hashAlgo
            java.lang.String r3 = r5.hashAlgo
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Long r1 = r4.sessionDuration
            java.lang.Long r3 = r5.sessionDuration
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String[] r1 = r4.order
            java.lang.String[] r3 = r5.order
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r4 = r4.signedActions
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r5 = r5.signedActions
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final java.lang.String getHashAlgo() {
            r0 = this;
            java.lang.String r0 = r0.hashAlgo
            return r0
    }

    public final java.lang.String[] getOrder() {
            r0 = this;
            java.lang.String[] r0 = r0.order
            return r0
    }

    public final java.lang.Long getSessionDuration() {
            r0 = this;
            java.lang.Long r0 = r0.sessionDuration
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.SignedAction[] getSignedActions() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r0 = r0.signedActions
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.hashAlgo
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Long r2 = r3.sessionDuration
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String[] r2 = r3.order
            int r2 = java.util.Arrays.hashCode(r2)
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r3 = r3.signedActions
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r1 = java.util.Arrays.hashCode(r3)
        L2c:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.hashAlgo
            java.lang.Long r1 = r5.sessionDuration
            java.lang.String[] r2 = r5.order
            java.lang.String r2 = java.util.Arrays.toString(r2)
            com.apple.android.music.storeapi.modelprivate.SignedAction[] r5 = r5.signedActions
            java.lang.String r5 = java.util.Arrays.toString(r5)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "FpdiConfig(hashAlgo="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", sessionDuration="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", order="
            r3.append(r0)
            java.lang.String r0 = ", signedActions="
            java.lang.String r1 = ")"
            java.lang.String r5 = I3.C1283d.e(r3, r2, r0, r5, r1)
            return r5
    }
}
