package p869s7;

import ai.C8537n;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11148b;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11147a;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.C20705x;
import mh.C20707z;
import p151H0.C1853i;
import p212K.C3037p;
import p228Kf.C3300f;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5589f1;
import p389Sb.C6029d1;
import p389Sb.C6036e0;
import p430Ub.C6750u;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: s7.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23113u {

    /* JADX INFO: renamed from: s7.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77170a;

        static {
            int[] iArr = new int[EnumC11147a.values().length];
            try {
                iArr[EnumC11147a.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11147a.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11147a.DOWNLOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11147a.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11147a.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f77170a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m29399a(InterfaceC4280i interfaceC4280i, final InterfaceC4280i interfaceC4280i2, final C20704w c20704w, final C11148b actionButtonState, final C23094b colors, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i3;
        C19981l.m26525g(actionButtonState, "actionButtonState");
        C19981l.m26525g(colors, "colors");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(4694022);
        int i12 = i10 | 6;
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c20704w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(actionButtonState) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(colors) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClick) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i12) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            interfaceC4280i3 = interfaceC4280i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            int i13 = a.f77170a[actionButtonState.f40789a.ordinal()];
            if (i13 == 1) {
                i11 = R.drawable.ic_navbar_platter_add;
            } else if (i13 == 2) {
                i11 = R.drawable.ic_navbar_platter_download;
            } else if (i13 == 3) {
                i11 = R.drawable.ic_navbar_platter_downloaded;
            } else {
                if (i13 != 4 && i13 != 5) {
                    throw new C8537n();
                }
                i11 = R.drawable.ic_actionitem_active_download_progress;
            }
            int i14 = i12;
            c25613q = c25613qMo31819i;
            interfaceC4280i3 = aVar;
            C6036e0.m8393a(m29403e(aVar, colors, c20704w), null, C23114v.f77171a, actionButtonState.f40791c, onClick, colors.f77076a, colors.f77078c, C23094b.f77074g, colors.f77079d, null, C1853i.m3073c(-368278893, true, new C23110r(actionButtonState, interfaceC4280i2, colors, i11), c25613qMo31819i), c25613q, (57344 & (i14 >> 3)) | C13449BR.showDescription, 514);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.p
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20704w c20704w2 = c20704w;
                    C23094b c23094b = colors;
                    InterfaceC21222a interfaceC21222a = onClick;
                    C23113u.m29399a(interfaceC4280i3, interfaceC4280i2, c20704w2, actionButtonState, c23094b, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m29400b(final InterfaceC4280i interfaceC4280i, long j10, C25665X c25665x, float f10, float f11, float f12, final String str, final long j11, final String text, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        long j12;
        float f13;
        float f14;
        int i14;
        float f15;
        C25665X c25665x2;
        C25613q c25613q;
        final float f16;
        final long j13;
        final C25665X c25665x3;
        final float f17;
        final float f18;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1394546956);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i12 | 48;
        if ((i10 & C13449BR.showDescription) == 0) {
            i15 = i12 | C13449BR.hideTitle;
        }
        int i16 = 224256 | i15;
        if ((1572864 & i10) == 0) {
            i16 |= c25613qMo31819i.mo31809O(str) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i16 |= c25613qMo31819i.mo31816f(j11) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i16 |= c25613qMo31819i.mo31815e(R.drawable.button_icon_play_knockout) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i16 |= c25613qMo31819i.mo31809O(text) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c25613qMo31819i.mo31797C(onClick) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((306783379 & i16) == 306783378 && (i13 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            j13 = j10;
            c25665x3 = c25665x;
            f17 = f10;
            f18 = f11;
            f16 = f12;
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                j12 = C7017y.f23605b;
                C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36264r.m24823d(c25613qMo31819i);
                f13 = C23114v.f77173c;
                float f19 = C23114v.f77174d;
                f14 = C23114v.f77172b;
                i14 = i16 & (-897);
                f15 = f19;
                c25665x2 = c25665xM24823d;
            } else {
                c25613qMo31819i.mo31803I();
                j12 = j10;
                c25665x2 = c25665x;
                f13 = f10;
                f14 = f12;
                i14 = i16 & (-897);
                f15 = f11;
            }
            c25613qMo31819i.m31918Z();
            long j14 = j12;
            float f20 = f13;
            float f21 = f15;
            C25665X c25665x4 = c25665x2;
            C6750u.m9057a(interfaceC4280i, j11, C8365h.m10884a(f14), onClick, C1853i.m3073c(1116703385, true, new C23111s(f20, str, j14, f21, text, c25665x2), c25613qMo31819i), c25613qMo31819i, (i14 & 14) | 24576 | ((i14 >> 18) & 112) | ((i13 << 9) & 7168));
            c25613q = c25613qMo31819i;
            f16 = f14;
            j13 = j14;
            c25665x3 = c25665x4;
            f17 = f20;
            f18 = f21;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    String str2 = text;
                    InterfaceC21222a interfaceC21222a = onClick;
                    C23113u.m29400b(interfaceC4280i, j13, c25665x3, f17, f18, f16, str, j11, str2, interfaceC21222a, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m29401c(final int i10, final long j10, final InterfaceC4280i interfaceC4280i, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n) {
        int i11;
        C25613q c25613q;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2032745371);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClick) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            m29400b(C5589f1.m8205p(interfaceC4280i, C23114v.f77175e, C23114v.f77171a), 0L, null, 0.0f, 0.0f, 0.0f, C4303q.m6520s(c25613qMo31819i, R.string.play_button), j10, C4303q.m6520s(c25613qMo31819i, R.string.play_button), onClick, c25613q, ((i11 << 18) & 29360128) | 100663296, (i11 >> 6) & 14);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.o
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j11 = j10;
                    InterfaceC21222a interfaceC21222a = onClick;
                    C23113u.m29401c(iM16738m, j11, interfaceC4280i, interfaceC21222a, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m29402d(InterfaceC4280i interfaceC4280i, C20704w c20704w, C23094b colors, InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613q;
        C19981l.m26525g(colors, "colors");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(124974779);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c20704w) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(colors) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            int i12 = i11;
            c25613q = c25613qMo31819i;
            C6036e0.m8393a(m29403e(interfaceC4280i, colors, c20704w), null, C23114v.f77171a, false, onClick, colors.f77076a, colors.f77078c, C23094b.f77074g, colors.f77079d, null, C1853i.m3073c(192114568, true, new C23112t(colors), c25613qMo31819i), c25613q, ((i12 << 3) & 57344) | C13449BR.showDescription, 522);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6029d1(interfaceC4280i, c20704w, colors, onClick, i10, 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4280i m29403e(InterfaceC4280i interfaceC4280i, C23094b colors, C20704w c20704w) {
        C19981l.m26525g(interfaceC4280i, "<this>");
        C19981l.m26525g(colors, "colors");
        InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280i, C8365h.f29043a);
        long j10 = colors.f77077b;
        C20705x c20705x = new C20705x(j10, new C20707z(j10, colors.f77079d, null), C23094b.f77075h, 0.0f, 16);
        C19981l.m26525g(interfaceC4280iM5179f, "<this>");
        return C20689h.m27239a(interfaceC4280iM5179f, c20704w, c20705x, new C3037p(4));
    }
}
