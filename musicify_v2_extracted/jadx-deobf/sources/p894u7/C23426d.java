package p894u7;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p007A7.InterfaceC0088a;
import p089E1.C0953M;
import p112F3.C1255m;
import p151H0.C1852h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5057c;
import p368Rb.C5068n;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: u7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23426d {
    /* JADX INFO: renamed from: a */
    public static final void m29718a(final InterfaceC4280i interfaceC4280i, final InterfaceC0088a interfaceC0088a, final C1852h c1852h, final C1852h c1852h2, final C1852h c1852h3, final C1852h c1852h4, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(311820096);
        int i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC0088a) ? 32 : 16) | (c25613qMo31819i.mo31797C(c1852h) ? 256 : 128) | (c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(c1852h3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(c1852h4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1567185061);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            if (c1852h != null) {
                c1852h.invoke(c25613qMo31819i, Integer.valueOf((i11 >> 6) & 14));
                C0953M.m1662c(C5589f1.m8195f(aVar2, C23427e.f78241a), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1567192667);
            if (interfaceC0088a != null) {
                int i12 = i11 >> 9;
                m29719b(interfaceC0088a, c1852h3, c1852h4, c25613qMo31819i, ((i11 >> 3) & 14) | (i12 & 112) | (i12 & 896));
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1567199007);
            if (c1852h2 != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar2, C23427e.f78241a), c25613qMo31819i);
                c1852h2.invoke(c25613qMo31819i, Integer.valueOf((i11 >> 9) & 14));
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC0088a, c1852h, c1852h2, c1852h3, c1852h4, i10) { // from class: u7.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC0088a f78228b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f78229c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f78230d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C1852h f78231e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C1852h f78232f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C1852h c1852h5 = this.f78231e;
                    C1852h c1852h6 = this.f78232f;
                    C23426d.m29718a(this.f78227a, this.f78228b, this.f78229c, this.f78230d, c1852h5, c1852h6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m29719b(final InterfaceC0088a footerData, final C1852h c1852h, final C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(footerData, "footerData");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1767810014);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(footerData) : c25613qMo31819i.mo31797C(footerData) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            long jM2189c = C1255m.m2189c(C5057c.m7359b(c25613qMo31819i).f17210d.f66788b);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i);
            c25613qMo31819i.mo31810P(1276249736);
            if (c1852h != null) {
                c1852h.invoke(c25613qMo31819i, Integer.valueOf((i11 >> 3) & 14));
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1276251864);
            if (footerData.mo227a() > 0) {
                m29720c(footerData.mo228b(), footerData.mo227a(), jM2189c, c25665xM24823d, c25613qMo31819i, 0);
            }
            c25613qMo31819i.m31917Y(false);
            if (c1852h2 != null) {
                c1852h2.invoke(c25613qMo31819i, Integer.valueOf((i11 >> 6) & 14));
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: u7.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C23426d.m29719b(footerData, c1852h3, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29720c(final int i10, final long j10, final long j11, final C25665X c25665x, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        String strM6519r;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-183468036);
        int i13 = i11 | (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31816f(j11) ? 256 : 128) | (c25613qMo31819i.mo31809O(c25665x) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.mo31810P(-1391831871);
            int i14 = i13 & 112;
            boolean z10 = i14 == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = Integer.valueOf((int) TimeUnit.MILLISECONDS.toHours(j10));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            int iIntValue = ((Number) objMo31795A).intValue();
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1391827768);
            boolean z11 = i14 == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                i12 = iIntValue;
                int minutes = (int) (timeUnit.toMinutes(j10) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(j10)));
                objMo31795A2 = Integer.valueOf((minutes == 0 && i12 == 0) ? 1 : minutes);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                i12 = iIntValue;
            }
            int iIntValue2 = ((Number) objMo31795A2).intValue();
            c25613qMo31819i.m31917Y(false);
            String strM6518q = C4303q.m6518q(R.plurals.song_number, i10, new Object[]{Integer.valueOf(i10)}, c25613qMo31819i);
            if (i12 > 0 && iIntValue2 > 0) {
                c25613qMo31819i.mo31810P(-196470704);
                strM6519r = C4303q.m6519r(R.string.collection_duration_with_hour, new Object[]{strM6518q, C4303q.m6518q(R.plurals.duration_in_hours, i12, new Object[]{Integer.valueOf(i12)}, c25613qMo31819i), C4303q.m6518q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c25613qMo31819i)}, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else if (i12 > 0) {
                c25613qMo31819i.mo31810P(-196122357);
                strM6519r = C4303q.m6519r(R.string.collection_duration, new Object[]{strM6518q, C4303q.m6518q(R.plurals.duration_in_hours, i12, new Object[]{Integer.valueOf(i12)}, c25613qMo31819i)}, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-195899901);
                strM6519r = C4303q.m6519r(R.string.collection_duration, new Object[]{strM6518q, C4303q.m6518q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, c25613qMo31819i)}, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(strM6519r, null, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, c25613q, i13 & 896, (i13 << 12) & 29360128, 131066);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, j10, j11, c25665x, i11) { // from class: u7.c

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f78237a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f78238b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f78239c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C25665X f78240d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C25665X c25665x2 = this.f78240d;
                    C23426d.m29720c(this.f78237a, this.f78238b, this.f78239c, c25665x2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
