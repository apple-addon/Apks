package p348qj;

import Ei.AbstractC1083p;
import Ei.C1084q;
import Ei.InterfaceC1069b;
import Yi.i;
import Yi.w;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f74406b;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f74405a = iArr;
            int[] iArr2 = new int[InterfaceC1069b.a.values().length];
            try {
                iArr2[InterfaceC1069b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC1069b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InterfaceC1069b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InterfaceC1069b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[w.values().length];
            try {
                iArr3[w.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[w.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[w.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[w.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[w.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[w.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f74406b = iArr3;
        }
    }

    public static final AbstractC1083p a(w wVar) {
        switch (wVar == null ? -1 : a.f74406b[wVar.ordinal()]) {
            case 1:
                C1084q.g INTERNAL = C1084q.f3455d;
                l.f(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C1084q.d PRIVATE = C1084q.f3452a;
                l.f(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C1084q.e PRIVATE_TO_THIS = C1084q.f3453b;
                l.f(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C1084q.f PROTECTED = C1084q.f3454c;
                l.f(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C1084q.h PUBLIC = C1084q.f3456e;
                l.f(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C1084q.i LOCAL = C1084q.f3457f;
                l.f(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C1084q.d PRIVATE2 = C1084q.f3452a;
                l.f(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final InterfaceC1069b.a b(i iVar) {
        int i10 = iVar == null ? -1 : a.f74405a[iVar.ordinal()];
        if (i10 == 1) {
            return InterfaceC1069b.a.DECLARATION;
        }
        if (i10 == 2) {
            return InterfaceC1069b.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? InterfaceC1069b.a.DECLARATION : InterfaceC1069b.a.SYNTHESIZED;
        }
        return InterfaceC1069b.a.DELEGATION;
    }
}
