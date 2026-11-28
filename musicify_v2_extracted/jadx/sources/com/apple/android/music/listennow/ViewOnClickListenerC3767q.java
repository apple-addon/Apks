package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;

/* JADX INFO: renamed from: com.apple.android.music.listennow.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3767q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S0 f45257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f45258c;

    public /* synthetic */ ViewOnClickListenerC3767q(S0 s10, MediaEntity mediaEntity, int i10) {
        this.f45256a = i10;
        this.f45257b = s10;
        this.f45258c = mediaEntity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f45256a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                this.f45257b.A((SocialProfile) this.f45258c, view);
                break;
            default:
                kotlin.jvm.internal.l.d(view);
                ((C3492t0) this.f45257b).q(this.f45258c, view, 0, null);
                break;
        }
    }
}
