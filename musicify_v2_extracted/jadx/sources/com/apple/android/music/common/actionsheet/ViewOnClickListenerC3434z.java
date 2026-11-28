package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Recommendation;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3434z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R0.a f41140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41141c;

    public /* synthetic */ ViewOnClickListenerC3434z(R0.a aVar, Object obj, int i10) {
        this.f41139a = i10;
        this.f41140b = aVar;
        this.f41141c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f41139a) {
            case 0:
                ActionSheetDialogViewModel.showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7((BaseActivity) this.f41140b, (ActionSheetDialogViewModel) this.f41141c, view);
                break;
            default:
                kotlin.jvm.internal.l.d(view);
                ((C3492t0) this.f41140b).A((Recommendation) this.f41141c, view);
                break;
        }
    }
}
