package Oc;

import Re.Q;
import android.util.Log;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.O4;
import com.google.android.gms.internal.measurement.R4;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Ic.d, Q, Xc.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f14928b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14929a;

    public /* synthetic */ c(int i10) {
        this.f14929a = i10;
    }

    public static final boolean d(p173i1.x xVar) {
        return (xVar.b() || xVar.f59538h || !xVar.f59534d) ? false : true;
    }

    public static final boolean e(p173i1.x xVar) {
        return !xVar.f59538h && xVar.f59534d;
    }

    public static final boolean f(p173i1.x xVar) {
        return (xVar.b() || !xVar.f59538h || xVar.f59534d) ? false : true;
    }

    public static final boolean g(p173i1.x xVar) {
        return xVar.f59538h && !xVar.f59534d;
    }

    public static final p243lb.a h() {
        synchronized (G.f62970a.b(p243lb.a.class)) {
            try {
                if (p243lb.a.f64288f == null) {
                    p243lb.a.f64288f = new p243lb.a();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p243lb.a aVar = p243lb.a.f64288f;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.l.m("sEnvironmentInstance");
        throw null;
    }

    public static int i(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    public static int j(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            return i(b10, bArr[i10]);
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

    public static final boolean k(p173i1.x xVar, long j10, long j11) {
        int i10 = xVar.f59539i == 1 ? 1 : 0;
        long j12 = xVar.f59533c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j12 & 4294967295L));
        float f10 = i10;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32)) * f10;
        float f11 = ((int) (j10 >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * f10;
        return (fIntBitsToFloat > f11) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j10 & 4294967295L)) + fIntBitsToFloat4);
    }

    public static int l(byte[] bArr, int i10, int i11) {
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
                    return j(bArr, i12, i11);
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
                    return j(bArr, i12, i11);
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

    public static final long m(p173i1.x xVar, boolean z10) {
        long jE = U0.c.e(xVar.f59533c, xVar.f59537g);
        if (z10 || !xVar.b()) {
            return jE;
        }
        return 0L;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f14929a) {
            case 1:
                return Boolean.valueOf(((R4) O4.f53576b.get()).a());
            default:
                return ((L4) I4.f53457b.get()).O();
        }
    }

    @Override // Ic.d
    public boolean c(Object obj, File file, Ic.i iVar) throws Throwable {
        try {
            p103ed.a.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
