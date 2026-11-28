package p389Sb;

import android.view.View;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p581cb.C10222b0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6108o implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20608a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20609b;

    public /* synthetic */ C6108o(int i10, int i11, Object obj) {
        this.f20608a = i11;
        this.f20609b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        C11950t0 c11950t0;
        Object obj3 = this.f20609b;
        switch (this.f20608a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C6157v) obj3).m8448a((InterfaceC25604n) obj, C13017o.m16738m(7));
                break;
            case 1:
                ((Integer) obj2).getClass();
                C10222b0.m14729f((String) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(mediaEntity, "mediaEntity");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj3;
                libraryComposeContentFragment.setPlayActivityFeatureName("library / recently_added");
                if (!LibraryStateInterpretor.generateState(libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState()).isAddMusicMode() && (c11950t0 = libraryComposeContentFragment.f45613M) != null) {
                    View viewRequireView = libraryComposeContentFragment.requireView();
                    C19981l.m26524f(viewRequireView, "requireView(...)");
                    c11950t0.mo2721q(mediaEntity, viewRequireView, iIntValue, null);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C6108o(LibraryComposeContentFragment libraryComposeContentFragment) {
        this.f20608a = 2;
        this.f20609b = libraryComposeContentFragment;
    }
}
