package G8;

import C3.C1004w;
import C3.InterfaceC0997o;
import J4.C1394f;
import J4.C1452q2;
import J4.G2;
import J4.i4;
import J4.m4;
import J4.n4;
import Uf.E;
import com.apple.android.music.common.N;
import com.apple.android.music.common.O;
import com.apple.android.music.model.CollectionItemView;
import p509z3.C7059w;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Dh.e, C1004w.a, i4.f, InterfaceC0997o, W0.i, Dh.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5097b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f5096a = i10;
        this.f5097b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        switch (this.f5096a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((x) this.f5097b).k("addDownloadablePlaylist query operation resulted in ERROR " + it.getMessage() + " ");
                break;
            default:
                ((C1394f) this.f5097b).h((n4) obj);
                break;
        }
    }

    @Override // J4.i4.f
    public Object g(G2 g10, C1452q2.e eVar, int i10) {
        return g10.r(eVar, E.E((C7059w) this.f5097b));
    }

    @Override // W0.i
    public double h(double d10) {
        float[] fArr = W0.e.f24662a;
        return W0.e.a((W0.p) this.f5097b, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((F.c) obj).onDeviceInfoChanged(((m4) this.f5097b).f8814s);
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        O o10 = (O) obj;
        ((N) this.f5097b).getClass();
        CollectionItemView collectionItemView = o10.f40600d;
        boolean z10 = collectionItemView.getImageUrl(o10.f40599c) == null;
        collectionItemView.getId();
        collectionItemView.getTitle();
        return z10;
    }
}
