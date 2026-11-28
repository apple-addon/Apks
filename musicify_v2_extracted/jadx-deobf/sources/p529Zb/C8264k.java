package p529Zb;

import com.apple.android.music.collection.mediaapi.fragment.C11039y0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p477X.C7541d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C8264k implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28695a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f28696b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28697c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f28698d;

    public /* synthetic */ C8264k(int i10, InterfaceC4052G interfaceC4052G, C7541d c7541d) {
        this.f28697c = interfaceC4052G;
        this.f28698d = c7541d;
        this.f28696b = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f28697c;
        int i10 = this.f28696b;
        Object obj2 = this.f28698d;
        switch (this.f28695a) {
            case 0:
                ((InterfaceC21237p) obj).invoke(Integer.valueOf(i10), (List) obj2);
                break;
            default:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C4101g.m6221c((InterfaceC4052G) obj, null, null, new C11039y0((C7541d) obj2, i10, null), 3);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C8264k(int i10, List list, InterfaceC21237p interfaceC21237p) {
        this.f28697c = interfaceC21237p;
        this.f28696b = i10;
        this.f28698d = list;
    }
}
