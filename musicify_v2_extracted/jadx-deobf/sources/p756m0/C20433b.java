package p756m0;

import ai.C8537n;
import ni.InterfaceC20884b;
import p740l0.EnumC20094p1;

/* JADX INFO: renamed from: m0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C20433b {

    /* JADX INFO: renamed from: m0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66326a;

        static {
            int[] iArr = new int[EnumC20094p1.values().length];
            try {
                iArr[EnumC20094p1.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20094p1.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f66326a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC20094p1 m26933a(long j10) {
        int i10 = (int) (j10 & 4294967295L);
        if (i10 < 0) {
            return null;
        }
        return i10 == 0 ? EnumC20094p1.Start : EnumC20094p1.End;
    }

    /* JADX INFO: renamed from: b */
    public static long m26934b(int i10, EnumC20094p1 enumC20094p1) {
        int i11 = -1;
        int i12 = enumC20094p1 == null ? -1 : a.f66326a[enumC20094p1.ordinal()];
        if (i12 != -1) {
            i11 = 1;
            if (i12 == 1) {
                i11 = 0;
            } else if (i12 != 2) {
                throw new C8537n();
            }
        }
        return (((long) i10) << 32) | (((long) i11) & 4294967295L);
    }
}
