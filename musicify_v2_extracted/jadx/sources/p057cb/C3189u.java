package p057cb;

import H0.h;
import O0.i;
import S1.H;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.ui.modal.C4116p;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p024b0.T0;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3189u implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37144a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f37145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f37146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f37150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f37151h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f37152j;

    public /* synthetic */ C3189u(String str, l lVar, String str2, i iVar, h hVar, T0 t9, int i10, int i11) {
        this.f37149f = str;
        this.f37151h = lVar;
        this.f37150g = str2;
        this.f37145b = iVar;
        this.f37146c = hVar;
        this.f37152j = t9;
        this.f37147d = i10;
        this.f37148e = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37144a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(this.f37147d | 1);
                T0 t9 = (T0) this.f37152j;
                C3197y.c((String) this.f37149f, (l) this.f37151h, (String) this.f37150g, this.f37145b, this.f37146c, t9, (InterfaceC6988n) obj, iM, this.f37148e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = o.m(this.f37147d | 1);
                h hVar = (h) this.f37152j;
                C4116p.b((a) this.f37149f, this.f37145b, (H) this.f37150g, this.f37146c, (h) this.f37151h, hVar, (InterfaceC6988n) obj, iM2, this.f37148e);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3189u(a aVar, i iVar, H h3, h hVar, h hVar2, h hVar3, int i10, int i11) {
        this.f37149f = aVar;
        this.f37145b = iVar;
        this.f37150g = h3;
        this.f37146c = hVar;
        this.f37151h = hVar2;
        this.f37152j = hVar3;
        this.f37147d = i10;
        this.f37148e = i11;
    }
}
