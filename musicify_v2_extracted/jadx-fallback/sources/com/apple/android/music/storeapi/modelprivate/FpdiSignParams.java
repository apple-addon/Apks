package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/FpdiSignParams;", "", "signedAction", "Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "fpdiConfig", "Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "<init>", "(Lcom/apple/android/music/storeapi/modelprivate/SignedAction;Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;)V", "getSignedAction", "()Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "getFpdiConfig", "()Lcom/apple/android/music/storeapi/modelprivate/FpdiConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FpdiSignParams {
    private final com.apple.android.music.storeapi.modelprivate.FpdiConfig fpdiConfig;
    private final com.apple.android.music.storeapi.modelprivate.SignedAction signedAction;

    public FpdiSignParams(com.apple.android.music.storeapi.modelprivate.SignedAction r2, com.apple.android.music.storeapi.modelprivate.FpdiConfig r3) {
            r1 = this;
            java.lang.String r0 = "signedAction"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "fpdiConfig"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.signedAction = r2
            r1.fpdiConfig = r3
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.modelprivate.FpdiSignParams copy$default(com.apple.android.music.storeapi.modelprivate.FpdiSignParams r0, com.apple.android.music.storeapi.modelprivate.SignedAction r1, com.apple.android.music.storeapi.modelprivate.FpdiConfig r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.android.music.storeapi.modelprivate.SignedAction r1 = r0.signedAction
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r2 = r0.fpdiConfig
        Lc:
            com.apple.android.music.storeapi.modelprivate.FpdiSignParams r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.SignedAction component1() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction r0 = r0.signedAction
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.FpdiConfig component2() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r0 = r0.fpdiConfig
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.FpdiSignParams copy(com.apple.android.music.storeapi.modelprivate.SignedAction r1, com.apple.android.music.storeapi.modelprivate.FpdiConfig r2) {
            r0 = this;
            java.lang.String r0 = "signedAction"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "fpdiConfig"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.storeapi.modelprivate.FpdiSignParams r0 = new com.apple.android.music.storeapi.modelprivate.FpdiSignParams
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.modelprivate.FpdiSignParams
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.modelprivate.FpdiSignParams r5 = (com.apple.android.music.storeapi.modelprivate.FpdiSignParams) r5
            com.apple.android.music.storeapi.modelprivate.SignedAction r1 = r4.signedAction
            com.apple.android.music.storeapi.modelprivate.SignedAction r3 = r5.signedAction
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r4 = r4.fpdiConfig
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r5 = r5.fpdiConfig
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.FpdiConfig getFpdiConfig() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r0 = r0.fpdiConfig
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.SignedAction getSignedAction() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction r0 = r0.signedAction
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction r0 = r1.signedAction
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r1 = r1.fpdiConfig
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r3 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction r0 = r3.signedAction
            com.apple.android.music.storeapi.modelprivate.FpdiConfig r3 = r3.fpdiConfig
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "FpdiSignParams(signedAction="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", fpdiConfig="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
