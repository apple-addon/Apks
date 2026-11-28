package X8;

import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.S0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f25948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25950d;

    public /* synthetic */ S(S0 s10, MediaEntity mediaEntity, int i10, int i11) {
        this.f25947a = i11;
        this.f25950d = s10;
        this.f25948b = mediaEntity;
        this.f25949c = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f25947a) {
            case 0:
                kotlin.jvm.internal.l.d(view);
                return ((C3492t0) this.f25950d).q(this.f25948b, view, this.f25949c, null);
            case 1:
                return CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$1(this.f25948b, (CollaboratorsEpoxyController) this.f25950d, this.f25949c, view);
            default:
                kotlin.jvm.internal.l.d(view);
                return ((S0) this.f25950d).q(this.f25948b, view, this.f25949c, null);
        }
    }

    public /* synthetic */ S(MediaEntity mediaEntity, CollaboratorsEpoxyController collaboratorsEpoxyController, int i10) {
        this.f25947a = 1;
        this.f25948b = mediaEntity;
        this.f25950d = collaboratorsEpoxyController;
        this.f25949c = i10;
    }
}
