package com.apple.android.music.radio2;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.radio2.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnLongClickListenerC14254o implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49503a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f49504b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f49505c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaEntity f49506d;

    public /* synthetic */ ViewOnLongClickListenerC14254o(Object obj, MediaEntity mediaEntity, int i10, int i11) {
        this.f49503a = i11;
        this.f49505c = obj;
        this.f49506d = mediaEntity;
        this.f49504b = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f49503a) {
            case 0:
                C19981l.m26522d(view);
                return ((InterfaceC11585S0) this.f49505c).mo2721q((RadioStation) this.f49506d, view, this.f49504b, null);
            default:
                return AlbumPageController.m15288x69956976((AlbumPageController) this.f49505c, this.f49506d, this.f49504b, view);
        }
    }
}
