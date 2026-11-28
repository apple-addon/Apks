package com.apple.android.music.common;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.model.notifications.InappPayload;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class O0 extends w0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f40605h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BannerTargetLocation f40606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N0 f40607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InappPayload f40610g;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof O0)) {
            return false;
        }
        O0 o10 = (O0) obj;
        if (o10.f40606c != this.f40606c) {
            return false;
        }
        N0 n10 = o10.f40607d;
        if (n10 == null || this.f40607d == null) {
            if (n10 != null && !n10.equals(this.f40607d)) {
                return false;
            }
            N0 n11 = this.f40607d;
            if (n11 != null && !n11.equals(o10.f40607d)) {
                return false;
            }
        }
        if (o10.f40608e != this.f40608e || o10.f40609f != this.f40609f) {
            return false;
        }
        InappPayload inappPayload = o10.f40610g;
        if (inappPayload == null || this.f40610g == null) {
            if (inappPayload != null && !inappPayload.equals(this.f40610g)) {
                return false;
            }
            InappPayload inappPayload2 = this.f40610g;
            if (inappPayload2 != null && !inappPayload2.equals(o10.f40610g)) {
                return false;
            }
        }
        return o10.getItemCount() == getItemCount();
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return this.f40608e;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f40609f ? this.f40610g : this.f40607d;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return this.f42691b ? 1 : 0;
    }
}
