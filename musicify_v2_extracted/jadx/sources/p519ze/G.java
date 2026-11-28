package p519ze;

import Je.A;
import Je.B;
import Je.C;
import Je.D;
import Je.E;
import Je.z;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.apple.android.music.library3.X0;
import com.apple.android.music.library3.librarypin.j;
import com.google.android.gms.internal.measurement.C4609h0;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f87450b = "WebAuthn PRF\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f87451a;

    public G(byte[][] bArr) {
        C5538m.b(bArr != null);
        C5538m.b(1 == ((bArr.length & 1) ^ 1));
        int i10 = 0;
        while (i10 < bArr.length) {
            C5538m.b(i10 == 0 || bArr[i10] != null);
            int i11 = i10 + 1;
            C5538m.b(bArr[i11] != null);
            int length = bArr[i11].length;
            C5538m.b(length == 32 || length == 64);
            i10 += 2;
        }
        this.f87451a = bArr;
    }

    public static G a0(JSONObject jSONObject, boolean z10) throws JSONException {
        ArrayList arrayList = new ArrayList();
        try {
            if (jSONObject.has("eval")) {
                arrayList.add(null);
                if (z10) {
                    arrayList.add(f0(jSONObject.getJSONObject("eval")));
                } else {
                    arrayList.add(g0(jSONObject.getJSONObject("eval")));
                }
            }
            if (jSONObject.has("evalByCredential")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("evalByCredential");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(j.d(next));
                    if (z10) {
                        arrayList.add(f0(jSONObject2.getJSONObject(next)));
                    } else {
                        arrayList.add(g0(jSONObject2.getJSONObject(next)));
                    }
                }
            }
            return new G((byte[][]) arrayList.toArray(new byte[0][]));
        } catch (IllegalArgumentException unused) {
            throw new JSONException("invalid base64url value");
        }
    }

    public static JSONObject b0(byte[] bArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bArr.length == 32) {
            jSONObject.put("first", Base64.encodeToString(bArr, 11));
            return jSONObject;
        }
        jSONObject.put("first", Base64.encodeToString(bArr, 0, 32, 11));
        jSONObject.put("second", Base64.encodeToString(bArr, 32, 32, 11));
        return jSONObject;
    }

    public static byte[] d0(byte[] bArr) {
        D d10;
        z zVar;
        int i10 = C.f9324a;
        E e10 = B.f9323a;
        boolean z10 = e10.f9330c;
        int i11 = e10.f9329b;
        MessageDigest messageDigest = e10.f9328a;
        if (z10) {
            try {
                d10 = new D((MessageDigest) messageDigest.clone(), i11);
            } catch (CloneNotSupportedException unused) {
                try {
                    d10 = new D(MessageDigest.getInstance(messageDigest.getAlgorithm()), i11);
                } catch (NoSuchAlgorithmException e11) {
                    throw new AssertionError(e11);
                }
            }
        } else {
            d10 = new D(MessageDigest.getInstance(messageDigest.getAlgorithm()), i11);
        }
        byte[] bArr2 = f87450b;
        bArr2.getClass();
        int length = bArr2.length;
        if (d10.f9327c) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
        MessageDigest messageDigest2 = d10.f9325a;
        messageDigest2.update(bArr2, 0, length);
        bArr.getClass();
        int length2 = bArr.length;
        if (d10.f9327c) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
        messageDigest2.update(bArr, 0, length2);
        if (d10.f9327c) {
            throw new IllegalStateException("Cannot re-use a Hasher after calling hash() on it");
        }
        d10.f9327c = true;
        int digestLength = messageDigest2.getDigestLength();
        int i12 = d10.f9326b;
        if (i12 == digestLength) {
            byte[] bArrDigest = messageDigest2.digest();
            char[] cArr = A.f9322a;
            zVar = new z(bArrDigest);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(messageDigest2.digest(), i12);
            char[] cArr2 = A.f9322a;
            zVar = new z(bArrCopyOf);
        }
        return (byte[]) zVar.f9381b.clone();
    }

    public static byte[] f0(JSONObject jSONObject) throws JSONException {
        byte[] bArrD = j.d(jSONObject.getString("first"));
        if (bArrD.length != 32) {
            throw new JSONException("hashed PRF value with wrong length");
        }
        if (!jSONObject.has("second")) {
            return bArrD;
        }
        byte[] bArrD2 = j.d(jSONObject.getString("second"));
        if (bArrD2.length == 32) {
            return X0.k(bArrD, bArrD2);
        }
        throw new JSONException("hashed PRF value with wrong length");
    }

    public static byte[] g0(JSONObject jSONObject) throws JSONException {
        byte[] bArrD0 = d0(j.d(jSONObject.getString("first")));
        return !jSONObject.has("second") ? bArrD0 : X0.k(bArrD0, d0(j.d(jSONObject.getString("second"))));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof G) {
            return Arrays.deepEquals(this.f87451a, ((G) obj).f87451a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (byte[] bArr : this.f87451a) {
            if (bArr != null) {
                iHashCode ^= Arrays.hashCode(new Object[]{bArr});
            }
        }
        return iHashCode;
    }

    public final String toString() {
        byte[][] bArr = this.f87451a;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = null;
            for (int i10 = 0; i10 < bArr.length; i10 += 2) {
                if (bArr[i10] == null) {
                    jSONObject.put("eval", b0(bArr[i10 + 1]));
                } else {
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                        jSONObject.put("evalByCredential", jSONObject2);
                    }
                    jSONObject2.put(j.e(bArr[i10]), b0(bArr[i10 + 1]));
                }
            }
            return "PrfExtension{" + jSONObject.toString() + "}";
        } catch (JSONException e10) {
            return F9.j.c("PrfExtension{Exception:", e10.getMessage(), "}");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        byte[][] bArr = this.f87451a;
        if (bArr != null) {
            int iX2 = C4609h0.x(parcel, 1);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            C4609h0.y(parcel, iX2);
        }
        C4609h0.y(parcel, iX);
    }
}
