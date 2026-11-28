package p054Ca;

import android.view.View;
import com.apple.android.music.sdk.ApproveAccessFragment;
import com.apple.android.music.search2.SearchLandingEpoxyController;

/* JADX INFO: renamed from: Ca.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC0611a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2100a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2101b;

    public /* synthetic */ ViewOnClickListenerC0611a(Object obj, int i10) {
        this.f2100a = i10;
        this.f2101b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2100a) {
            case 0:
                ((ApproveAccessFragment) this.f2101b).m18867d1(true);
                break;
            default:
                SearchLandingEpoxyController.onModelBound$lambda$16((SearchLandingEpoxyController) this.f2101b, view);
                break;
        }
    }
}
