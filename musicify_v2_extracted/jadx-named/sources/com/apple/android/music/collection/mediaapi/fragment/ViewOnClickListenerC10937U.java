package com.apple.android.music.collection.mediaapi.fragment;

import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.settings.fragment.C14810q;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC10937U implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40212a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogFragment f40213b;

    public /* synthetic */ ViewOnClickListenerC10937U(DialogFragment dialogFragment, int i10) {
        this.f40212a = i10;
        this.f40213b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragment dialogFragment = this.f40213b;
        switch (this.f40212a) {
            case 0:
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) dialogFragment;
                ExtensionsKt.m19317w(manageCollaboratorsFragment);
                ActivityC9033t activity = manageCollaboratorsFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.m15969O0();
                }
                break;
            case 1:
                StorePageFragment storePageFragment = (StorePageFragment) dialogFragment;
                storePageFragment.m15709O1(0, null);
                ExtensionsKt.m19317w(storePageFragment);
                break;
            default:
                C14810q c14810q = (C14810q) dialogFragment;
                c14810q.getClass();
                ExtensionsKt.m19317w(c14810q);
                break;
        }
    }
}
