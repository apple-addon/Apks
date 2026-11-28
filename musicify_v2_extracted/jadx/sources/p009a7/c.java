package p009a7;

import Gj.A;
import android.view.View;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import p108ei.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28828b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f28827a = i10;
        this.f28828b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f28828b;
        switch (this.f28827a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f38311k;
                AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = (AmplifyRedeemCodeFragment) obj;
                String str = amplifyRedeemCodeFragment.f38320j;
                if (str != null && !A.Q(str)) {
                    amplifyRedeemCodeFragment.finish();
                    break;
                }
                break;
            default:
                ((g) obj).resumeWith(Boolean.TRUE);
                break;
        }
    }
}
