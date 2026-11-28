package p235L1;

import androidx.compose.p555ui.tooling.PreviewActivity;
import bi.C10076o;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.player2.EnumC13977m;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19964F;
import p740l0.C20027P0;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21481r1;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: L1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3439i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11502a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11503b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11504c;

    public /* synthetic */ C3439i(Object obj, int i10, Object obj2) {
        this.f11502a = i10;
        this.f11503b = obj;
        this.f11504c = obj2;
    }

    /* JADX WARN: Type inference failed for: r6v19, types: [T, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = 0;
        Object obj = this.f11504c;
        Object obj2 = this.f11503b;
        switch (this.f11502a) {
            case 0:
                int i11 = PreviewActivity.f30615W;
                InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) obj2;
                interfaceC25617r0.mo31949f((interfaceC25617r0.mo31950p() + 1) % ((Object[]) obj).length);
                return Unit.f64582a;
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) obj2).showModalBottomSheet((C15390O0) obj);
                return Unit.f64582a;
            case 2:
                int i12 = LibraryComposeContentFragment.f45610U;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                for (Object obj3 : (List) interfaceC25623t0.getValue()) {
                    int i13 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    MediaEntity mediaEntity = (MediaEntity) obj3;
                    mediaEntity.getTitle();
                    mediaEntity.getPersistentId();
                    i10 = i13;
                }
                ((LibraryComposeContentFragment) obj2).getLibraryViewModel().cacheNewItemPositions((List) interfaceC25623t0.getValue());
                return Unit.f64582a;
            case 3:
                ((InterfaceC21237p) obj2).invoke(EnumC13977m.OVERFLOW, Integer.valueOf(((EnumC13977m) obj).getId()));
                return Unit.f64582a;
            case 4:
                ((C19964F) obj2).f64587a = ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 5:
                C20027P0 c20027p0 = (C20027P0) obj2;
                c20027p0.f64700V.m26627d();
                int i14 = (c20027p0.f14548H && ((InterfaceC21481r1) C21004i.m27763a(c20027p0, C21471o0.f69663t)).mo28151b()) ? 1 : 2;
                C19962D c19962d = (C19962D) obj;
                int i15 = c19962d.f64585a;
                int i16 = i14 * i15;
                c19962d.f64585a = i15 * (-1);
                return Integer.valueOf(i16);
            default:
                ((InterfaceC21237p) obj2).invoke(0, (List) obj);
                return Unit.f64582a;
        }
    }
}
