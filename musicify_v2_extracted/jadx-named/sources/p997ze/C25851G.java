package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.library3.librarypin.C13012j;
import com.google.android.gms.internal.measurement.C17167h0;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import ne.C20856m;
import org.json.JSONException;
import org.json.JSONObject;
import p118F9.C1364j;
import p206Je.AbstractC2866A;
import p206Je.C2867B;
import p206Je.C2868C;
import p206Je.C2869D;
import p206Je.C2870E;
import p206Je.C2915z;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25851G extends AbstractC21206a {
    public static final Parcelable.Creator<C25851G> CREATOR = new C25852H();

    /* JADX INFO: renamed from: b */
    public static final byte[] f89399b = "WebAuthn PRF\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: a */
    public final byte[][] f89400a;

    public C25851G(byte[][] bArr) {
        C20856m.m27421b(bArr != null);
        C20856m.m27421b(1 == ((bArr.length & 1) ^ 1));
        int i10 = 0;
        while (i10 < bArr.length) {
            C20856m.m27421b(i10 == 0 || bArr[i10] != null);
            int i11 = i10 + 1;
            C20856m.m27421b(bArr[i11] != null);
            int length = bArr[i11].length;
            C20856m.m27421b(length == 32 || length == 64);
            i10 += 2;
        }
        this.f89400a = bArr;
    }

    /* JADX INFO: renamed from: a0 */
    public static C25851G m32240a0(JSONObject jSONObject, boolean z10) throws JSONException {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject.has("eval")) {
                arrayList.add(null);
                if (z10) {
                    arrayList.add(m32243f0(jSONObject.getJSONObject("eval")));
                } else {
                    arrayList.add(m32244g0(jSONObject.getJSONObject("eval")));
                }
            }
            if (jSONObject.has("evalByCredential")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("evalByCredential");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(C13012j.m16719d(next));
                    if (z10) {
                        arrayList.add(m32243f0(jSONObject2.getJSONObject(next)));
                    } else {
                        arrayList.add(m32244g0(jSONObject2.getJSONObject(next)));
                    }
                }
            }
            return new C25851G((byte[][]) arrayList.toArray(new byte[0][]));
        } catch (IllegalArgumentException unused) {
            throw new JSONException("invalid base64url value");
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static JSONObject m32241b0(byte[] bArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bArr.length == 32) {
            jSONObject.put("first", Base64.encodeToString(bArr, 11));
            return jSONObject;
        }
        jSONObject.put("first", Base64.encodeToString(bArr, 0, 32, 11));
        jSONObject.put("second", Base64.encodeToString(bArr, 32, 32, 11));
        return jSONObject;
    }

    /* JADX INFO: renamed from: d0 */
    public static byte[] m32242d0(byte[] bArr) {
        C2869D c2869d;
        C2915z c2915z;
        int i10 = C2868C.f9436a;
        C2870E c2870e = C2867B.f9435a;
        boolean z10 = c2870e.f9442c;
        int i11 = c2870e.f9441b;
        MessageDigest messageDigest = c2870e.f9440a;
        if (z10) {
            try {
                c2869d = new C2869D((MessageDigest) messageDigest.clone(), i11);
            } catch (CloneNotSupportedException unused) {
                try {
                    c2869d = new C2869D(MessageDigest.getInstance(messageDigest.getAlgorithm()), i11);
                } catch (NoSuchAlgorithmException e10) {
                    throw new AssertionError(e10);
                }
            }
        } else {
            c2869d = new C2869D(MessageDigest.getInstance(messageDigest.getAlgorithm()), i11);
        }
        byte[] bArr2 = f89399b;
        bArr2.getClass();
        int length = bArr2.length;
        if (c2869d.f9439c) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
        MessageDigest messageDigest2 = c2869d.f9437a;
        messageDigest2.update(bArr2, 0, length);
        bArr.getClass();
        int length2 = bArr.length;
        if (c2869d.f9439c) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
        messageDigest2.update(bArr, 0, length2);
        if (c2869d.f9439c) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
        c2869d.f9439c = true;
        int digestLength = messageDigest2.getDigestLength();
        int i12 = c2869d.f9438b;
        if (i12 == digestLength) {
            byte[] bArrDigest = messageDigest2.digest();
            char[] cArr = AbstractC2866A.f9434a;
            c2915z = new C2915z(bArrDigest);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(messageDigest2.digest(), i12);
            char[] cArr2 = AbstractC2866A.f9434a;
            c2915z = new C2915z(bArrCopyOf);
        }
        return (byte[]) c2915z.f9493b.clone();
    }

    /* JADX INFO: renamed from: f0 */
    public static byte[] m32243f0(JSONObject jSONObject) throws JSONException {
        byte[] bArrM16719d = C13012j.m16719d(jSONObject.getString("first"));
        if (bArrM16719d.length != 32) {
            throw new JSONException("hashed PRF value with wrong length");
        }
        if (!jSONObject.has("second")) {
            return bArrM16719d;
        }
        byte[] bArrM16719d2 = C13012j.m16719d(jSONObject.getString("second"));
        if (bArrM16719d2.length == 32) {
            return C12960X0.m16709k(bArrM16719d, bArrM16719d2);
        }
        throw new JSONException("hashed PRF value with wrong length");
    }

    /* JADX INFO: renamed from: g0 */
    public static byte[] m32244g0(JSONObject jSONObject) throws JSONException {
        byte[] bArrM32242d0 = m32242d0(C13012j.m16719d(jSONObject.getString("first")));
        return !jSONObject.has("second") ? bArrM32242d0 : C12960X0.m16709k(bArrM32242d0, m32242d0(C13012j.m16719d(jSONObject.getString("second"))));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25851G) {
            return Arrays.deepEquals(this.f89400a, ((C25851G) obj).f89400a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (byte[] bArr : this.f89400a) {
            if (bArr != null) {
                iHashCode ^= Arrays.hashCode(new Object[]{bArr});
            }
        }
        return iHashCode;
    }

    public final String toString() {
        byte[][] bArr = this.f89400a;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = null;
            for (int i10 = 0; i10 < bArr.length; i10 += 2) {
                if (bArr[i10] == null) {
                    jSONObject.put("eval", m32241b0(bArr[i10 + 1]));
                } else {
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                        jSONObject.put("evalByCredential", jSONObject2);
                    }
                    jSONObject2.put(C13012j.m16720e(bArr[i10]), m32241b0(bArr[i10 + 1]));
                }
            }
            return "PrfExtension{" + jSONObject.toString() + "}";
        } catch (JSONException e10) {
            return C1364j.m2297c("PrfExtension{Exception:", e10.getMessage(), "}");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        byte[][] bArr = this.f89400a;
        if (bArr != null) {
            int iM21496x2 = C17167h0.m21496x(parcel, 1);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            C17167h0.m21497y(parcel, iM21496x2);
        }
        C17167h0.m21497y(parcel, iM21496x);
    }
}
