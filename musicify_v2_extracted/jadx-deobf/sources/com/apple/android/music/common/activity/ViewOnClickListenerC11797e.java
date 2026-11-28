package com.apple.android.music.common.activity;

import android.view.View;
import com.apple.android.music.InterfaceC12371e0;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.metrics.EnumC13331b;
import java.util.ArrayList;
import p083Dh.InterfaceC0873e;
import p242L9.C3483a;
import p282N8.C3938j;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11797e implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42504a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42505b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42506c;

    public /* synthetic */ ViewOnClickListenerC11797e(Object obj, int i10, Object obj2) {
        this.f42504a = i10;
        this.f42505b = obj;
        this.f42506c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f42506c;
        Object obj2 = this.f42505b;
        switch (this.f42504a) {
            case 0:
                InterfaceC0873e interfaceC0873e = (InterfaceC0873e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                int i10 = BaseActivity.f42337R0;
                try {
                    interfaceC0873e.accept(Boolean.FALSE);
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    C3938j.m6044c().m6046d(new C3483a("CastRemoteQueueOverwrite", arrayList, 1, null));
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
                break;
            case 1:
                LibraryMainContentEpoxyController.buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28((LibraryMainContentEpoxyController) obj2, (InterfaceC12371e0) obj, view);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$28$lambda$22$lambda$21$lambda$16((PlaylistPageController) obj2, (Playlist) obj, view);
                break;
        }
    }
}
