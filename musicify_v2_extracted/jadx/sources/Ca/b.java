package Ca;

import android.view.View;
import com.apple.android.music.common.S0;
import com.apple.android.music.sdk.ApproveAccessFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2106b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2105a = i10;
        this.f2106b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2105a) {
            case 0:
                ((ApproveAccessFragment) this.f2106b).d1(false);
                break;
            default:
                ((S0) this.f2106b).h(view);
                break;
        }
    }
}
