package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Recommendation;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11728z implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42331a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC11571R0.a f42332b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42333c;

    public /* synthetic */ ViewOnClickListenerC11728z(InterfaceC11571R0.a aVar, Object obj, int i10) {
        this.f42331a = i10;
        this.f42332b = aVar;
        this.f42333c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f42331a) {
            case 0:
                ActionSheetDialogViewModel.showAutomaticallyDownloadLibraryPinsConfirmDialog$lambda$7((BaseActivity) this.f42332b, (ActionSheetDialogViewModel) this.f42333c, view);
                break;
            default:
                C19981l.m26522d(view);
                ((C11950t0) this.f42332b).mo2716A((Recommendation) this.f42333c, view);
                break;
        }
    }
}
