package p221k8;

import Ba.C;
import Gj.f;
import N8.d;
import N8.q;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.T0;
import Sb.C2298v;
import Sb.R3;
import U.C2403c;
import U.L;
import android.os.Bundle;
import com.apple.android.music.concerts.l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.o;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p308oi.s;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ List<C.d> f62191H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f62192L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f62193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f62194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f62195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f62196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f62197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f62198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> f62199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f62200h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f62201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f62202k;
    public final /* synthetic */ p<String, String, Unit> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> f62203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> f62204y;

    /* JADX WARN: Multi-variable type inference failed */
    public U(l lVar, L l, InterfaceC7000t0<Boolean> interfaceC7000t0, q qVar, p308oi.l<? super String, Unit> lVar2, p308oi.l<? super MediaEntity, Unit> lVar3, s<? super String, ? super LocalDateTime, ? super LocalDateTime, ? super ZoneId, ? super String, Unit> sVar, p308oi.l<? super MediaEntity, Unit> lVar4, p308oi.l<? super MediaEntity, Unit> lVar5, d dVar, p<? super String, ? super String, Unit> pVar, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar2, p308oi.q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar3, List<C.d> list, a<Unit> aVar) {
        this.f62193a = lVar;
        this.f62194b = l;
        this.f62195c = interfaceC7000t0;
        this.f62196d = qVar;
        this.f62197e = lVar2;
        this.f62198f = lVar3;
        this.f62199g = sVar;
        this.f62200h = lVar4;
        this.f62201j = lVar5;
        this.f62202k = dVar;
        this.l = pVar;
        this.f62203x = qVar2;
        this.f62204y = qVar3;
        this.f62191H = list;
        this.f62192L = aVar;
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
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            C5525w c5525wM = f.m(interfaceC6988n2);
            i iVarK = f.k(aVar, c5525wM, 0.0f, 6);
            final l lVar = this.f62193a;
            l.c cVar = (l.c) lVar;
            C5226t.a(0, 0, iVarK, cVar.f42884e.getArtworkBGColor(), cVar.f42884e.getImageUrl(), interfaceC6988n2);
            i iVarB = ExtensionsKt.b(f.k(c2086q.b(), c5525wM, 0.0f, 6), "concert_details_lazy_column", interfaceC6988n2);
            C2298v.f20504a.getClass();
            T0 t0E = C2298v.e(false, 0.0f, interfaceC6988n2, BR.showDescription, 3);
            E1 e10 = n.f17008c;
            T0 t0E2 = ExtensionsKt.e(t0E, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, 0.0f, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, 0.0f, interfaceC6988n2, 10);
            interfaceC6988n2.P(-366074760);
            boolean zC = interfaceC6988n2.C(lVar);
            final InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f62195c;
            boolean zO = zC | interfaceC6988n2.O(interfaceC7000t0);
            final q qVar = this.f62196d;
            boolean zC2 = zO | interfaceC6988n2.C(qVar);
            final p308oi.l<String, Unit> lVar2 = this.f62197e;
            boolean zO2 = zC2 | interfaceC6988n2.O(lVar2);
            final p308oi.l<MediaEntity, Unit> lVar3 = this.f62198f;
            boolean zO3 = zO2 | interfaceC6988n2.O(lVar3);
            final s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> sVar = this.f62199g;
            boolean zO4 = zO3 | interfaceC6988n2.O(sVar);
            final p308oi.l<MediaEntity, Unit> lVar4 = this.f62200h;
            boolean zO5 = zO4 | interfaceC6988n2.O(lVar4);
            final p308oi.l<MediaEntity, Unit> lVar5 = this.f62201j;
            boolean zO6 = zO5 | interfaceC6988n2.O(lVar5);
            final d dVar = this.f62202k;
            boolean zC3 = zO6 | interfaceC6988n2.C(dVar);
            final p<String, String, Unit> pVar = this.l;
            boolean zO7 = zC3 | interfaceC6988n2.O(pVar);
            final p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar2 = this.f62203x;
            boolean zO8 = zO7 | interfaceC6988n2.O(qVar2);
            final p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar3 = this.f62204y;
            boolean zO9 = zO8 | interfaceC6988n2.O(qVar3);
            Object objA = interfaceC6988n2.A();
            if (zO9 || objA == InterfaceC6988n.a.f86081a) {
                p308oi.l lVar6 = new p308oi.l() { // from class: k8.E
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        a aVar3;
                        U.E LazyColumn = (U.E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        l lVar7 = lVar;
                        l.c cVar2 = (l.c) lVar7;
                        MediaEntity mediaEntity = cVar2.f42887h;
                        char c10 = 3;
                        U.E.f(LazyColumn, null, new H0.h(-1456466410, new G(lVar7), true), 3);
                        q qVar4 = qVar;
                        List<Ticket> list = cVar2.f42888i;
                        MediaEntity mediaEntity2 = cVar2.f42886g;
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        p308oi.l lVar8 = lVar2;
                        p308oi.l lVar9 = lVar3;
                        U.E.f(LazyColumn, null, new H0.h(513196863, new K(list, mediaEntity2, interfaceC7000t1, qVar4, lVar8, lVar9, mediaEntity, lVar7), true), 3);
                        U.E.f(LazyColumn, null, new H0.h(-1140740642, new M(lVar7, sVar, qVar4, lVar4, lVar8), true), 3);
                        d dVar2 = dVar;
                        if (mediaEntity != null) {
                            U.E.f(LazyColumn, null, new H0.h(-1971005541, new P(mediaEntity, lVar5, lVar9, dVar2), true), 3);
                        }
                        int i10 = 0;
                        for (Object obj2 : cVar2.f42891m) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                o.z();
                                throw null;
                            }
                            Pair pair = (Pair) obj2;
                            final String str = (String) pair.component1();
                            Relationship relationship = (Relationship) pair.component2();
                            MediaEntity[] entities = relationship.getEntities();
                            List listM0 = entities != null ? p042bi.n.m0(entities) : null;
                            final String href = relationship.getHref();
                            List list2 = listM0;
                            if (list2 != null && !list2.isEmpty()) {
                                String title = relationship.getTitle();
                                if (href == null || href.length() == 0) {
                                    aVar3 = null;
                                } else {
                                    final p pVar2 = pVar;
                                    aVar3 = new a() { // from class: k8.F
                                        @Override // p308oi.a
                                        public final Object invoke() {
                                            pVar2.invoke(str, href);
                                            return Unit.f62964a;
                                        }
                                    };
                                }
                                R3.a(LazyColumn, null, null, title, listM0, str, null, 0, 0.0f, aVar3, new Aa.n(qVar2, 3), new Aa.o(qVar3, 4), BR.userName);
                            }
                            U.E.f(LazyColumn, null, new H0.h(1250771480, new S(dVar2, listM0, str, i10, relationship), true), 3);
                            c10 = 3;
                            dVar2 = dVar2;
                            i10 = i11;
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(lVar6);
                objA = lVar6;
            }
            interfaceC6988n2.J();
            C2403c.a(iVarB, this.f62194b, t0E2, null, null, null, false, null, (p308oi.l) objA, interfaceC6988n2, 0, 504);
            F.a(n.f17007b.b(c5525wM), H0.i.c(697343499, true, new T(this.f62191H, this.f62192L), interfaceC6988n2), interfaceC6988n2, 56);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
