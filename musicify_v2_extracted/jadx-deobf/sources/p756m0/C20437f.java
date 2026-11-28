package p756m0;

import ai.C8537n;
import com.apple.android.music.library3.C12941N0;
import p295O1.C4298l;
import p419U0.C6543c;
import p558b0.EnumC9597F0;
import p740l0.C20082l1;
import p740l0.C20085m1;
import p757m1.InterfaceC20458A;
import p807p0.C21320Y;
import p902ui.C23539j;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25688s;

/* JADX INFO: renamed from: m0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20437f {

    /* JADX INFO: renamed from: m0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66348a;

        static {
            int[] iArr = new int[EnumC9597F0.values().length];
            try {
                iArr[EnumC9597F0.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9597F0.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9597F0.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f66348a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m26954a(C20085m1 c20085m1, C20448q c20448q, C20082l1 c20082l1, long j10) {
        long j11;
        long jM26972n = c20448q.m26972n();
        if ((9223372034707292159L & jM26972n) != 9205357640488583168L && c20085m1.m26627d().f63340c.length() != 0) {
            long j12 = c20085m1.m26627d().f63341d;
            EnumC9597F0 enumC9597F0M26970l = c20448q.m26970l();
            int i10 = enumC9597F0M26970l == null ? -1 : a.f66348a[enumC9597F0M26970l.ordinal()];
            if (i10 != -1) {
                if (i10 == 1 || i10 == 2) {
                    int i11 = C25664W.f88246c;
                    j11 = j12 >> 32;
                } else {
                    if (i10 != 3) {
                        throw new C8537n();
                    }
                    int i12 = C25664W.f88246c;
                    j11 = j12 & 4294967295L;
                }
                int i13 = (int) j11;
                C25659Q c25659qM26617c = c20082l1.m26617c();
                if (c25659qM26617c != null) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM26972n >> 32));
                    C25688s c25688s = c25659qM26617c.f88232b;
                    int iM32039d = c25688s.m32039d(i13);
                    float fM31975f = c25659qM26617c.m31975f(iM32039d);
                    float fM31976g = c25659qM26617c.m31976g(iM32039d);
                    float fM29859g = C23539j.m29859g(fIntBitsToFloat, Math.min(fM31975f, fM31976g), Math.max(fM31975f, fM31976g));
                    if (C4298l.m6491b(j10, 0L) || Math.abs(fIntBitsToFloat - fM29859g) <= ((int) (j10 >> 32)) / 2) {
                        float fM32041f = c25688s.m32041f(iM32039d);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((c25688s.m32037b(iM32039d) - fM32041f) / 2) + fM32041f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fM29859g)) << 32);
                        InterfaceC20458A interfaceC20458AM26619e = c20082l1.m26619e();
                        C6543c c6543c = null;
                        if (interfaceC20458AM26619e != null) {
                            if (!interfaceC20458AM26619e.mo26998b()) {
                                interfaceC20458AM26619e = null;
                            }
                            if (interfaceC20458AM26619e != null) {
                                jFloatToRawIntBits = C12941N0.m16657e(jFloatToRawIntBits, C21320Y.m28072b(interfaceC20458AM26619e));
                            }
                        }
                        InterfaceC20458A interfaceC20458AM26619e2 = c20082l1.m26619e();
                        if (interfaceC20458AM26619e2 == null) {
                            return jFloatToRawIntBits;
                        }
                        if (!interfaceC20458AM26619e2.mo26998b()) {
                            interfaceC20458AM26619e2 = null;
                        }
                        if (interfaceC20458AM26619e2 == null) {
                            return jFloatToRawIntBits;
                        }
                        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) c20082l1.f64942d.getValue();
                        if (interfaceC20458A != null) {
                            if (!interfaceC20458A.mo26998b()) {
                                interfaceC20458A = null;
                            }
                            if (interfaceC20458A != null) {
                                c6543c = new C6543c(interfaceC20458A.mo27002q(interfaceC20458AM26619e2, jFloatToRawIntBits));
                            }
                        }
                        return c6543c != null ? c6543c.f22019a : jFloatToRawIntBits;
                    }
                }
            }
        }
        return 9205357640488583168L;
    }
}
