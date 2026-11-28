package p446w0;

import Rb.m;
import V0.a0;
import V0.f0;
import p003a0.c;
import p003a0.h;
import p020ai.n;
import p486y0.J;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6391d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f79061a = new E1(new m(6));

    /* JADX INFO: renamed from: w0.d4$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79062a;

        static {
            int[] iArr = new int[J.values().length];
            try {
                iArr[J.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[J.CornerExtraLargeIncreased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[J.CornerExtraExtraLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[J.CornerExtraLargeTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[J.CornerExtraSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[J.CornerExtraSmallTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[J.CornerFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[J.CornerLarge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[J.CornerLargeIncreased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[J.CornerLargeEnd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[J.CornerLargeTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[J.CornerMedium.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[J.CornerNone.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[J.CornerSmall.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[J.CornerLargeStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f79062a = iArr;
        }
    }

    public static final f0 a(C6384c4 c6384c4, J j10) {
        switch (a.f79062a[j10.ordinal()]) {
            case 1:
                return c6384c4.f79022e;
            case 2:
                return c6384c4.f79024g;
            case 3:
                return c6384c4.f79025h;
            case 4:
                return c(c6384c4.f79022e);
            case 5:
                return c6384c4.f79018a;
            case 6:
                return c(c6384c4.f79018a);
            case 7:
                return h.f28635a;
            case 8:
                return c6384c4.f79021d;
            case 9:
                return c6384c4.f79023f;
            case 10:
                p003a0.a aVar = c6384c4.f79021d;
                c cVar = C6377b4.f78961i;
                return p003a0.a.c(aVar, cVar, null, null, cVar, 6);
            case 11:
                return c(c6384c4.f79021d);
            case 12:
                return c6384c4.f79020c;
            case 13:
                return a0.f23213a;
            case 14:
                return c6384c4.f79019b;
            case 15:
                p003a0.a aVar2 = c6384c4.f79021d;
                c cVar2 = C6377b4.f78961i;
                return p003a0.a.c(aVar2, null, cVar2, cVar2, null, 9);
            default:
                throw new n();
        }
    }

    public static final f0 b(J j10, InterfaceC6988n interfaceC6988n) {
        return a((C6384c4) interfaceC6988n.y(f79061a), j10);
    }

    public static p003a0.a c(p003a0.a aVar) {
        c cVar = C6377b4.f78961i;
        return p003a0.a.c(aVar, null, null, cVar, cVar, 3);
    }
}
