package Ca;

import android.view.View;
import com.apple.android.music.sdk.ApproveAccessFragment;
import com.apple.android.music.search2.SearchLandingEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2104b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2103a = i10;
        this.f2104b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2103a) {
            case 0:
                ((ApproveAccessFragment) this.f2104b).d1(true);
                break;
            default:
                SearchLandingEpoxyController.onModelBound$lambda$16((SearchLandingEpoxyController) this.f2104b, view);
                break;
        }
    }
}
