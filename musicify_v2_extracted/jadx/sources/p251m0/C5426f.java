package p251m0;

import O1.l;
import U0.c;
import com.apple.android.music.library3.N0;
import p020ai.n;
import p024b0.F0;
import p233l0.l1;
import p233l0.m1;
import p252m1.A;
import p311p0.Y;
import p425ui.j;
import p507z1.C7030s;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: m0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5426f {

    /* JADX INFO: renamed from: m0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64700a;

        static {
            int[] iArr = new int[F0.values().length];
            try {
                iArr[F0.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F0.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[F0.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f64700a = iArr;
        }
    }

    public static final long a(m1 m1Var, q qVar, l1 l1Var, long j10) {
        long j11;
        long jN = qVar.n();
        if ((9223372034707292159L & jN) != 9205357640488583168L && m1Var.d().f61738c.length() != 0) {
            long j12 = m1Var.d().f61739d;
            F0 f0L = qVar.l();
            int i10 = f0L == null ? -1 : a.f64700a[f0L.ordinal()];
            if (i10 != -1) {
                if (i10 == 1 || i10 == 2) {
                    int i11 = W.f86328c;
                    j11 = j12 >> 32;
                } else {
                    if (i10 != 3) {
                        throw new n();
                    }
                    int i12 = W.f86328c;
                    j11 = j12 & 4294967295L;
                }
                int i13 = (int) j11;
                Q qC = l1Var.c();
                if (qC != null) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jN >> 32));
                    C7030s c7030s = qC.f86314b;
                    int iD = c7030s.d(i13);
                    float f10 = qC.f(iD);
                    float fG = qC.g(iD);
                    float fG2 = j.g(fIntBitsToFloat, Math.min(f10, fG), Math.max(f10, fG));
                    if (l.b(j10, 0L) || Math.abs(fIntBitsToFloat - fG2) <= ((int) (j10 >> 32)) / 2) {
                        float f11 = c7030s.f(iD);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((c7030s.b(iD) - f11) / 2) + f11)) & 4294967295L) | (((long) Float.floatToRawIntBits(fG2)) << 32);
                        A aE = l1Var.e();
                        c cVar = null;
                        if (aE != null) {
                            if (!aE.b()) {
                                aE = null;
                            }
                            if (aE != null) {
                                jFloatToRawIntBits = N0.e(jFloatToRawIntBits, Y.b(aE));
                            }
                        }
                        A aE2 = l1Var.e();
                        if (aE2 == null) {
                            return jFloatToRawIntBits;
                        }
                        if (!aE2.b()) {
                            aE2 = null;
                        }
                        if (aE2 == null) {
                            return jFloatToRawIntBits;
                        }
                        A a10 = (A) l1Var.f63319d.getValue();
                        if (a10 != null) {
                            if (!a10.b()) {
                                a10 = null;
                            }
                            if (a10 != null) {
                                cVar = new c(a10.q(aE2, jFloatToRawIntBits));
                            }
                        }
                        return cVar != null ? cVar.f21743a : jFloatToRawIntBits;
                    }
                }
            }
        }
        return 9205357640488583168L;
    }
}
