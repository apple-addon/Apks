package H0;

import kotlin.Unit;
import p435v7.E;
import p435v7.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5932a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f5933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5939h;

    public /* synthetic */ g(h hVar, String str, Boolean bool, N.d dVar, Object obj, Object obj2, int i10) {
        this.f5933b = hVar;
        this.f5935d = str;
        this.f5936e = bool;
        this.f5937f = dVar;
        this.f5938g = obj;
        this.f5939h = obj2;
        this.f5934c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5932a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f5934c) | 1;
                Boolean bool = (Boolean) this.f5936e;
                Object obj3 = this.f5939h;
                this.f5933b.d((String) this.f5935d, bool, (N.d) this.f5937f, this.f5938g, obj3, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f5934c | 1);
                F f10 = (F) this.f5936e;
                h hVar = this.f5933b;
                h hVar2 = (h) this.f5937f;
                h hVar3 = (h) this.f5938g;
                h hVar4 = (h) this.f5939h;
                E.j((O0.i) this.f5935d, f10, hVar, hVar2, hVar3, hVar4, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ g(O0.i iVar, F f10, h hVar, h hVar2, h hVar3, h hVar4, int i10) {
        this.f5935d = iVar;
        this.f5936e = f10;
        this.f5933b = hVar;
        this.f5937f = hVar2;
        this.f5938g = hVar3;
        this.f5939h = hVar4;
        this.f5934c = i10;
    }
}
