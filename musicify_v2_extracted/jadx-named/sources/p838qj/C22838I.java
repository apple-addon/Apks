package p838qj;

import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p515Yi.C7997b;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p515Yi.EnumC8005j;
import p515Yi.EnumC8018w;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: qj.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22838I {

    /* JADX INFO: renamed from: qj.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f76115a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f76116b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f76117c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f76118d;

        static {
            int[] iArr = new int[EnumC8005j.values().length];
            try {
                iArr[EnumC8005j.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8005j.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8005j.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC8005j.SEALED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f76115a = iArr;
            int[] iArr2 = new int[EnumC1106B.values().length];
            try {
                iArr2[EnumC1106B.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC1106B.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC1106B.ABSTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC1106B.SEALED.ordinal()] = 4;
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
            int[] iArr4 = new int[C7997b.c.values().length];
            try {
                iArr4[C7997b.c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[C7997b.c.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[C7997b.c.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[C7997b.c.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[C7997b.c.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[C7997b.c.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[C7997b.c.COMPANION_OBJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused21) {
            }
            f76116b = iArr4;
            int[] iArr5 = new int[EnumC1140f.values().length];
            try {
                iArr5[EnumC1140f.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr5[EnumC1140f.INTERFACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr5[EnumC1140f.ENUM_CLASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr5[EnumC1140f.ENUM_ENTRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[EnumC1140f.ANNOTATION_CLASS.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[EnumC1140f.OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr6 = new int[C8013r.c.values().length];
            try {
                iArr6[C8013r.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr6[C8013r.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr6[C8013r.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            f76117c = iArr6;
            int[] iArr7 = new int[C8011p.b.c.values().length];
            try {
                iArr7[C8011p.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr7[C8011p.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr7[C8011p.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr7[C8011p.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            f76118d = iArr7;
            int[] iArr8 = new int[EnumC23596p0.values().length];
            try {
                iArr8[EnumC23596p0.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr8[EnumC23596p0.OUT_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr8[EnumC23596p0.INVARIANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1106B m29146a(EnumC8005j enumC8005j) {
        int i10 = enumC8005j == null ? -1 : a.f76115a[enumC8005j.ordinal()];
        if (i10 == 1) {
            return EnumC1106B.FINAL;
        }
        if (i10 == 2) {
            return EnumC1106B.OPEN;
        }
        if (i10 != 3) {
            return i10 != 4 ? EnumC1106B.FINAL : EnumC1106B.SEALED;
        }
        return EnumC1106B.ABSTRACT;
    }
}
