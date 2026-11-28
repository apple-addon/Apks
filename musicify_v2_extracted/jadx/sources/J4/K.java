package J4;

import C3.C1004w;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C4035q0;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements C1004w.a, com.airbnb.epoxy.e0, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8158b;

    public /* synthetic */ K(Object obj, int i10) {
        this.f8157a = i10;
        this.f8158b = obj;
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$4$lambda$2((LibraryMainContentEpoxyController) this.f8158b, (C4035q0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        z3.F.c cVar = (z3.F.c) obj;
        switch (this.f8157a) {
            case 0:
                cVar.onAvailableCommandsChanged(((C1391e1) this.f8158b).f8520z);
                break;
            default:
                cVar.onVolumeChanged(((m4) this.f8158b).f8809n);
                break;
        }
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((Ba.d0) this.f8158b).invoke(obj);
    }
}
