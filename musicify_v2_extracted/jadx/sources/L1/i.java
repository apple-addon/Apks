package L1;

import androidx.compose.ui.tooling.PreviewActivity;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.ui.modal.O0;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.F;
import p042bi.o;
import p233l0.P0;
import p291o1.C5567i;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.r1;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11378c;

    public /* synthetic */ i(Object obj, int i10, Object obj2) {
        this.f11376a = i10;
        this.f11377b = obj;
        this.f11378c = obj2;
    }

    /* JADX WARN: Type inference failed for: r6v19, types: [T, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        int i10 = 0;
        Object obj = this.f11378c;
        Object obj2 = this.f11377b;
        switch (this.f11376a) {
            case 0:
                int i11 = PreviewActivity.f30175W;
                InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) obj2;
                interfaceC6996r0.f((interfaceC6996r0.p() + 1) % ((Object[]) obj).length);
                return Unit.f62964a;
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) obj2).showModalBottomSheet((O0) obj);
                return Unit.f62964a;
            case 2:
                int i12 = LibraryComposeContentFragment.f44381U;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                for (Object obj3 : (List) interfaceC7000t0.getValue()) {
                    int i13 = i10 + 1;
                    if (i10 < 0) {
                        o.z();
                        throw null;
                    }
                    MediaEntity mediaEntity = (MediaEntity) obj3;
                    mediaEntity.getTitle();
                    mediaEntity.getPersistentId();
                    i10 = i13;
                }
                ((LibraryComposeContentFragment) obj2).getLibraryViewModel().cacheNewItemPositions((List) interfaceC7000t0.getValue());
                return Unit.f62964a;
            case 3:
                ((p) obj2).invoke(EnumC3996m.OVERFLOW, Integer.valueOf(((EnumC3996m) obj).getId()));
                return Unit.f62964a;
            case 4:
                ((F) obj2).f62969a = ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 5:
                P0 p8 = (P0) obj2;
                p8.f63079V.d();
                int i14 = (p8.f14366H && ((r1) C5567i.a(p8, C5675o0.f67977t)).b()) ? 1 : 2;
                D d10 = (D) obj;
                int i15 = d10.f62967a;
                int i16 = i14 * i15;
                d10.f62967a = i15 * (-1);
                return Integer.valueOf(i16);
            default:
                ((p) obj2).invoke(0, (List) obj);
                return Unit.f62964a;
        }
    }
}
