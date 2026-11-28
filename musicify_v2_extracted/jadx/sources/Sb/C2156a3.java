package Sb;

import S.C2057e;
import U.C2403c;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2156a3 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20028a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f20030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O0.i f20033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f20034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f20035h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f20036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f20037k;
    public final /* synthetic */ Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Object f20038x;

    public /* synthetic */ C2156a3(O0.i.a aVar, U.L l, S.T0 t9, C2057e.InterfaceC0196e interfaceC0196e, O0.e.b bVar, O.C c10, boolean z10, K.X0 x10, p308oi.l lVar, int i10, int i11) {
        this.f20033f = aVar;
        this.f20034g = l;
        this.f20035h = t9;
        this.f20036j = interfaceC0196e;
        this.f20037k = bVar;
        this.l = c10;
        this.f20029b = z10;
        this.f20038x = x10;
        this.f20030c = lVar;
        this.f20031d = i10;
        this.f20032e = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20028a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f20032e | 1);
                C2191f3.a(this.f20033f, this.f20031d, (p425ui.f) this.f20034g, (String) this.f20035h, (String) this.f20036j, (String) this.f20037k, (String) this.l, (String) this.f20038x, this.f20029b, this.f20030c, interfaceC6988n, iM);
                break;
            default:
                int iM2 = com.apple.android.music.library3.librarypin.o.m(this.f20031d | 1);
                C2403c.b((O0.i.a) this.f20033f, (U.L) this.f20034g, (S.T0) this.f20035h, (C2057e.InterfaceC0196e) this.f20036j, (O0.e.b) this.f20037k, (O.C) this.l, this.f20029b, (K.X0) this.f20038x, this.f20030c, interfaceC6988n, iM2, this.f20032e);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2156a3(O0.i iVar, int i10, p425ui.f fVar, String str, String str2, String str3, String str4, String str5, boolean z10, p308oi.l lVar, int i11) {
        this.f20033f = iVar;
        this.f20031d = i10;
        this.f20034g = fVar;
        this.f20035h = str;
        this.f20036j = str2;
        this.f20037k = str3;
        this.l = str4;
        this.f20038x = str5;
        this.f20029b = z10;
        this.f20030c = lVar;
        this.f20032e = i11;
    }
}
