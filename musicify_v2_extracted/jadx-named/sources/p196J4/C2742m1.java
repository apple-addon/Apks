package p196J4;

import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.C14177q0;
import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p307Od.InterfaceC4472c;
import p328Pd.InterfaceC4612b;
import p603dc.C18088c;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.m1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2742m1 implements C0549w.a, InterfaceC4612b.a, InterfaceC10419e0, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8847a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8848b;

    public /* synthetic */ C2742m1(Object obj, int i10) {
        this.f8847a = i10;
        this.f8848b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f8848b;
        switch (this.f8847a) {
            case 3:
                Throwable updateLibraryResult = (Throwable) obj;
                InterfaceC12784J.a aVar = InterfaceC12784J.f45292t;
                C19981l.m26525g(updateLibraryResult, "updateLibraryResult");
                C18088c.m24077d("BaseVM", "updateLibrary: " + updateLibraryResult.getMessage(), true);
                InterfaceC12784J interfaceC12784J = (InterfaceC12784J) obj2;
                interfaceC12784J.getClass();
                interfaceC12784J.showLoader(false);
                interfaceC12784J.getLibraryViewModel().updatePullToRefreshState(false);
                if (interfaceC12784J.getViewLifecycleOwnerLiveData().getValue() != null) {
                    interfaceC12784J.m16571a1(SVMediaError.EnumC10513a.Unknown);
                }
                break;
            default:
                ((InterfaceC0873e) obj2).accept((AbstractC10525l) obj);
                break;
        }
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        return ((InterfaceC4472c) this.f8848b).mo6805c();
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildModels$lambda$4$lambda$1((LibraryMainContentEpoxyController) this.f8848b, (C14177q0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onRepeatModeChanged(((C2754o1.c) this.f8848b).f8969a.f8906h);
    }
}
