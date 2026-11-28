package p912v7;

import com.apple.android.music.collection2.fragment.C11193c;
import com.apple.android.music.library3.C12895J;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0100f;
import p029B7.C0258c;
import p029B7.C0261f;
import p089E1.C0953M;
import p112F3.C1255m;
import p134G4.C1521c;
import p150H.C1779W;
import p151H0.C1851g;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2128m;
import p195J3.C2533x;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p368Rb.C5057c;
import p368Rb.C5058d;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5632u;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.C5649z1;
import p388Sa.C5809n;
import p389Sb.C5976W0;
import p397T.C6218a;
import p488Xb.C7782f;
import p568bc.C9922g;
import p731k8.C19804i2;
import p757m1.InterfaceC20508a0;
import p763m7.C20585d;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: v7.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23680E {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i f79190a = C24281v.m30492a(C5033b.m7328d(InterfaceC4280i.a.f14547a, 0.0f), new C5649z1(8));

    /* JADX INFO: renamed from: a */
    public static final void m30046a(final InterfaceC4280i interfaceC4280i, final C23681F c23681f, final boolean z10, final C1852h c1852h, final C1852h c1852h2, final C1852h c1852h3, final C1852h c1852h4, final C1852h c1852h5, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1838849322);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(c23681f) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31797C(c1852h4) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(c1852h5) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            EnumC23682G enumC23682G = c23681f.f79191a;
            if (z10 && enumC23682G == EnumC23682G.Compact) {
                c25613qMo31819i.mo31810P(578437473);
                int i12 = i11 & 126;
                int i13 = i11 >> 3;
                m30054i(interfaceC4280i, c23681f, c1852h, c1852h2, c1852h3, c1852h4, c1852h5, interfaceC21222a, c25613qMo31819i, (3670016 & i13) | i12 | 28032 | (458752 & i13) | (i13 & 29360128));
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            } else if (enumC23682G == EnumC23682G.Compact) {
                c25613qMo31819i.mo31810P(578453286);
                int i14 = i11 >> 6;
                m30052g(interfaceC4280i, c23681f, c1852h, c1852h2, c1852h3, c1852h5, interfaceC21222a, c25613qMo31819i, (i11 & 126) | 28032 | (i14 & 458752) | (i14 & 3670016));
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            } else if (enumC23682G == EnumC23682G.Wide) {
                c25613qMo31819i.mo31810P(578467104);
                m30055j(interfaceC4280i, c23681f, c1852h, c1852h2, c1852h3, c1852h5, c25613qMo31819i, (i11 & 126) | 28032 | ((i11 >> 6) & 458752));
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(752892801);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c23681f, z10, c1852h, c1852h2, c1852h3, c1852h4, c1852h5, interfaceC21222a, i10) { // from class: v7.y

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C23681F f79313b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f79314c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f79315d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C1852h f79316e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C1852h f79317f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1852h f79318g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C1852h f79319h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f79320j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(224257);
                    C23681F c23681f2 = this.f79313b;
                    C1852h c1852h6 = this.f79315d;
                    C1852h c1852h7 = this.f79316e;
                    C1852h c1852h8 = this.f79319h;
                    InterfaceC21222a interfaceC21222a2 = this.f79320j;
                    C23680E.m30046a(this.f79312a, c23681f2, this.f79314c, c1852h6, c1852h7, this.f79317f, this.f79318g, c1852h8, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30047b(InterfaceC4280i interfaceC4280i, C25672c c25672c, C23681F c23681f, C11193c c11193c, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i interfaceC4280i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1437242685);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(c25672c) ? 32 : 16) | (c25613qMo31819i.mo31809O(c23681f) ? 256 : 128);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            C5058d c5058dM7359b = C5057c.m7359b(c25613qMo31819i);
            C20585d.a aVar = c5058dM7359b.f17210d;
            long jM2189c = C1255m.m2189c(aVar.f66788b);
            long jM2189c2 = C1255m.m2189c(aVar.f66787a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23683H c23683h = c23681f.f79198h;
            C0953M.m1662c(C5589f1.m8195f(interfaceC4280i2, c23683h.f79208e), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-686516789);
            C5976W0.m8375a(null, c25672c, jM2189c, jM2189c2, c5058dM7359b.f17208b, 2, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c11193c, c25613qMo31819i, (i11 & 112) | 12779520, 1);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(2056075743);
            if (c23681f.f79191a == EnumC23682G.Wide) {
                C0953M.m1662c(C5589f1.m8195f(interfaceC4280i2, c23683h.f79209f), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12895J(interfaceC4280i2, c25672c, c23681f, c11193c, i10, 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30048c(final C23681F c23681f, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(600470157);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(c23681f) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
            C23706u c23706u = c23681f.f79203m;
            C23880C1.m30274a(C5589f1.m8194e(C5550O0.m8152j(interfaceC4280i2, 0.0f, c23706u.f79297b, 0.0f, 0.0f, 13), 1.0f), c23706u.f79296a, C1255m.m2189c(C5057c.m7359b(c25613qMo31819i).f17210d.f66796j), c25613qMo31819i, 0, 0);
            interfaceC4280i = interfaceC4280i2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23680E.m30048c(c23681f, interfaceC4280i, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30049d(C23681F c23681f, C0258c callbacks, C0261f metadata, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(callbacks, "callbacks");
        C19981l.m26525g(metadata, "metadata");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(683347392);
        if ((((c25613qMo31819i.mo31809O(c23681f) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(metadata) ? 256 : 128)) & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            m30051f(metadata.f926a, c23681f.f79199i.f79213a, metadata.f928c, metadata.f929d, metadata.f930e, c25613qMo31819i, 0);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C23683H c23683h = c23681f.f79198h;
            C0953M.m1662c(C5589f1.m8195f(aVar, c23683h.f79206c), c25613qMo31819i);
            m30050e(metadata.f927b, metadata.f930e, 0L, c23681f.f79200j, callbacks.f909a, c25613qMo31819i, 0);
            c25613qMo31819i = c25613qMo31819i;
            if (c1852h != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar, c23683h.f79207d), c25613qMo31819i);
                c1852h.invoke(c25613qMo31819i, 0);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C19804i2(c23681f, callbacks, metadata, c1852h, i10, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m30050e(final String str, final boolean z10, long j10, final C23684I c23684i, final C0100f c0100f, InterfaceC25604n interfaceC25604n, final int i10) {
        final long jM2189c;
        final long j11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-184388853);
        if (((i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | 128 | (c25613qMo31819i.mo31809O(c23684i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(c0100f) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ)) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            j11 = j10;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                jM2189c = C1255m.m2189c(C5057c.m7359b(c25613qMo31819i).f17210d.f66787a);
            } else {
                c25613qMo31819i.mo31803I();
                jM2189c = j10;
            }
            c25613qMo31819i.m31918Z();
            if (str.length() == 0) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(str, z10, jM2189c, c23684i, c0100f, i10) { // from class: v7.A

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ String f79167a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ boolean f79168b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ long f79169c;

                        /* JADX INFO: renamed from: d */
                        public final /* synthetic */ C23684I f79170d;

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ C0100f f79171e;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            String str2 = this.f79167a;
                            C23684I c23684i2 = this.f79170d;
                            C0100f c0100f2 = this.f79171e;
                            C23680E.m30050e(str2, this.f79168b, this.f79169c, c23684i2, c0100f2, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            long j12 = jM2189c;
            j11 = j12;
            C5632u.m8234a(null, null, C1853i.m3073c(2024384097, true, new C23679D(str, c23684i, z10, c0100f, j12), c25613qMo31819i), c25613qMo31819i, 3072, 7);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(str, z10, j11, c23684i, c0100f, i10) { // from class: v7.B

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f79172a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f79173b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f79174c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C23684I f79175d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C0100f f79176e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str2 = this.f79172a;
                    C23684I c23684i2 = this.f79175d;
                    C0100f c0100f2 = this.f79176e;
                    C23680E.m30050e(str2, this.f79173b, this.f79174c, c23684i2, c0100f2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m30051f(final String str, final C25665X c25665x, final boolean z10, final boolean z11, final boolean z12, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-581963260);
        int i11 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31809O(c25665x) ? 32 : 16) | (c25613qMo31819i.mo31815e(2) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31813c(z12) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            C20585d.a aVar = C5057c.m7359b(c25613qMo31819i).f17210d;
            long jM2189c = C1255m.m2189c(aVar.f66787a);
            long jM2189c2 = C1255m.m2189c(aVar.f66788b);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "com.apple.android.music:id/collection_header_title", c25613qMo31819i);
            if (z12) {
                interfaceC4280iM19296b = interfaceC4280iM19296b.mo6436d1(f79190a);
            }
            int i12 = (i11 << 3) & 8176;
            int i13 = i11 << 15;
            c25613q = c25613qMo31819i;
            C7782f.m10248a(interfaceC4280iM19296b, str, c25665x, 2, 0, jM2189c, jM2189c2, jM2189c2, z10, z11, null, c25613q, i12 | (234881024 & i13) | (i13 & 1879048192), 1040);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c25665x, z10, z11, z12, i10) { // from class: v7.v

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f79298a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C25665X f79299b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f79300c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f79301d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f79302e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str2 = this.f79298a;
                    C25665X c25665x2 = this.f79299b;
                    boolean z13 = this.f79301d;
                    boolean z14 = this.f79302e;
                    C23680E.m30051f(str2, c25665x2, this.f79300c, z13, z14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m30052g(final InterfaceC4280i interfaceC4280i, C23681F c23681f, final C1852h c1852h, final C1852h c1852h2, final C1852h c1852h3, C1852h c1852h4, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C5584e.l lVar;
        InterfaceC4280i.a aVar;
        final C1852h c1852h5;
        final C23681F c23681f2 = c23681f;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1217762586);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23681f2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((599187 & i12) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c1852h5 = c1852h4;
        } else {
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(interfaceC4280i, null, 3);
            C5584e.l lVar2 = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar2, aVar2, c25613qMo31819i, 6);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8212w, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(303473078);
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            if (c1852h3 != null) {
                InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C5589f1.m8194e(aVar4, 1.0f), null, 3);
                Boolean bool = Boolean.FALSE;
                Integer numValueOf2 = Integer.valueOf(((i12 >> 3) & 7168) | ((i12 >> 12) & 896) | 54);
                aVar = aVar4;
                lVar = lVar2;
                c1852h3.mo3070k(interfaceC4280iM8211v, bool, interfaceC21222a, c25613qMo31819i, numValueOf2);
            } else {
                lVar = lVar2;
                aVar = aVar4;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar, 1.0f), c23681f2.f79195e, 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            m30053h(C5589f1.m8211v(C5589f1.m8194e(aVar, 1.0f), null, 3), c23681f2, c1852h, c1852h2, c25613qMo31819i, (i12 & 112) | 6 | (i12 & 896) | (i12 & 7168));
            c23681f2 = c23681f2;
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(606725091);
            if (c1852h4 == null) {
                c1852h5 = c1852h4;
            } else {
                c1852h5 = c1852h4;
                c1852h5.invoke(c25613qMo31819i, Integer.valueOf((i12 >> 15) & 14));
            }
            c25613qMo31819i.m31917Y(false);
            m30048c(c23681f2, null, c25613qMo31819i, (i12 >> 3) & 14, 2);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.C
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23681F c23681f3 = c23681f2;
                    C1852h c1852h6 = c1852h;
                    C1852h c1852h7 = c1852h2;
                    C1852h c1852h8 = c1852h5;
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    C23680E.m30052g(interfaceC4280i, c23681f3, c1852h6, c1852h7, c1852h3, c1852h8, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m30053h(final InterfaceC4280i interfaceC4280i, final C23681F c23681f, final C1852h c1852h, final C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1261339617);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23681f) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM3011a = C1779W.m3011a(C5589f1.m8194e(interfaceC4280i, 1.0f), C2128m.m3508e(0.0f, 0.0f, null, 7), 2);
            C4276e.a aVar = c23681f.f79193c;
            C5584e.l lVar = C5584e.f18974c;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM3011a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8211v(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), null, 3), 0.0f, c23681f.f79198h.f79205b, 0.0f, 0.0f, 13);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c1852h.invoke(C5515B.f18790a, c25613qMo31819i, Integer.valueOf(((i11 >> 3) & 112) | 6));
            c25613qMo31819i.m31917Y(true);
            C2044B0.m3393g((i11 >> 9) & 14, c1852h2, c25613qMo31819i, true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.w
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23681F c23681f2 = c23681f;
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C23680E.m30053h(interfaceC4280i, c23681f2, c1852h3, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m30054i(final InterfaceC4280i interfaceC4280i, C23681F c23681f, final C1852h c1852h, final C1852h c1852h2, final C1852h c1852h3, final C1852h c1852h4, C1852h c1852h5, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21000g.a.e eVar;
        float f10;
        final C1852h c1852h6;
        final C23681F c23681f2 = c23681f;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1732098281);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23681f2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h5) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if ((4793491 & i12) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c1852h6 = c1852h5;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8194e(aVar3, 1.0f), 0.75f, false);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8136a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-2138018241);
            if (c1852h3 != null) {
                InterfaceC4280i interfaceC4280iM8229b = c5620q.m8229b();
                Boolean bool = Boolean.TRUE;
                Integer numValueOf2 = Integer.valueOf(((i12 >> 15) & 896) | 48 | ((i12 >> 3) & 7168));
                eVar = eVar2;
                f10 = 1.0f;
                c1852h3.mo3070k(interfaceC4280iM8229b, bool, interfaceC21222a, c25613qMo31819i, numValueOf2);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                eVar = eVar2;
                f10 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-2138013678);
            if (c1852h4 != null) {
                c1852h4.invoke(c5620q.m8229b(), c25613qMo31819i, Integer.valueOf((i12 >> 12) & 112));
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(C5589f1.m8194e(r18, f10), InterfaceC4274c.a.f14527h);
            float f11 = c23681f2.f79195e;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(interfaceC4280iMo8226a, f11, 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar3 = eVar;
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            m30053h(C5589f1.m8211v(C5589f1.m8194e(r18, 1.0f), null, 3), c23681f2, c1852h, c1852h2, c25613qMo31819i, (i12 & 896) | (i12 & 112) | 6 | (i12 & 7168));
            c23681f2 = c23681f2;
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C5589f1.m8194e(aVar3, 1.0f), f11, 0.0f, 2);
            C5647z c5647zM8244a3 = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a3, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-2137982010);
            if (c1852h5 == null) {
                c1852h6 = c1852h5;
            } else {
                c1852h6 = c1852h5;
                c1852h6.invoke(c25613qMo31819i, Integer.valueOf((i12 >> 18) & 14));
                Unit unit = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(false);
            m30048c(c23681f2, null, c25613qMo31819i, (i12 >> 3) & 14, 2);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: v7.z
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23681F c23681f3 = c23681f2;
                    C1852h c1852h7 = c1852h;
                    C1852h c1852h8 = c1852h2;
                    C1852h c1852h9 = c1852h6;
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    C23680E.m30054i(interfaceC4280i, c23681f3, c1852h7, c1852h8, c1852h3, c1852h4, c1852h9, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m30055j(InterfaceC4280i interfaceC4280i, C23681F c23681f, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC21000g.a.d dVar;
        float f10;
        boolean z10;
        C1852h c1852h5;
        C1852h c1852h6;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1580613827);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23681f) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i12 = i11;
        if ((74899 & i12) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c1852h5 = c1852h4;
            c1852h6 = c1852h2;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5584e.l lVar = C5584e.f18974c;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar2, 1.0f), 0.0f, 0.0f, 0.0f, c23681f.f79196f, 7);
            float f11 = c23681f.f79201k.f79292b;
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(interfaceC4280iM8152j, f11, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8197h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-131307422);
            if (c1852h3 != null) {
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8212w(aVar2, null, 3), f11);
                Boolean bool = Boolean.FALSE;
                c25613qMo31819i.mo31810P(-131301360);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5809n(5);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                z10 = false;
                c25613qMo31819i.m31917Y(false);
                dVar = dVar2;
                f10 = 1.0f;
                c1852h3.mo3070k(interfaceC4280iM8195f, bool, (InterfaceC21222a) objMo31795A, c25613qMo31819i, Integer.valueOf(((i12 >> 3) & 7168) | C13449BR.textColorOverride));
            } else {
                dVar = dVar2;
                f10 = 1.0f;
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            if (f10 <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM3011a = C1779W.m3011a(C5550O0.m8152j(new C5642x0(f10, true), 0.0f, 0.0f, c23681f.f79195e, 0.0f, 11), C2128m.m3508e(0.0f, 0.0f, null, 7), 2);
            C4276e.a aVar3 = c23681f.f79193c;
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar3, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM3011a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar3 = dVar;
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar3, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8197h2 = C5589f1.m8197h(C5589f1.m8194e(aVar2, f10), c23681f.f79197g, 0.0f, 2);
            C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18976e, aVar3, c25613qMo31819i, 6);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8197h2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a3, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar3, c25613qMo31819i);
            int i13 = i12 >> 3;
            c1852h.invoke(C5515B.f18790a, c25613qMo31819i, Integer.valueOf((i13 & 112) | 6));
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-571658469);
            if (c1852h4 == null) {
                c1852h5 = c1852h4;
            } else {
                c1852h5 = c1852h4;
                c1852h5.invoke(c25613qMo31819i, Integer.valueOf((i12 >> 15) & 14));
                Unit unit = Unit.f64582a;
            }
            c25613qMo31819i.m31917Y(false);
            c1852h6 = c1852h2;
            C1521c.m2625e((i12 >> 9) & 14, c1852h6, c25613qMo31819i, true, true);
            m30048c(c23681f, C5550O0.m8150h(aVar2, c23681f.f79195e, 0.0f, 2), c25613qMo31819i, i13 & 14, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1851g(interfaceC4280i, c23681f, c1852h, c1852h6, c1852h3, c1852h5, i10);
        }
    }
}
