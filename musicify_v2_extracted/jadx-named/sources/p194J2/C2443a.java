package p194J2;

import android.content.Context;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p371Re.InterfaceC5193Q;
import p477X.AbstractC7532U;
import p837qi.C22829a;

/* JADX INFO: renamed from: J2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2443a implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static final long m3839b(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    /* JADX INFO: renamed from: c */
    public static final long m3840c(AbstractC7532U abstractC7532U) {
        return C22829a.m29135c(abstractC7532U.m9984m() * abstractC7532U.m9988q()) + (((long) abstractC7532U.m9983l()) * ((long) abstractC7532U.m9988q()));
    }

    /* JADX INFO: renamed from: d */
    public static final File m3841d(Context context, String fileName) {
        C19981l.m26525g(context, "<this>");
        C19981l.m26525g(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(fileName));
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m3842e(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int iDigit = Character.digit(str.charAt(i11), 16);
            int iDigit2 = Character.digit(str.charAt(i11 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i10] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public static String m3843f(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            int i10 = b10 & 255;
            sb2.append("0123456789abcdef".charAt(i10 / 16));
            sb2.append("0123456789abcdef".charAt(i10 % 16));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static final long m3844g(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20909W());
    }
}
