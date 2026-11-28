package p485X8;

import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.InterfaceC11585S0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: X8.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC7702S implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26296a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f26297b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26298c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f26299d;

    public /* synthetic */ ViewOnLongClickListenerC7702S(InterfaceC11585S0 interfaceC11585S0, MediaEntity mediaEntity, int i10, int i11) {
        this.f26296a = i11;
        this.f26299d = interfaceC11585S0;
        this.f26297b = mediaEntity;
        this.f26298c = i10;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f26296a) {
            case 0:
                C19981l.m26522d(view);
                return ((C11950t0) this.f26299d).mo2721q(this.f26297b, view, this.f26298c, null);
            case 1:
                return CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$1(this.f26297b, (CollaboratorsEpoxyController) this.f26299d, this.f26298c, view);
            default:
                C19981l.m26522d(view);
                return ((InterfaceC11585S0) this.f26299d).mo2721q(this.f26297b, view, this.f26298c, null);
        }
    }

    public /* synthetic */ ViewOnLongClickListenerC7702S(MediaEntity mediaEntity, CollaboratorsEpoxyController collaboratorsEpoxyController, int i10) {
        this.f26296a = 1;
        this.f26297b = mediaEntity;
        this.f26299d = collaboratorsEpoxyController;
        this.f26298c = i10;
    }
}
