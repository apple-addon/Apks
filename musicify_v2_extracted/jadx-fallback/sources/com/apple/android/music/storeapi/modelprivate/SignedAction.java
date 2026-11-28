package com.apple.android.music.storeapi.modelprivate;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "", "mode", "", "criteria", "Lcom/apple/android/music/storeapi/modelprivate/Criteria;", "actions", "Lcom/apple/android/music/storeapi/modelprivate/Actions;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/storeapi/modelprivate/Criteria;Lcom/apple/android/music/storeapi/modelprivate/Actions;)V", "getMode", "()Ljava/lang/String;", "getCriteria", "()Lcom/apple/android/music/storeapi/modelprivate/Criteria;", "getActions", "()Lcom/apple/android/music/storeapi/modelprivate/Actions;", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SignedAction {
    private final com.apple.android.music.storeapi.modelprivate.Actions actions;
    private final com.apple.android.music.storeapi.modelprivate.Criteria criteria;
    private final java.lang.String mode;

    public SignedAction(java.lang.String r1, com.apple.android.music.storeapi.modelprivate.Criteria r2, com.apple.android.music.storeapi.modelprivate.Actions r3) {
            r0 = this;
            r0.<init>()
            r0.mode = r1
            r0.criteria = r2
            r0.actions = r3
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.modelprivate.SignedAction copy$default(com.apple.android.music.storeapi.modelprivate.SignedAction r0, java.lang.String r1, com.apple.android.music.storeapi.modelprivate.Criteria r2, com.apple.android.music.storeapi.modelprivate.Actions r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.mode
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            com.apple.android.music.storeapi.modelprivate.Criteria r2 = r0.criteria
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            com.apple.android.music.storeapi.modelprivate.Actions r3 = r0.actions
        L12:
            com.apple.android.music.storeapi.modelprivate.SignedAction r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.mode
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Criteria component2() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Criteria r0 = r0.criteria
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Actions component3() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Actions r0 = r0.actions
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.SignedAction copy(java.lang.String r1, com.apple.android.music.storeapi.modelprivate.Criteria r2, com.apple.android.music.storeapi.modelprivate.Actions r3) {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.SignedAction r0 = new com.apple.android.music.storeapi.modelprivate.SignedAction
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.modelprivate.SignedAction
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.modelprivate.SignedAction r5 = (com.apple.android.music.storeapi.modelprivate.SignedAction) r5
            java.lang.String r1 = r4.mode
            java.lang.String r3 = r5.mode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.storeapi.modelprivate.Criteria r1 = r4.criteria
            com.apple.android.music.storeapi.modelprivate.Criteria r3 = r5.criteria
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.apple.android.music.storeapi.modelprivate.Actions r4 = r4.actions
            com.apple.android.music.storeapi.modelprivate.Actions r5 = r5.actions
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Actions getActions() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Actions r0 = r0.actions
            return r0
    }

    public final com.apple.android.music.storeapi.modelprivate.Criteria getCriteria() {
            r0 = this;
            com.apple.android.music.storeapi.modelprivate.Criteria r0 = r0.criteria
            return r0
    }

    public final java.lang.String getMode() {
            r0 = this;
            java.lang.String r0 = r0.mode
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.mode
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            com.apple.android.music.storeapi.modelprivate.Criteria r2 = r3.criteria
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.modelprivate.Actions r3 = r3.actions
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.mode
            com.apple.android.music.storeapi.modelprivate.Criteria r1 = r3.criteria
            com.apple.android.music.storeapi.modelprivate.Actions r3 = r3.actions
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " "
            r2.append(r0)
            r2.append(r1)
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }
}
