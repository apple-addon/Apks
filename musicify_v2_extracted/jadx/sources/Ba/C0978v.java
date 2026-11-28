package Ba;

import S.R0;
import Sb.C2332z5;
import Sb.g6;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Ba.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0978v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1196a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f1197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f1198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1201f;

    public /* synthetic */ C0978v(C c10, O0.i iVar, R0 r10, p025b1.d dVar, p308oi.a aVar, int i10) {
        this.f1199d = c10;
        this.f1197b = iVar;
        this.f1200e = r10;
        this.f1201f = dVar;
        this.f1198c = aVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1196a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(24577);
                p025b1.d dVar = (p025b1.d) this.f1201f;
                p308oi.a aVar = this.f1198c;
                ((C) this.f1199d).c(this.f1197b, (R0) this.f1200e, dVar, aVar, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(49);
                String str = (String) this.f1200e;
                String str2 = (String) this.f1201f;
                p308oi.a aVar2 = this.f1198c;
                g6.a(this.f1197b, (C2332z5) this.f1199d, str, str2, aVar2, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C0978v(O0.i iVar, C2332z5 c2332z5, String str, String str2, p308oi.a aVar, int i10) {
        this.f1197b = iVar;
        this.f1199d = c2332z5;
        this.f1200e = str;
        this.f1201f = str2;
        this.f1198c = aVar;
    }
}
