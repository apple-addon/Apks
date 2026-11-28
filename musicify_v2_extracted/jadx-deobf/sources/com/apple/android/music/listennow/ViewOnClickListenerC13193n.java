package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.listennow.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13193n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46481a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f46482b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f46483c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f46484d;

    public /* synthetic */ ViewOnClickListenerC13193n(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10) {
        this.f46484d = interfaceC11585S0;
        this.f46482b = mediaEntity;
        this.f46483c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f46481a) {
            case 0:
                C19981l.m26522d(view);
                ((InterfaceC11585S0) this.f46484d).mo2719j(this.f46482b, view, this.f46483c, null);
                break;
            default:
                BaseProfileEpoxyController.addConcertModel$lambda$4$lambda$3$lambda$2(this.f46482b, (BaseProfileEpoxyController) this.f46484d, this.f46483c, view);
                break;
        }
    }

    public /* synthetic */ ViewOnClickListenerC13193n(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, int i10) {
        this.f46482b = mediaEntity;
        this.f46484d = baseProfileEpoxyController;
        this.f46483c = i10;
    }
}
