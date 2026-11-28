package p456wa;

import E1.M;
import F9.k;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import T.a;
import android.graphics.Bitmap;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f82149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f82150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicSummaries f82151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f82152e;

    /* JADX WARN: Multi-variable type inference failed */
    public r(int i10, List<Bitmap> list, String str, MusicSummaries musicSummaries, l<? super MediaEntity, Unit> lVar) {
        this.f82148a = i10;
        this.f82149b = list;
        this.f82150c = str;
        this.f82151d = musicSummaries;
        this.f82152e = lVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            J0.a(C2062f1.d(aVar, 1.0f), this.f82148a, this.f82149b, interfaceC6988n2, 6);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = h.c(aVar, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            interfaceC6988n2.P(280501107);
            String str = this.f82150c;
            if (str != null) {
                C6703v.a(0, null, str, interfaceC6988n2);
            }
            interfaceC6988n2.J();
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            M.c(new C2100x0(1.0f, true), interfaceC6988n2);
            C6703v.f(this.f82151d, this.f82152e, interfaceC6988n2, 6);
            M.c(O0.j(aVar, 0.0f, 0.0f, 0.0f, C6704w.f82190d, 7), interfaceC6988n2);
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
