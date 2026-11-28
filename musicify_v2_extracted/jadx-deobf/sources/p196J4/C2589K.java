package p196J4;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.C14177q0;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import p032Ba.C0310d0;
import p047C3.C0549w;
import p452Ve.InterfaceC7197g;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2589K implements C0549w.a, InterfaceC10419e0, InterfaceC7197g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8250a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8251b;

    public /* synthetic */ C2589K(Object obj, int i10) {
        this.f8250a = i10;
        this.f8251b = obj;
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$4$lambda$2((LibraryMainContentEpoxyController) this.f8251b, (C14177q0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f8250a) {
            case 0:
                cVar.onAvailableCommandsChanged(((C2694e1) this.f8251b).f8617z);
                break;
            default:
                cVar.onVolumeChanged(((C2745m4) this.f8251b).f8912n);
                break;
        }
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((C0310d0) this.f8251b).invoke(obj);
    }
}
