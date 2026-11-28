package com.apple.android.music.common.actionsheet.lyrics;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.K;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.utils.ExtensionsKt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f41067b;

    public /* synthetic */ d(DialogFragment dialogFragment, int i10) {
        this.f41066a = i10;
        this.f41067b = dialogFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        switch (this.f41066a) {
            case 0:
                if (bool.booleanValue()) {
                    ExtensionsKt.w((ShareLyricsActionSheetFragment) this.f41067b);
                }
                break;
            default:
                kotlin.jvm.internal.l.d(bool);
                ((GiftCardRedeemDialog) this.f41067b).e1(bool.booleanValue());
                break;
        }
    }
}
