package V;

import S.C2057e;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: V.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2516g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23134a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23136c;

    public /* synthetic */ C2516g(int i10, O0.i iVar, String str) {
        this.f23135b = iVar;
        this.f23136c = str;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23134a) {
            case 0:
                O1.c cVar = (O1.c) obj;
                O1.a aVar = (O1.a) obj2;
                if (O1.a.h(aVar.f14391a) == Integer.MAX_VALUE) {
                    R.d.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iH = O1.a.h(aVar.f14391a);
                C2057e.InterfaceC0196e interfaceC0196e = (C2057e.InterfaceC0196e) this.f23136c;
                int[] iArrL0 = p042bi.v.L0(((InterfaceC2511b.a) this.f23135b).a(iH, cVar.x0(interfaceC0196e.a())));
                int[] iArr = new int[iArrL0.length];
                interfaceC0196e.c(cVar, iH, iArrL0, O1.n.Ltr, iArr);
                return new P(iArrL0, iArr);
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                O0.i iVar = (O0.i) this.f23135b;
                D1.v.b((String) this.f23136c, iVar, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C2516g(InterfaceC2511b.a aVar, C2057e.InterfaceC0196e interfaceC0196e) {
        this.f23135b = aVar;
        this.f23136c = interfaceC0196e;
    }
}
