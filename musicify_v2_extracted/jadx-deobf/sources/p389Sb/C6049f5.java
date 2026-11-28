package p389Sb;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0699k0;
import p064Ck.C0721v0;
import p170I.C2084W;
import p195J3.C2444A;
import p195J3.C2505j;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5578c;
import p377S.C5589f1;
import p377S.C5605l;
import p409Tb.C6439c;
import p478X0.C7573j;
import p568bc.C9916a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p888u1.C23401f;
import p902ui.C23539j;
import p920w0.C23984R1;
import p920w0.C24218w3;
import p921w1.C24271l;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.f5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6049f5 {
    /* JADX INFO: renamed from: a */
    public static final void m8401a(final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        long j10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1860451494);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31813c(false) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(null) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (z10) {
                c25613qMo31819i.mo31810P(-1835940555);
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1835998246);
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                c25613qMo31819i.m31917Y(false);
            }
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C6149t5.f20750d);
            boolean z11 = !z10;
            c25613qMo31819i.mo31810P(2018995579);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C24271l c24271l = new C24271l(1);
            c25613qMo31819i.mo31810P(2018998850);
            boolean z12 = ((i11 & 14) == 4) | ((i11 & 896) == 256);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0721v0(4);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(interfaceC4280iM8203n, interfaceC4709k, null, z11, c24271l, (InterfaceC21222a) objMo31795A2, 8);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4800b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.playlist_suggestedsong_add, c25613qMo31819i, 6), C2084W.m3471c(c25613qMo31819i, -1404513452, R.string.unselected, c25613qMo31819i, false), C5589f1.m8203n(aVar, C6149t5.f20749c), j10, c25613qMo31819i, C13449BR.showDescription, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.d5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6049f5.m8401a(z10, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8402b(final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        String string;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1455089063);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            long jM7355f = C5055a.m7355f(c25613qMo31819i);
            long jM7357h = C5055a.m7357h(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36164D, c25613qMo31819i, 0);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            if (f10 <= 0.0f) {
                string = context.getString(R.string.starting_download);
                C19981l.m26522d(string);
            } else {
                string = context.getString(R.string.percentage_downloaded, Integer.valueOf((int) (100 * f10)));
                C19981l.m26522d(string);
            }
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(InterfaceC4280i.a.f14547a, C6149t5.f20747a);
            c25613qMo31819i.mo31810P(-1950968850);
            boolean zMo31809O = c25613qMo31819i.mo31809O(string);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C0699k0(string, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8203n, false, (InterfaceC21233l) objMo31795A);
            if (f10 >= 0.0f) {
                c25613qMo31819i.mo31810P(-350420966);
                float f11 = C6149t5.f20751e;
                float f12 = 0;
                c25613qMo31819i.mo31810P(-1950964953);
                boolean z10 = (i11 & 14) == 4;
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z10 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Sb.a5
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return Float.valueOf(C23539j.m29859g(f10, 0.0f, 1.0f));
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                c25613q = c25613qMo31819i;
                C24218w3.m30443b((InterfaceC21222a) objMo31795A2, interfaceC4280iM30493b, jM7355f, f11, jM7357h, 1, f12, c25613q, 1575936, 0);
                c25613q.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-350069488);
                C24218w3.m30442a(interfaceC4280iM30493b, jM7355f, C6149t5.f20751e, jM7357h, 1, 0, c25613qMo31819i, 196992, 0);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.b5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C6049f5.m8402b(f10, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8403c(final int i10, final int i11, final boolean z10, InterfaceC25604n interfaceC25604n, final int i12) {
        long jM7356g;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1701805128);
        int i13 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i12 | (c25613qMo31819i.mo31815e(i11) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128);
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (z10) {
                c25613qMo31819i.mo31810P(1357481010);
                jM7356g = C5055a.m7357h(0L, c25613qMo31819i, 1);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1357517900);
                jM7356g = C5055a.m7356g(0L, c25613qMo31819i, 1);
                c25613qMo31819i.m31917Y(false);
            }
            C23984R1.m30322c(C23401f.m29694b(i10, c25613qMo31819i, ((i13 << 3) & 112) | 6), C4303q.m6520s(c25613qMo31819i, i11), C5589f1.m8203n(InterfaceC4280i.a.f14547a, C6149t5.f20748b), jM7356g, c25613qMo31819i, C13449BR.showDescription, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, i12, z10) { // from class: Sb.c5

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f20344a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f20345b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f20346c;

                {
                    this.f20346c = z10;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i14 = this.f20345b;
                    boolean z11 = this.f20346c;
                    C6049f5.m8403c(this.f20344a, i14, z11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8404d(InterfaceC4280i interfaceC4280i, final int i10, final float f10, final int i11, final C6057g5 c6057g5, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        int i14;
        int i15;
        final InterfaceC4280i interfaceC4280i2;
        Object c6177x5;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(208114876);
        int i16 = i13 & 1;
        if (i16 != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i15 = i11;
            i14 |= c25613qMo31819i.mo31815e(i15) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            i15 = i11;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c25613qMo31819i.mo31809O(c6057g5) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i13 & 32) != 0) {
            i14 |= 196608;
        } else if ((i12 & 196608) == 0) {
            i14 |= c25613qMo31819i.mo31797C(null) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i14) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i12 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            } else if (i16 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            interfaceC4280i2 = interfaceC4280i;
            c25613qMo31819i.m31918Z();
            if (i10 == 100 || i10 == 0) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.X4
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i12 | 1);
                            C6057g5 c6057g6 = c6057g5;
                            C6049f5.m8404d(interfaceC4280i2, i10, f10, i11, c6057g6, (InterfaceC25604n) obj, iM16738m, i13);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    c6177x5 = new C6177x5(R.drawable.ic_actionitem_downloaded, R.string.downloaded_music);
                } else if (i10 == 4) {
                    c6177x5 = C6170w5.f20803a;
                } else if (i10 != 8) {
                    c6177x5 = i10 != 9 ? C6163v5.f20779a : new C6177x5(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused);
                } else {
                    c6177x5 = new C6177x5(R.drawable.ic_actionitem_queued_download, R.string.starting_download);
                }
            } else if (f10 > 0.0f) {
                c6177x5 = C6170w5.f20803a;
            } else {
                c6177x5 = !c6057g5.f20439b ? C6184y5.f20852a : new C6177x5(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused);
            }
            C6163v5 c6163v5 = C6163v5.f20779a;
            if (C19981l.m26521c(c6177x5, c6163v5)) {
                C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    final int i17 = i15;
                    c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.Y4
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i12 | 1);
                            C6057g5 c6057g6 = c6057g5;
                            C6049f5.m8404d(interfaceC4280i2, i10, f10, i17, c6057g6, (InterfaceC25604n) obj, iM16738m, i13);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            InterfaceC4280i interfaceC4280iM8209t = C5589f1.m8209t(interfaceC4280i2, C6149t5.f20748b, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8209t, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            boolean z10 = c6177x5 instanceof C6156u5;
            boolean z11 = c6057g5.f20438a;
            if (z10) {
                c25613qMo31819i.mo31810P(-335939307);
                m8401a(z11, c25613qMo31819i, (i14 >> 9) & 896);
                c25613qMo31819i.m31917Y(false);
            } else if (c6177x5 instanceof C6170w5) {
                c25613qMo31819i.mo31810P(-335931692);
                m8402b(f10, c25613qMo31819i, (i14 >> 6) & 14);
                c25613qMo31819i.m31917Y(false);
            } else if (c6177x5 instanceof C6184y5) {
                c25613qMo31819i.mo31810P(-335928988);
                m8405e(c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
            } else if (c6177x5 instanceof C6177x5) {
                c25613qMo31819i.mo31810P(-335926665);
                C6177x5 c6177x6 = (C6177x5) c6177x5;
                m8403c(c6177x6.f20823a, c6177x6.f20824b, z11, c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!C19981l.m26521c(c6177x5, c6163v5)) {
                    throw C2444A.m3845a(-335940903, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-1823560048);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            c25550s0M31919a2.f87827d = new InterfaceC21237p() { // from class: Sb.Z4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    C6057g5 c6057g6 = c6057g5;
                    C6049f5.m8404d(interfaceC4280i2, i10, f10, i11, c6057g6, (InterfaceC25604n) obj, iM16738m, i13);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m8405e(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1896042861);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            long jM7357h = C5055a.m7357h(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36164D, c25613qMo31819i, 0);
            long jM7355f = C5055a.m7355f(c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.starting_download);
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(InterfaceC4280i.a.f14547a, C6149t5.f20747a);
            c25613qMo31819i.mo31810P(1879088898);
            boolean zMo31809O = c25613qMo31819i.mo31809O(strM6520s);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6041e5(strM6520s, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C6439c.m8684a(C24281v.m30493b(interfaceC4280iM8203n, false, (InterfaceC21233l) objMo31795A), jM7357h, jM7355f, new C7573j(0, 0, ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6312A1(C6149t5.f20751e), 0.0f, 30), 0.0f, 0, c25613qMo31819i, 4096);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5578c(i10, 1);
        }
    }
}
