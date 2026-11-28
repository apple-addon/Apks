package p389Sb;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15564i;
import java.time.LocalDate;
import kotlin.Unit;
import p032Ba.C0291N;
import p048C4.C0558f;
import p064Ck.C0722w;
import p067D1.C0767v;
import p089E1.C0953M;
import p135G5.C1555k;
import p195J3.C2444A;
import p195J3.C2448C;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p377S.C5550O0;
import p388Sa.C5805j;
import p712ja.C19374E0;
import p712ja.C19422c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.t2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6146t2 {

    /* JADX INFO: renamed from: Sb.t2$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20739a;

        static {
            int[] iArr = new int[EnumC5959T4.values().length];
            try {
                iArr[EnumC5959T4.RED_CARPET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5959T4.PLAYLIST_PLAYGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5959T4.PINS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5959T4.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20739a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x0238  */
    /* JADX WARN: Code duplicated, block: B:95:0x025d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8440a(final LibraryState libraryState, final boolean z10, final InterfaceC3945q interfaceC3945q, InterfaceC25604n interfaceC25604n, final int i10) {
        String strM6520s;
        String strM6520s2;
        Integer numValueOf;
        String str;
        Integer num;
        String str2;
        C25613q c25613q;
        EnumC5959T4 enumC5959T4;
        boolean z11;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(701845641);
        if ((((c25613qMo31819i.mo31809O(libraryState) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC3945q) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) != 146 || !c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31810P(-1423047902);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5805j(2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            Object objM3855d = C2448C.m3855d(-1423043229, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                if (libraryState == LibraryState.NORMAL) {
                    C19422c c19422c = C19422c.f62311a;
                    c19422c.getClass();
                    boolean zBooleanValue = ((Boolean) C19422c.m25780f().m25679d(C19422c.f62287C, Boolean.FALSE)).booleanValue();
                    c19422c.getClass();
                    CharSequence charSequence = (CharSequence) C19422c.m25780f().m25679d(C19422c.f62288D, "");
                    if (charSequence.length() == 0) {
                        charSequence = null;
                    }
                    String str3 = (String) charSequence;
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (str3.length() > 0) {
                        try {
                            z11 = !LocalDate.parse(str3).isAfter(LocalDate.now());
                        } catch (Exception unused) {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    C15564i.f52666a.getClass();
                    BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
                    if (bagConfigLastBagConfig != null && bagConfigLastBagConfig.getIsAnthemEnabled()) {
                        C4777a.f15977a.getClass();
                        if (C4777a.m7054h()) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                            if (!C15564i.m19442y(AppleMusicApplication.C10541a.m15193a()) && !zBooleanValue && !z11) {
                                enumC5959T4 = EnumC5959T4.PLAYLIST_PLAYGROUND;
                            } else if (z10) {
                                enumC5959T4 = EnumC5959T4.PINS;
                            } else {
                                enumC5959T4 = EnumC5959T4.NONE;
                            }
                        } else if (z10) {
                            enumC5959T4 = EnumC5959T4.PINS;
                        } else {
                            enumC5959T4 = EnumC5959T4.NONE;
                        }
                    } else if (z10) {
                        enumC5959T4 = EnumC5959T4.PINS;
                    } else {
                        enumC5959T4 = EnumC5959T4.NONE;
                    }
                } else if (z10) {
                    enumC5959T4 = EnumC5959T4.PINS;
                } else {
                    enumC5959T4 = EnumC5959T4.NONE;
                }
                objM3855d = C0558f.m1093h(enumC5959T4);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objM3855d;
            c25613qMo31819i.m31917Y(false);
            int i11 = a.f20739a[((EnumC5959T4) interfaceC25623t0.getValue()).ordinal()];
            if (i11 == 1) {
                c25613qMo31819i.mo31810P(-1164065396);
                c25613qMo31819i.mo31810P(-1423023068);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0722w(interfaceC25623t0, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.library_pin_tooltip_title);
                strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.library_pin_tooltip_message);
                numValueOf = Integer.valueOf(R.drawable.bubbletip_pin);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (i11 != 2) {
                    if (i11 == 3) {
                        c25613qMo31819i.mo31810P(-1162764915);
                        c25613qMo31819i.mo31810P(-1422981117);
                        boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC3945q);
                        Object objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31797C || objMo31795A3 == c26305a) {
                            objMo31795A3 = new C1555k(interfaceC3945q, 1, interfaceC25623t0);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        interfaceC21222a = (InterfaceC21222a) objMo31795A3;
                        c25613qMo31819i.m31917Y(false);
                        strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.library_pin_tooltip_title);
                        strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.library_pin_tooltip_message);
                        numValueOf = Integer.valueOf(R.drawable.bubbletip_pin);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        if (i11 != 4) {
                            throw C2444A.m3845a(-1423023915, c25613qMo31819i, false);
                        }
                        c25613qMo31819i.mo31810P(-1162004361);
                        c25613qMo31819i.m31917Y(false);
                        str2 = null;
                        str = null;
                        num = null;
                    }
                    if (((EnumC5959T4) interfaceC25623t0.getValue()) != EnumC5959T4.NONE) {
                        c25613q = c25613qMo31819i;
                        C5844D0.m8321a(interfaceC21222a, str2, str, num, C5550O0.m8150h(InterfaceC4280i.a.f14547a, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin), 1), null, null, null, null, null, null, c25613q, 0, 2016);
                    }
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC3945q, i10) { // from class: Sb.s2

                            /* JADX INFO: renamed from: b */
                            public final /* synthetic */ boolean f20715b;

                            /* JADX INFO: renamed from: c */
                            public final /* synthetic */ InterfaceC3945q f20716c;

                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(1);
                                boolean z12 = this.f20715b;
                                InterfaceC3945q interfaceC3945q2 = this.f20716c;
                                C6146t2.m8440a(this.f20714a, z12, interfaceC3945q2, (InterfaceC25604n) obj, iM16738m);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                c25613qMo31819i.mo31810P(-1163691784);
                c25613qMo31819i.mo31810P(-1423007340);
                if (c25613qMo31819i.mo31795A() == c26305a) {
                    C19422c c19422c2 = C19422c.f62311a;
                    c19422c2.getClass();
                    C19374E0 c19374e0M25780f = C19422c.m25780f();
                    AbstractC4310e.a<String> aVar = C19422c.f62288D;
                    CharSequence charSequence2 = (CharSequence) c19374e0M25780f.m25679d(aVar, "");
                    if (charSequence2.length() == 0) {
                        charSequence2 = null;
                    }
                    String str4 = (String) charSequence2;
                    if ((str4 != null ? str4 : "").length() == 0) {
                        String string = LocalDate.now().plusDays(((EnumC5959T4) interfaceC25623t0.getValue()).m8365a()).toString();
                        c19422c2.getClass();
                        C19422c.m25780f().m25683h(aVar, string);
                    }
                    c25613qMo31819i.mo31830t(Unit.f64582a);
                }
                Object objM3855d2 = C2448C.m3855d(-1422995692, c25613qMo31819i, false);
                if (objM3855d2 == c26305a) {
                    objM3855d2 = new C0291N(interfaceC25623t0, 2);
                    c25613qMo31819i.mo31830t(objM3855d2);
                }
                interfaceC21222a = (InterfaceC21222a) objM3855d2;
                c25613qMo31819i.m31917Y(false);
                strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.playlist_create_bubbletip_title);
                strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.playlist_create_bubbletip_message);
                numValueOf = Integer.valueOf(R.drawable.bubbletip_new_playlist);
                c25613qMo31819i.m31917Y(false);
            }
            str = strM6520s2;
            num = numValueOf;
            str2 = strM6520s;
            if (((EnumC5959T4) interfaceC25623t0.getValue()) != EnumC5959T4.NONE) {
                c25613q = c25613qMo31819i;
                C5844D0.m8321a(interfaceC21222a, str2, str, num, C5550O0.m8150h(InterfaceC4280i.a.f14547a, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin), 1), null, null, null, null, null, null, c25613q, 0, 2016);
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC3945q, i10) { // from class: Sb.s2

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ boolean f20715b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ InterfaceC3945q f20716c;

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        boolean z12 = this.f20715b;
                        InterfaceC3945q interfaceC3945q2 = this.f20716c;
                        C6146t2.m8440a(this.f20714a, z12, interfaceC3945q2, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC3945q, i10) { // from class: Sb.s2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f20715b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC3945q f20716c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z12 = this.f20715b;
                    InterfaceC3945q interfaceC3945q2 = this.f20716c;
                    C6146t2.m8440a(this.f20714a, z12, interfaceC3945q2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
