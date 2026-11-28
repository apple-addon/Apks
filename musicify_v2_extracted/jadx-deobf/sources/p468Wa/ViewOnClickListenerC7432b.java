package p468Wa;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.AccountCreationFragment;
import com.apple.android.music.common.QRCodeFragment;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Wa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC7432b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25166a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DialogFragment f25167b;

    public /* synthetic */ ViewOnClickListenerC7432b(DialogFragment dialogFragment, int i10) {
        this.f25166a = i10;
        this.f25167b = dialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragment dialogFragment = this.f25167b;
        switch (this.f25166a) {
            case 0:
                Bundle bundle = new Bundle();
                C7434d c7434d = (C7434d) dialogFragment;
                String str = c7434d.f25172b;
                if (str == null) {
                    C19981l.m26531m("url");
                    throw null;
                }
                bundle.putString("qrcode_url", str);
                bundle.putString("qrcode_title", c7434d.getString(R.string.shareplay_qr_code_page_title));
                bundle.putString("qrcode_subtitle", c7434d.getString(R.string.shareplay_qr_code_page_message));
                QRCodeFragment qRCodeFragment = new QRCodeFragment();
                qRCodeFragment.setArguments(bundle);
                qRCodeFragment.show(c7434d.getParentFragmentManager(), "QRCOdeFragment");
                return;
            default:
                AccountCreationFragment accountCreationFragment = (AccountCreationFragment) dialogFragment;
                accountCreationFragment.m15709O1(0, null);
                accountCreationFragment.m15707M1("javascript:Android.pageCancelled()");
                ExtensionsKt.m19317w(accountCreationFragment);
                return;
        }
    }
}
