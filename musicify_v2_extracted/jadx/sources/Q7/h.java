package Q7;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p181i9.c f15710c;

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (1112 == i10) {
            return R.layout.subscription_upsell_button;
        }
        return 1113 == i10 ? R.layout.inapp_banner : this.f15710c.b(i10);
    }

    @Override // com.apple.android.music.common.C3568x
    public final void c(w0 w0Var) {
        this.f42693b = w0Var;
        this.f15710c.f42693b = w0Var;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        int iD = super.d(i10, collectionItemView);
        return (iD == 1112 || iD == 1113) ? iD : this.f15710c.d(i10, collectionItemView);
    }
}
