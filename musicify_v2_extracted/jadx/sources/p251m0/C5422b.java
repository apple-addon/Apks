package p251m0;

import p020ai.n;
import p233l0.p1;
import p287ni.b;

/* JADX INFO: renamed from: m0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class C5422b {

    /* JADX INFO: renamed from: m0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64678a;

        static {
            int[] iArr = new int[p1.values().length];
            try {
                iArr[p1.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p1.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f64678a = iArr;
        }
    }

    public static final p1 a(long j10) {
        int i10 = (int) (j10 & 4294967295L);
        if (i10 < 0) {
            return null;
        }
        return i10 == 0 ? p1.Start : p1.End;
    }

    public static long b(int i10, p1 p1Var) {
        int i11 = -1;
        int i12 = p1Var == null ? -1 : a.f64678a[p1Var.ordinal()];
        if (i12 != -1) {
            i11 = 1;
            if (i12 == 1) {
                i11 = 0;
            } else if (i12 != 2) {
                throw new n();
            }
        }
        return (((long) i10) << 32) | (((long) i11) & 4294967295L);
    }
}
