package Wa;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.AccountCreationFragment;
import com.apple.android.music.common.QRCodeFragment;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f24833b;

    public /* synthetic */ b(DialogFragment dialogFragment, int i10) {
        this.f24832a = i10;
        this.f24833b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragment dialogFragment = this.f24833b;
        switch (this.f24832a) {
            case 0:
                Bundle bundle = new Bundle();
                d dVar = (d) dialogFragment;
                String str = dVar.f24838b;
                if (str == null) {
                    l.m("url");
                    throw null;
                }
                bundle.putString("qrcode_url", str);
                bundle.putString("qrcode_title", dVar.getString(R.string.shareplay_qr_code_page_title));
                bundle.putString("qrcode_subtitle", dVar.getString(R.string.shareplay_qr_code_page_message));
                QRCodeFragment qRCodeFragment = new QRCodeFragment();
                qRCodeFragment.setArguments(bundle);
                qRCodeFragment.show(dVar.getParentFragmentManager(), "QRCOdeFragment");
                return;
            default:
                AccountCreationFragment accountCreationFragment = (AccountCreationFragment) dialogFragment;
                accountCreationFragment.O1(0, null);
                accountCreationFragment.M1("javascript:Android.pageCancelled()");
                ExtensionsKt.w(accountCreationFragment);
                return;
        }
    }
}
