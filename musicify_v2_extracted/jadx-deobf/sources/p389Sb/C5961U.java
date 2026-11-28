package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.Locale;
import kotlin.Unit;
import p025B3.C0236h;
import p032Ba.C0330p;
import p035Bd.C0354c;
import p089E1.C0953M;
import p151H0.C1853i;
import p212K.C2965M;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p438V0.C6989e0;
import p438V0.C7017y;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9920e;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23962O;
import p920w0.C23996T;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5961U {

    /* JADX INFO: renamed from: Sb.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4280i f20091a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5968V.a f20092b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f20093c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6989e0 f20094d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20095e;

        public a(InterfaceC4280i interfaceC4280i, C5968V.a aVar, String str, C6989e0 c6989e0, String str2) {
            this.f20091a = interfaceC4280i;
            this.f20092b = aVar;
            this.f20093c = str;
            this.f20094d = c6989e0;
            this.f20095e = str2;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5968V.a aVar = this.f20092b;
                float f10 = aVar.f20118a;
                InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C5589f1.m8190a(this.f20091a, f10, f10), null, 3);
                C8364g c8364gM10884a = C8365h.m10884a(aVar.f20121d);
                float fM1665f = C0953M.m1665f(interfaceC25604n2, R.dimen.calendar_badge_stroke_width);
                C25519E1 c25519e1 = C5068n.f17225d;
                C2965M c2965mM558b = C0354c.m558b(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36190b0, fM1665f);
                C23996T.m30327a(interfaceC4280iM8212w, c8364gM10884a, C23962O.m30311a(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36207q, 0L, interfaceC25604n2, 0, 14), null, c2965mM558b, C1853i.m3073c(450121130, true, new C5954T(aVar, this.f20093c, this.f20094d, this.f20095e), interfaceC25604n2), interfaceC25604n2, 196608, 8);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8366a(InterfaceC4280i interfaceC4280i, final LocalDateTime localDateTime, final C5968V.a aVar, boolean z10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        LocalDateTime localDateTime2;
        boolean zM492m;
        InterfaceC4280i interfaceC4280i3;
        final InterfaceC4280i interfaceC4280i4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1547786314);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            localDateTime2 = localDateTime;
            i12 |= c25613qMo31819i.mo31797C(localDateTime2) ? 32 : 16;
        } else {
            localDateTime2 = localDateTime;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                zM492m = z10;
                int i14 = c25613qMo31819i.mo31813c(zM492m) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i14;
            } else {
                zM492m = z10;
            }
            i12 |= i14;
        } else {
            zM492m = z10;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i4 = interfaceC4280i2;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                InterfaceC4280i interfaceC4280i5 = i13 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i2;
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    interfaceC4280i3 = interfaceC4280i5;
                    zM492m = C0236h.m492m(c25613qMo31819i);
                } else {
                    interfaceC4280i3 = interfaceC4280i5;
                }
            } else {
                c25613qMo31819i.mo31803I();
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25613qMo31819i.m31918Z();
            zM492m = zM492m;
            C9920e.m14195b(zM492m, C1853i.m3073c(-1864433956, true, new a(interfaceC4280i3, aVar, localDateTime2.getMonth().getDisplayName(TextStyle.SHORT_STANDALONE, Locale.getDefault()), new C6989e0(C7017y.m9469b(C7017y.f23605b, 0.1f), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L), 4.0f), NumberFormat.getInstance(Locale.getDefault()).format(Integer.valueOf(localDateTime2.getDayOfMonth()))), c25613qMo31819i), c25613qMo31819i, ((i12 >> 9) & 14) | 48, 0);
            interfaceC4280i4 = interfaceC4280i3;
        }
        final boolean z11 = zM492m;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.S
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    LocalDateTime localDateTime3 = localDateTime;
                    boolean z12 = z11;
                    C5961U.m8366a(interfaceC4280i4, localDateTime3, aVar, z12, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8367b(InterfaceC4280i interfaceC4280i, C5968V.a aVar, LocalDateTime localDateTime, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(661966532);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31797C(aVar) ? 32 : 16) | (c25613qMo31819i.mo31797C(localDateTime) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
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
            m8366a(C5620q.f19077a.mo8226a(InterfaceC4280i.a.f14547a, c4276e), localDateTime, aVar, false, c25613qMo31819i, ((i11 >> 3) & 112) | ((i11 << 3) & 896), 8);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C0330p(interfaceC4280i, aVar, localDateTime, i10, 1);
        }
    }
}
