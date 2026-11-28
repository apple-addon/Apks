package p546a7;

import android.view.View;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import p149Gj.C1708A;
import p625ei.C18312g;

/* JADX INFO: renamed from: a7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8430c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29237a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29238b;

    public /* synthetic */ ViewOnClickListenerC8430c(Object obj, int i10) {
        this.f29237a = i10;
        this.f29238b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f29238b;
        switch (this.f29237a) {
            case 0:
                int i10 = AmplifyRedeemCodeFragment.f39475k;
                AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = (AmplifyRedeemCodeFragment) obj;
                String str = amplifyRedeemCodeFragment.f39484j;
                if (str != null && !C1708A.m2860Q(str)) {
                    amplifyRedeemCodeFragment.finish();
                    break;
                }
                break;
            default:
                ((C18312g) obj).resumeWith(Boolean.TRUE);
                break;
        }
    }
}
