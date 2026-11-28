package p075D9;

import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.model.BaseContentItem;
import p118F9.C1369o;

/* JADX INFO: renamed from: D9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC0831h implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2809a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2810b;

    public /* synthetic */ ViewOnClickListenerC0831h(Object obj, int i10) {
        this.f2809a = i10;
        this.f2810b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f2810b;
        switch (this.f2809a) {
            case 0:
                BaseContentItem baseContentItem = ((C0832i) obj).f2813i;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                C1369o.m2304a(baseContentItem, AppleMusicApplication.C10541a.m15193a());
                break;
            case 1:
                CollaboratorsEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$11((CollaboratorsEpoxyController) obj, view);
                break;
            default:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                ((PlaylistFragment) obj).m15531B1().clonePlWithNonCollaboratableContent();
                break;
        }
    }
}
