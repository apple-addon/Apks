package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3412d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f40928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f40929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f40930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f40931d;

    public ViewOnClickListenerC3412d(String str, long j10, MediaEntity mediaEntity, int i10) {
        this.f40928a = str;
        this.f40929b = j10;
        this.f40930c = mediaEntity;
        this.f40931d = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaEntity mediaEntity = this.f40930c;
        if (mediaEntity == null) {
            return;
        }
        BaseContentItem baseContentItem = (BaseContentItem) mediaEntity.toCollectionItemView(null);
        if (F9.o.s(baseContentItem)) {
            D9.i iVar = new D9.i(this.f40928a, this.f40929b, baseContentItem);
            iVar.f2834f = this.f40931d;
            iVar.d();
        }
    }
}
