package Sb;

import android.view.View;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p057cb.C3153b0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2250o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20348b;

    public /* synthetic */ C2250o(int i10, int i11, Object obj) {
        this.f20347a = i11;
        this.f20348b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        C3492t0 c3492t0;
        Object obj3 = this.f20348b;
        switch (this.f20347a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C2298v) obj3).a((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(7));
                break;
            case 1:
                ((Integer) obj2).getClass();
                C3153b0.f((String) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj3;
                libraryComposeContentFragment.setPlayActivityFeatureName("library / recently_added");
                if (!LibraryStateInterpretor.generateState(libraryComposeContentFragment.getLibraryViewModel().getCurrentLibraryState()).isAddMusicMode() && (c3492t0 = libraryComposeContentFragment.f44384M) != null) {
                    View viewRequireView = libraryComposeContentFragment.requireView();
                    kotlin.jvm.internal.l.f(viewRequireView, "requireView(...)");
                    c3492t0.q(mediaEntity, viewRequireView, iIntValue, null);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2250o(LibraryComposeContentFragment libraryComposeContentFragment) {
        this.f20347a = 2;
        this.f20348b = libraryComposeContentFragment;
    }
}
