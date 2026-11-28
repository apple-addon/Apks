package S;

import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p057cb.C3153b0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2089s implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18843a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f18844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f18846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f18847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f18848f;

    public /* synthetic */ C2089s(O0.i iVar, O0.e eVar, H0.h hVar, int i10, int i11) {
        this.f18844b = iVar;
        this.f18847e = eVar;
        this.f18848f = hVar;
        this.f18845c = i10;
        this.f18846d = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18843a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f18845c | 1);
                H0.h hVar = (H0.h) this.f18848f;
                C2093u.a(this.f18844b, (O0.e) this.f18847e, hVar, (InterfaceC6988n) obj, iM, this.f18846d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f18845c | 1);
                p308oi.a aVar = (p308oi.a) this.f18848f;
                C3153b0.c((p308oi.a) this.f18847e, this.f18844b, aVar, (InterfaceC6988n) obj, iM2, this.f18846d);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2089s(p308oi.a aVar, O0.i iVar, p308oi.a aVar2, int i10, int i11) {
        this.f18847e = aVar;
        this.f18844b = iVar;
        this.f18848f = aVar2;
        this.f18845c = i10;
        this.f18846d = i11;
    }
}
