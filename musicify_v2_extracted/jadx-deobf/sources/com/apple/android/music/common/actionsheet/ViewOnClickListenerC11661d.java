package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import p075D9.C0832i;
import p118F9.C1369o;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11661d implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f42119a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f42120b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f42121c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f42122d;

    public ViewOnClickListenerC11661d(String str, long j10, MediaEntity mediaEntity, int i10) {
        this.f42119a = str;
        this.f42120b = j10;
        this.f42121c = mediaEntity;
        this.f42122d = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaEntity mediaEntity = this.f42121c;
        if (mediaEntity == null) {
            return;
        }
        BaseContentItem baseContentItem = (BaseContentItem) mediaEntity.toCollectionItemView(null);
        if (C1369o.m2322s(baseContentItem)) {
            C0832i c0832i = new C0832i(this.f42119a, this.f42120b, baseContentItem);
            c0832i.f2836f = this.f42122d;
            c0832i.mo1470d();
        }
    }
}
