package p417u7;

import A7.a;
import E1.M;
import F3.m;
import H0.h;
import O0.c;
import O0.i;
import O1.q;
import Rb.C1874c;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final void a(final i iVar, final a aVar, final h hVar, final h hVar2, final h hVar3, final h hVar4, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(311820096);
        int i11 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.O(aVar) ? 32 : 16) | (c6994qI.C(hVar) ? 256 : 128) | (c6994qI.C(hVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(hVar3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(hVar4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(1567185061);
            i.a aVar3 = i.a.f14365a;
            if (hVar != null) {
                hVar.invoke(c6994qI, Integer.valueOf((i11 >> 6) & 14));
                M.c(C2062f1.f(aVar3, e.f76493a), c6994qI);
            }
            c6994qI.Y(false);
            c6994qI.P(1567192667);
            if (aVar != null) {
                int i12 = i11 >> 9;
                b(aVar, hVar3, hVar4, c6994qI, ((i11 >> 3) & 14) | (i12 & 112) | (i12 & 896));
            }
            c6994qI.Y(false);
            c6994qI.P(1567199007);
            if (hVar2 != null) {
                M.c(C2062f1.f(aVar3, e.f76493a), c6994qI);
                hVar2.invoke(c6994qI, Integer.valueOf((i11 >> 9) & 14));
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar, hVar, hVar2, hVar3, hVar4, i10) { // from class: u7.a

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ A7.a f76480b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ h f76481c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ h f76482d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ h f76483e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ h f76484f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    h hVar5 = this.f76483e;
                    h hVar6 = this.f76484f;
                    d.a(this.f76479a, this.f76480b, this.f76481c, this.f76482d, hVar5, hVar6, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final a footerData, final h hVar, final h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        l.g(footerData, "footerData");
        C6994q c6994qI = interfaceC6988n.i(-1767810014);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(footerData) : c6994qI.C(footerData) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar2) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            long jC = m.c(C1874c.b(c6994qI).f16994d.f65136b);
            X xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
            c6994qI.P(1276249736);
            if (hVar != null) {
                hVar.invoke(c6994qI, Integer.valueOf((i11 >> 3) & 14));
            }
            c6994qI.Y(false);
            c6994qI.P(1276251864);
            if (footerData.a() > 0) {
                c(footerData.b(), footerData.a(), jC, xD, c6994qI, 0);
            }
            c6994qI.Y(false);
            if (hVar2 != null) {
                hVar2.invoke(c6994qI, Integer.valueOf((i11 >> 6) & 14));
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: u7.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    d.b(footerData, hVar3, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final int i10, final long j10, final long j11, final X x10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        String strR;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-183468036);
        int i13 = i11 | (c6994qI.e(i10) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.f(j11) ? 256 : 128) | (c6994qI.O(x10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994qI.P(-1391831871);
            int i14 = i13 & 112;
            boolean z10 = i14 == 32;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = Integer.valueOf((int) TimeUnit.MILLISECONDS.toHours(j10));
                c6994qI.t(objA);
            }
            int iIntValue = ((Number) objA).intValue();
            c6994qI.Y(false);
            c6994qI.P(-1391827768);
            boolean z11 = i14 == 32;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                i12 = iIntValue;
                int minutes = (int) (timeUnit.toMinutes(j10) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j10)));
                objA2 = Integer.valueOf((minutes == 0 && i12 == 0) ? 1 : minutes);
                c6994qI.t(objA2);
            } else {
                i12 = iIntValue;
            }
            int iIntValue2 = ((Number) objA2).intValue();
            c6994qI.Y(false);
            String strQ = q.q(R.plurals.song_number, i10, new Object[]{Integer.valueOf(i10)}, c6994qI);
            if (i12 > 0 && iIntValue2 > 0) {
                c6994qI.P(-196470704);
                strR = q.r(R.string.collection_duration_with_hour, new Object[]{strQ, q.q(R.plurals.duration_in_hours, i12, new Object[]{Integer.valueOf(i12)}, c6994qI), q.q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c6994qI)}, c6994qI);
                c6994qI.Y(false);
            } else if (i12 > 0) {
                c6994qI.P(-196122357);
                strR = q.r(R.string.collection_duration, new Object[]{strQ, q.q(R.plurals.duration_in_hours, i12, new Object[]{Integer.valueOf(i12)}, c6994qI)}, c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-195899901);
                strR = q.r(R.string.collection_duration, new Object[]{strQ, q.q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c6994qI)}, c6994qI);
                c6994qI.Y(false);
            }
            c6994q = c6994qI;
            S5.b(strR, null, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, c6994q, i13 & 896, (i13 << 12) & 29360128, 131066);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, j10, j11, x10, i11) { // from class: u7.c

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f76489a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f76490b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f76491c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ X f76492d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    X x11 = this.f76492d;
                    d.c(this.f76489a, this.f76490b, this.f76491c, x11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
