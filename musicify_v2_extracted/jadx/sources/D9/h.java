package D9;

import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.model.BaseContentItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2808b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f2807a = i10;
        this.f2808b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2808b;
        switch (this.f2807a) {
            case 0:
                BaseContentItem baseContentItem = ((i) obj).f2811i;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                F9.o.a(baseContentItem, AppleMusicApplication.a.a());
                break;
            case 1:
                CollaboratorsEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$11((CollaboratorsEpoxyController) obj, view);
                break;
            default:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                ((PlaylistFragment) obj).B1().clonePlWithNonCollaboratableContent();
                break;
        }
    }
}
