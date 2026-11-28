package Zb;

import Nj.C1699g;
import Nj.G;
import X.C2677d;
import com.apple.android.music.collection.mediaapi.fragment.C3336y0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28293a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28296d;

    public /* synthetic */ k(int i10, G g10, C2677d c2677d) {
        this.f28295c = g10;
        this.f28296d = c2677d;
        this.f28294b = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f28295c;
        int i10 = this.f28294b;
        Object obj2 = this.f28296d;
        switch (this.f28293a) {
            case 0:
                ((p) obj).invoke(Integer.valueOf(i10), (List) obj2);
                break;
            default:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                C1699g.c((G) obj, null, null, new C3336y0((C2677d) obj2, i10, null), 3);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ k(int i10, List list, p pVar) {
        this.f28295c = pVar;
        this.f28294b = i10;
        this.f28296d = list;
    }
}
