package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38833b;

    public /* synthetic */ P(Object obj, int i10) {
        this.f38832a = i10;
        this.f38833b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f38832a) {
            case 0:
                ManageCollabEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2((ManageCollabEpoxyController) this.f38833b, view);
                break;
            default:
                p080dc.c.c(new Exception("User is going to check background settings"));
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                Context context = (Context) this.f38833b;
                intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                ((BaseActivity) context).startActivityForResult(intent, 4915);
                break;
        }
    }
}
