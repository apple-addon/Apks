package p306Oc;

import android.util.Log;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17033O4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17053R4;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p183Ic.C2364i;
import p183Ic.InterfaceC2359d;
import p371Re.InterfaceC5193Q;
import p419U0.C6543c;
import p489Xc.InterfaceC7803j;
import p622ed.C18268a;
import p683i1.C19081x;

/* JADX INFO: renamed from: Oc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4446c implements InterfaceC2359d, InterfaceC5193Q, InterfaceC7803j {

    /* JADX INFO: renamed from: b */
    public static C4446c f15117b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15118a;

    public /* synthetic */ C4446c(int i10) {
        this.f15118a = i10;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6766d(C19081x c19081x) {
        return (c19081x.m25298b() || c19081x.f61100h || !c19081x.f61096d) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m6767e(C19081x c19081x) {
        return !c19081x.f61100h && c19081x.f61096d;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m6768f(C19081x c19081x) {
        return (c19081x.m25298b() || !c19081x.f61100h || c19081x.f61096d) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m6769g(C19081x c19081x) {
        return c19081x.f61100h && !c19081x.f61096d;
    }

    /* JADX INFO: renamed from: h */
    public static final C20306a m6770h() {
        synchronized (C19965G.f64588a.mo26494b(C20306a.class)) {
            try {
                if (C20306a.f65929f == null) {
                    C20306a.f65929f = new C20306a();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C20306a c20306a = C20306a.f65929f;
        if (c20306a != null) {
            return c20306a;
        }
        C19981l.m26531m("sEnvironmentInstance");
        throw null;
    }

    /* JADX INFO: renamed from: i */
    public static int m6771i(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: renamed from: j */
    public static int m6772j(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            return m6771i(b10, bArr[i10]);
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b11 = bArr[i10];
        byte b12 = bArr[i10 + 1];
        if (b10 > -12 || b11 > -65 || b12 > -65) {
            return -1;
        }
        return (b12 << 16) ^ ((b11 << 8) ^ b10);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m6773k(C19081x c19081x, long j10, long j11) {
        int i10 = c19081x.f61101i == 1 ? 1 : 0;
        long j12 = c19081x.f61095c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j12 & 4294967295L));
        float f10 = i10;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32)) * f10;
        float f11 = ((int) (j10 >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * f10;
        return (fIntBitsToFloat > f11) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j10 & 4294967295L)) + fIntBitsToFloat4);
    }

    /* JADX INFO: renamed from: l */
    public static int m6774l(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return 0;
        }
        while (i10 < i11) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                i10 = i12;
            } else if (b10 < -32) {
                if (i12 >= i11) {
                    return b10;
                }
                if (b10 < -62) {
                    return -1;
                }
                i10 += 2;
                if (bArr[i12] > -65) {
                    return -1;
                }
            } else if (b10 < -16) {
                if (i12 >= i11 - 1) {
                    return m6772j(bArr, i12, i11);
                }
                int i13 = i10 + 2;
                byte b11 = bArr[i12];
                if (b11 > -65) {
                    return -1;
                }
                if (b10 == -32 && b11 < -96) {
                    return -1;
                }
                if (b10 == -19 && b11 >= -96) {
                    return -1;
                }
                i10 += 3;
                if (bArr[i13] > -65) {
                    return -1;
                }
            } else {
                if (i12 >= i11 - 2) {
                    return m6772j(bArr, i12, i11);
                }
                int i14 = i10 + 2;
                byte b12 = bArr[i12];
                if (b12 > -65) {
                    return -1;
                }
                if ((((b12 + 112) + (b10 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i15 = i10 + 3;
                if (bArr[i14] > -65) {
                    return -1;
                }
                i10 += 4;
                if (bArr[i15] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public static final long m6775m(C19081x c19081x, boolean z10) {
        long jM8815e = C6543c.m8815e(c19081x.f61095c, c19081x.f61099g);
        if (z10 || !c19081x.m25298b()) {
            return jM8815e;
        }
        return 0L;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f15118a) {
            case 1:
                return Boolean.valueOf(((InterfaceC17053R4) C17033O4.f55019b.get()).mo21251a());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20901O();
        }
    }

    @Override // p183Ic.InterfaceC2359d
    /* JADX INFO: renamed from: c */
    public boolean mo1546c(Object obj, File file, C2364i c2364i) throws Throwable {
        try {
            C18268a.m24281d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
