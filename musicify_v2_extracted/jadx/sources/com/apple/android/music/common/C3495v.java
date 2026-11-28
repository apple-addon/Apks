package com.apple.android.music.common;

import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3495v implements Dh.e<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f41786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityC2871t f41787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f41788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f41789d;

    public C3495v(r rVar, CollectionItemView collectionItemView, ActivityC2871t activityC2871t, int i10) {
        this.f41789d = rVar;
        this.f41786a = collectionItemView;
        this.f41787b = activityC2871t;
        this.f41788c = i10;
    }

    @Override // Dh.e
    public final void accept(Boolean bool) throws Throwable {
        Boolean bool2 = bool;
        if (bool2 != null) {
            this.f41786a.setFollowing(bool2.booleanValue());
        }
        this.f41789d.q0(this.f41787b, this.f41786a, null, this.f41788c, false);
    }
}
