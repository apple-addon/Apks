package com.apple.android.music.storeapi.modelprivate;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/SignedAction;", "", "mode", "", "criteria", "Lcom/apple/android/music/storeapi/modelprivate/Criteria;", "actions", "Lcom/apple/android/music/storeapi/modelprivate/Actions;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/storeapi/modelprivate/Criteria;Lcom/apple/android/music/storeapi/modelprivate/Actions;)V", "getMode", "()Ljava/lang/String;", "getCriteria", "()Lcom/apple/android/music/storeapi/modelprivate/Criteria;", "getActions", "()Lcom/apple/android/music/storeapi/modelprivate/Actions;", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class SignedAction {
    private final Actions actions;
    private final Criteria criteria;
    private final String mode;

    public SignedAction(String str, Criteria criteria, Actions actions) {
        this.mode = str;
        this.criteria = criteria;
        this.actions = actions;
    }

    public static /* synthetic */ SignedAction copy$default(SignedAction signedAction, String str, Criteria criteria, Actions actions, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = signedAction.mode;
        }
        if ((i10 & 2) != 0) {
            criteria = signedAction.criteria;
        }
        if ((i10 & 4) != 0) {
            actions = signedAction.actions;
        }
        return signedAction.copy(str, criteria, actions);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Criteria getCriteria() {
        return this.criteria;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Actions getActions() {
        return this.actions;
    }

    public final SignedAction copy(String mode, Criteria criteria, Actions actions) {
        return new SignedAction(mode, criteria, actions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignedAction)) {
            return false;
        }
        SignedAction signedAction = (SignedAction) other;
        return C19981l.m26521c(this.mode, signedAction.mode) && C19981l.m26521c(this.criteria, signedAction.criteria) && C19981l.m26521c(this.actions, signedAction.actions);
    }

    public final Actions getActions() {
        return this.actions;
    }

    public final Criteria getCriteria() {
        return this.criteria;
    }

    public final String getMode() {
        return this.mode;
    }

    public int hashCode() {
        String str = this.mode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Criteria criteria = this.criteria;
        int iHashCode2 = (iHashCode + (criteria == null ? 0 : criteria.hashCode())) * 31;
        Actions actions = this.actions;
        return iHashCode2 + (actions != null ? actions.hashCode() : 0);
    }

    public String toString() {
        return this.mode + " " + this.criteria + " " + this.actions;
    }
}
