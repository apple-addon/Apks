package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.BaseProfileEpoxyController;

/* JADX INFO: renamed from: com.apple.android.music.listennow.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3764n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45247a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f45248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f45250d;

    public /* synthetic */ ViewOnClickListenerC3764n(S0 s10, MediaEntity mediaEntity, int i10) {
        this.f45250d = s10;
        this.f45248b = mediaEntity;
        this.f45249c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f45247a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                ((S0) this.f45250d).j(this.f45248b, view, this.f45249c, null);
                break;
            default:
                BaseProfileEpoxyController.addConcertModel$lambda$4$lambda$3$lambda$2(this.f45248b, (BaseProfileEpoxyController) this.f45250d, this.f45249c, view);
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC3764n(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, int i10) {
        this.f45248b = mediaEntity;
        this.f45250d = baseProfileEpoxyController;
        this.f45249c = i10;
    }
}
