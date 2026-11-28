package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class U implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f39037b;

    public /* synthetic */ U(DialogFragment dialogFragment, int i10) {
        this.f39036a = i10;
        this.f39037b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragment dialogFragment = this.f39037b;
        switch (this.f39036a) {
            case 0:
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) dialogFragment;
                ExtensionsKt.w(manageCollaboratorsFragment);
                ActivityC2871t activity = manageCollaboratorsFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.O0();
                }
                break;
            case 1:
                StorePageFragment storePageFragment = (StorePageFragment) dialogFragment;
                storePageFragment.O1(0, null);
                ExtensionsKt.w(storePageFragment);
                break;
            default:
                com.apple.android.music.settings.fragment.q qVar = (com.apple.android.music.settings.fragment.q) dialogFragment;
                qVar.getClass();
                ExtensionsKt.w(qVar);
                break;
        }
    }
}
