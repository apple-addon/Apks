package p054Ca;

import android.view.View;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.sdk.ApproveAccessFragment;

/* JADX INFO: renamed from: Ca.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC0612b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2102a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2103b;

    public /* synthetic */ ViewOnClickListenerC0612b(Object obj, int i10) {
        this.f2102a = i10;
        this.f2103b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2102a) {
            case 0:
                ((ApproveAccessFragment) this.f2103b).m18867d1(false);
                break;
            default:
                ((InterfaceC11585S0) this.f2103b).mo15842h(view);
                break;
        }
    }
}
