package com.apple.android.music.commerce.fragments;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.metrics.EnumC13331b;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p242L9.C3483a;
import p282N8.C3938j;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11397s implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41461a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41462b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f41463c;

    public /* synthetic */ ViewOnClickListenerC11397s(Object obj, int i10, Object obj2) {
        this.f41461a = i10;
        this.f41462b = obj;
        this.f41463c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f41463c;
        Object obj2 = this.f41462b;
        switch (this.f41461a) {
            case 0:
                FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                C19981l.m26522d(fuseSkuDetailsResponse);
                ((OffersFragment) obj2).m15692p1(fuseSkuDetailsResponse);
                break;
            case 1:
                InterfaceC0873e interfaceC0873e = (InterfaceC0873e) obj2;
                ArrayList arrayList = (ArrayList) obj;
                int i10 = BaseActivity.f42337R0;
                try {
                    interfaceC0873e.accept(Boolean.TRUE);
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    C3938j.m6044c().m6046d(new C3483a("CastRemoteQueueOverwrite", arrayList, 0, null));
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
