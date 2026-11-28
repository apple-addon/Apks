package com.apple.android.music.listennow;

import android.view.View;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.listennow.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13051D implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46065a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f46066b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f46067c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f46068d;

    public /* synthetic */ ViewOnClickListenerC13051D(Object obj, MediaEntity mediaEntity, int i10, int i11) {
        this.f46065a = i11;
        this.f46068d = obj;
        this.f46066b = mediaEntity;
        this.f46067c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f46065a) {
            case 0:
                C19981l.m26522d(view);
                ((InterfaceC11585S0) this.f46068d).mo2719j(this.f46066b, view, this.f46067c, null);
                break;
            default:
                SearchLibraryTopHintsEpoxyController.buildModels$lambda$12$lambda$11$lambda$10((SearchLibraryTopHintsEpoxyController) this.f46068d, this.f46066b, this.f46067c, view);
                break;
        }
    }
}
