package p838qj;

import kotlin.jvm.internal.C19981l;
import p106Ei.AbstractC1160p;
import p106Ei.C1162q;
import p106Ei.InterfaceC1132b;
import p515Yi.EnumC8004i;
import p515Yi.EnumC8018w;

/* JADX INFO: renamed from: qj.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22839J {

    /* JADX INFO: renamed from: qj.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f76119a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f76120b;

        static {
            int[] iArr = new int[EnumC8004i.values().length];
            try {
                iArr[EnumC8004i.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8004i.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8004i.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC8004i.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f76119a = iArr;
            int[] iArr2 = new int[InterfaceC1132b.a.values().length];
            try {
                iArr2[InterfaceC1132b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC1132b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InterfaceC1132b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[InterfaceC1132b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[EnumC8018w.values().length];
            try {
                iArr3[EnumC8018w.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC8018w.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC8018w.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC8018w.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC8018w.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC8018w.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f76120b = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC1160p m29147a(EnumC8018w enumC8018w) {
        switch (enumC8018w == null ? -1 : a.f76120b[enumC8018w.ordinal()]) {
            case 1:
                C1162q.g INTERNAL = C1162q.f3463d;
                C19981l.m26524f(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C1162q.d PRIVATE = C1162q.f3460a;
                C19981l.m26524f(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C1162q.e PRIVATE_TO_THIS = C1162q.f3461b;
                C19981l.m26524f(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C1162q.f PROTECTED = C1162q.f3462c;
                C19981l.m26524f(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C1162q.h PUBLIC = C1162q.f3464e;
                C19981l.m26524f(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C1162q.i LOCAL = C1162q.f3465f;
                C19981l.m26524f(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C1162q.d PRIVATE2 = C1162q.f3460a;
                C19981l.m26524f(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1132b.a m29148b(EnumC8004i enumC8004i) {
        int i10 = enumC8004i == null ? -1 : a.f76119a[enumC8004i.ordinal()];
        if (i10 == 1) {
            return InterfaceC1132b.a.DECLARATION;
        }
        if (i10 == 2) {
            return InterfaceC1132b.a.FAKE_OVERRIDE;
        }
        if (i10 != 3) {
            return i10 != 4 ? InterfaceC1132b.a.DECLARATION : InterfaceC1132b.a.SYNTHESIZED;
        }
        return InterfaceC1132b.a.DELEGATION;
    }
}
