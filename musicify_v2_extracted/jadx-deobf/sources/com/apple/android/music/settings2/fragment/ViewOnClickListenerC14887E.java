package com.apple.android.music.settings2.fragment;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import p792o7.InterfaceC21058A;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC14887E implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f50742b;

    public /* synthetic */ ViewOnClickListenerC14887E(Object obj, int i10) {
        this.f50741a = i10;
        this.f50742b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f50742b;
        switch (this.f50741a) {
            case 0:
                int i10 = SettingsFragment.f50859Y;
                ((SettingsFragment) obj).m19005s1();
                break;
            default:
                AlbumPageController albumPageController = (AlbumPageController) obj;
                Bundle bundle = albumPageController.arguments;
                if (bundle != null) {
                    bundle.remove("intent_key_filter_by_entity");
                }
                InterfaceC21058A interfaceC21058A = albumPageController.callbacks;
                if (interfaceC21058A != null) {
                    interfaceC21058A.mo27812b();
                }
                break;
        }
    }
}
