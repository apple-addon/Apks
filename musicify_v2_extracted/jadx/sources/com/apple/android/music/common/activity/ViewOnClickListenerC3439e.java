package com.apple.android.music.common.activity;

import android.view.View;
import com.apple.android.music.InterfaceC3586e0;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.Playlist;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3439e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41314c;

    public /* synthetic */ ViewOnClickListenerC3439e(Object obj, int i10, Object obj2) {
        this.f41312a = i10;
        this.f41313b = obj;
        this.f41314c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f41314c;
        Object obj2 = this.f41313b;
        switch (this.f41312a) {
            case 0:
                Dh.e eVar = (Dh.e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                int i10 = BaseActivity.f41145R0;
                try {
                    eVar.accept(Boolean.FALSE);
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    N8.j.c().d(new L9.a("CastRemoteQueueOverwrite", arrayList, 1, null));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
                break;
            case 1:
                LibraryMainContentEpoxyController.buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28((LibraryMainContentEpoxyController) obj2, (InterfaceC3586e0) obj, view);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16((PlaylistPageController) obj2, (Playlist) obj, view);
                break;
        }
    }
}
