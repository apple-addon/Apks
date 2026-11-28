package p138G8;

import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0876h;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2698f;
import p196J4.C2745m4;
import p196J4.C2751n4;
import p196J4.C2767q2;
import p434Uf.AbstractC6765E;
import p458W0.C7370e;
import p458W0.C7381p;
import p458W0.InterfaceC7374i;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: G8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1586g implements InterfaceC0873e, C0549w.a, BinderC2721i4.f, InterfaceC0540o, InterfaceC7374i, InterfaceC0876h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5134a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5135b;

    public /* synthetic */ C1586g(Object obj, int i10) {
        this.f5134a = i10;
        this.f5135b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        switch (this.f5134a) {
            case 0:
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                ((C1603x) this.f5135b).m2688k("addDownloadablePlaylist query operation resulted in ERROR " + it.getMessage() + " ");
                break;
            default:
                ((C2698f) this.f5135b).m4370h((C2751n4) obj);
                break;
        }
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        return c2572g2.m4227r(eVar, AbstractC6765E.m9119E((C25744w) this.f5135b));
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        float[] fArr = C7370e.f24984a;
        return C7370e.m9825a((C7381p) this.f5135b, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onDeviceInfoChanged(((C2745m4) this.f5135b).f8917s);
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        C11557O c11557o = (C11557O) obj;
        ((EnumC11551N) this.f5135b).getClass();
        CollectionItemView collectionItemView = c11557o.f41786d;
        boolean z10 = collectionItemView.getImageUrl(c11557o.f41785c) == null;
        collectionItemView.getId();
        collectionItemView.getTitle();
        return z10;
    }
}
