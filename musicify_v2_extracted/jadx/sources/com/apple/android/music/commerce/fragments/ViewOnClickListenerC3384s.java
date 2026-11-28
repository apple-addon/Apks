package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Playlist;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3384s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40280c;

    public /* synthetic */ ViewOnClickListenerC3384s(Object obj, int i10, Object obj2) {
        this.f40278a = i10;
        this.f40279b = obj;
        this.f40280c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f40280c;
        Object obj2 = this.f40279b;
        switch (this.f40278a) {
            case 0:
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                kotlin.jvm.internal.l.d(fuseSkuDetailsResponse);
                ((OffersFragment) obj2).p1(fuseSkuDetailsResponse);
                break;
            case 1:
                Dh.e eVar = (Dh.e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                int i10 = BaseActivity.f41145R0;
                try {
                    eVar.accept(Boolean.TRUE);
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    N8.j.c().d(new L9.a("CastRemoteQueueOverwrite", arrayList, 0, null));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$15((PlaylistPageController) obj2, (Playlist) obj, view);
                break;
        }
    }
}
