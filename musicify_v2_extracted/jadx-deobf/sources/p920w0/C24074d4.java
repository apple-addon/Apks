package p920w0;

import ai.C8537n;
import p368Rb.C5067m;
import p438V0.C6981a0;
import p438V0.InterfaceC6991f0;
import p539a0.AbstractC8358a;
import p539a0.C8360c;
import p539a0.C8365h;
import p963y0.EnumC25231J;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.d4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24074d4 {

    /* JADX INFO: renamed from: a */
    public static final C25519E1 f80856a = new C25519E1(new C5067m(6));

    /* JADX INFO: renamed from: w0.d4$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80857a;

        static {
            int[] iArr = new int[EnumC25231J.values().length];
            try {
                iArr[EnumC25231J.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25231J.CornerExtraLargeIncreased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25231J.CornerExtraExtraLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25231J.CornerExtraLargeTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC25231J.CornerExtraSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC25231J.CornerExtraSmallTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC25231J.CornerFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC25231J.CornerLarge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC25231J.CornerLargeIncreased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC25231J.CornerLargeEnd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC25231J.CornerLargeTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC25231J.CornerMedium.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC25231J.CornerNone.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC25231J.CornerSmall.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC25231J.CornerLargeStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f80857a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6991f0 m30367a(C24066c4 c24066c4, EnumC25231J enumC25231J) {
        switch (a.f80857a[enumC25231J.ordinal()]) {
            case 1:
                return c24066c4.f80815e;
            case 2:
                return c24066c4.f80817g;
            case 3:
                return c24066c4.f80818h;
            case 4:
                return m30369c(c24066c4.f80815e);
            case 5:
                return c24066c4.f80811a;
            case 6:
                return m30369c(c24066c4.f80811a);
            case 7:
                return C8365h.f29043a;
            case 8:
                return c24066c4.f80814d;
            case 9:
                return c24066c4.f80816f;
            case 10:
                AbstractC8358a abstractC8358a = c24066c4.f80814d;
                C8360c c8360c = C24058b4.f80752i;
                return AbstractC8358a.m10880c(abstractC8358a, c8360c, null, null, c8360c, 6);
            case 11:
                return m30369c(c24066c4.f80814d);
            case 12:
                return c24066c4.f80813c;
            case 13:
                return C6981a0.f23513a;
            case 14:
                return c24066c4.f80812b;
            case 15:
                AbstractC8358a abstractC8358a2 = c24066c4.f80814d;
                C8360c c8360c2 = C24058b4.f80752i;
                return AbstractC8358a.m10880c(abstractC8358a2, null, c8360c2, c8360c2, null, 9);
            default:
                throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6991f0 m30368b(EnumC25231J enumC25231J, InterfaceC25604n interfaceC25604n) {
        return m30367a((C24066c4) interfaceC25604n.mo31835y(f80856a), enumC25231J);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC8358a m30369c(AbstractC8358a abstractC8358a) {
        C8360c c8360c = C24058b4.f80752i;
        return AbstractC8358a.m10880c(abstractC8358a, null, null, c8360c, c8360c, 3);
    }
}
