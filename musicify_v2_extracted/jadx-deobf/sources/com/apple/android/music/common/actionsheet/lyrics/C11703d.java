package com.apple.android.music.common.actionsheet.lyrics;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.settings.fragment.GiftCardRedeemDialog;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11703d implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42258a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogFragment f42259b;

    public /* synthetic */ C11703d(DialogFragment dialogFragment, int i10) {
        this.f42258a = i10;
        this.f42259b = dialogFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        switch (this.f42258a) {
            case 0:
                if (bool.booleanValue()) {
                    ExtensionsKt.m19317w((ShareLyricsActionSheetFragment) this.f42259b);
                }
                break;
            default:
                C19981l.m26522d(bool);
                ((GiftCardRedeemDialog) this.f42259b).m18964e1(bool.booleanValue());
                break;
        }
    }
}
