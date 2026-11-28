package com.apple.android.music.settings2.fragment;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f49373b;

    public /* synthetic */ E(Object obj, int i10) {
        this.f49372a = i10;
        this.f49373b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f49373b;
        switch (this.f49372a) {
            case 0:
                int i10 = SettingsFragment.f49489Y;
                ((SettingsFragment) obj).s1();
                break;
            default:
                AlbumPageController albumPageController = (AlbumPageController) obj;
                Bundle bundle = albumPageController.arguments;
                if (bundle != null) {
                    bundle.remove("intent_key_filter_by_entity");
                }
                p297o7.A a10 = albumPageController.callbacks;
                if (a10 != null) {
                    a10.b();
                }
                break;
        }
    }
}
