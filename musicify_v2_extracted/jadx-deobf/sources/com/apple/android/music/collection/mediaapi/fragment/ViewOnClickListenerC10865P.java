package com.apple.android.music.collection.mediaapi.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.apple.android.music.common.activity.BaseActivity;
import p603dc.C18088c;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10865P implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40003a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40004b;

    public /* synthetic */ ViewOnClickListenerC10865P(Object obj, int i10) {
        this.f40003a = i10;
        this.f40004b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40003a) {
            case 0:
                ManageCollabEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2((ManageCollabEpoxyController) this.f40004b, view);
                break;
            default:
                C18088c.m24076c(new Exception("User is going to check background settings"));
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                Context context = (Context) this.f40004b;
                intent.setData(Uri.fromParts("package", context.getPackageName(), null));
                ((BaseActivity) context).startActivityForResult(intent, 4915);
                break;
        }
    }
}
