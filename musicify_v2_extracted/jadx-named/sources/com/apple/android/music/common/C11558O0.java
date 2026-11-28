package com.apple.android.music.common;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappPayload;

/* JADX INFO: renamed from: com.apple.android.music.common.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C11558O0 extends C12174w0 {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f41791h = 0;

    /* JADX INFO: renamed from: c */
    public BannerTargetLocation f41792c;

    /* JADX INFO: renamed from: d */
    public C11552N0 f41793d;

    /* JADX INFO: renamed from: e */
    public int f41794e;

    /* JADX INFO: renamed from: f */
    public boolean f41795f;

    /* JADX INFO: renamed from: g */
    public InappPayload f41796g;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C11558O0)) {
            return false;
        }
        C11558O0 c11558o0 = (C11558O0) obj;
        if (c11558o0.f41792c != this.f41792c) {
            return false;
        }
        C11552N0 c11552n0 = c11558o0.f41793d;
        if (c11552n0 == null || this.f41793d == null) {
            if (c11552n0 != null && !c11552n0.equals(this.f41793d)) {
                return false;
            }
            C11552N0 c11552n1 = this.f41793d;
            if (c11552n1 != null && !c11552n1.equals(c11558o0.f41793d)) {
                return false;
            }
        }
        if (c11558o0.f41794e != this.f41794e || c11558o0.f41795f != this.f41795f) {
            return false;
        }
        InappPayload inappPayload = c11558o0.f41796g;
        if (inappPayload == null || this.f41796g == null) {
            if (inappPayload != null && !inappPayload.equals(this.f41796g)) {
                return false;
            }
            InappPayload inappPayload2 = this.f41796g;
            if (inappPayload2 != null && !inappPayload2.equals(c11558o0.f41796g)) {
                return false;
            }
        }
        return c11558o0.getItemCount() == getItemCount();
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return this.f41794e;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f41795f ? this.f41796g : this.f41793d;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return this.f43897b ? 1 : 0;
    }
}
