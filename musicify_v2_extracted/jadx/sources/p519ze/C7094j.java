package p519ze;

import A6.m;
import G4.A;
import I3.C1283d;
import Je.AbstractC1506i;
import Je.C1504g;
import Je.C1508k;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import com.apple.android.music.library3.librarypin.j;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: renamed from: ze.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7094j extends AbstractC7101q {
    public static final Parcelable.Creator<C7094j> CREATOR = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7097m f87477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C7099o f87478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f87479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f87480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Double f87481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f87482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C7089e f87483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f87484h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C7102s f87485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final EnumC7087c f87486k;
    public final C7088d l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f87487x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ResultReceiver f87488y;

    public C7094j(C7097m c7097m, C7099o c7099o, byte[] bArr, ArrayList arrayList, Double d10, ArrayList arrayList2, C7089e c7089e, Integer num, C7102s c7102s, String str, C7088d c7088d, String str2, ResultReceiver resultReceiver) {
        this.f87488y = resultReceiver;
        if (str2 != null) {
            try {
                C7094j c7094jA0 = a0(new JSONObject(str2));
                this.f87477a = c7094jA0.f87477a;
                this.f87478b = c7094jA0.f87478b;
                this.f87479c = c7094jA0.f87479c;
                this.f87480d = c7094jA0.f87480d;
                this.f87481e = c7094jA0.f87481e;
                this.f87482f = c7094jA0.f87482f;
                this.f87483g = c7094jA0.f87483g;
                this.f87484h = c7094jA0.f87484h;
                this.f87485j = c7094jA0.f87485j;
                this.f87486k = c7094jA0.f87486k;
                this.l = c7094jA0.l;
                this.f87487x = str2;
                return;
            } catch (JSONException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        C5538m.h(c7097m);
        this.f87477a = c7097m;
        C5538m.h(c7099o);
        this.f87478b = c7099o;
        C5538m.h(bArr);
        this.f87479c = bArr;
        C5538m.h(arrayList);
        this.f87480d = arrayList;
        this.f87481e = d10;
        this.f87482f = arrayList2;
        this.f87483g = c7089e;
        this.f87484h = num;
        this.f87485j = c7102s;
        if (str != null) {
            try {
                this.f87486k = EnumC7087c.a(str);
            } catch (EnumC7087c.a e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            this.f87486k = null;
        }
        this.l = c7088d;
        this.f87487x = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0261  */
    /* JADX WARN: Code duplicated, block: B:104:0x026b  */
    /* JADX WARN: Code duplicated, block: B:105:0x027d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0287  */
    /* JADX WARN: Code duplicated, block: B:109:0x0299  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:125:0x0309  */
    /* JADX WARN: Code duplicated, block: B:128:0x0313  */
    /* JADX WARN: Code duplicated, block: B:129:0x0325  */
    /* JADX WARN: Code duplicated, block: B:132:0x032f  */
    /* JADX WARN: Code duplicated, block: B:133:0x033b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0211  */
    /* JADX WARN: Code duplicated, block: B:99:0x0220 A[LOOP:3: B:97:0x021a->B:99:0x0220, LOOP_END] */
    public static C7094j a0(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        C7089e c7089e;
        C7088d c7088d;
        EnumC7087c enumC7087cA;
        int i10;
        G g10;
        G gA0;
        d0 d0Var;
        C7103t c7103t;
        i0 i0Var;
        C7107x c7107x;
        C7109z c7109z;
        f0 f0Var;
        C c10;
        C7093i c7093i;
        P p8;
        JSONArray jSONArray;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        JSONArray jSONArray2;
        String str2;
        AbstractC1506i c1508k;
        boolean z10 = true;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        C7097m c7097m = new C7097m(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        C7099o c7099o = new C7099o(jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString(PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME), j.d(jSONObject3.getString("id")));
        byte[] bArrD = j.d(jSONObject.getString("challenge"));
        C5538m.h(bArrD);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList4 = new ArrayList();
        for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i11);
            try {
                c1508k = new C1508k(new C7096l(jSONObject4.getString("type"), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                c1508k = C1504g.f9354a;
            }
            if (c1508k.b()) {
                arrayList4.add(c1508k.a());
            }
        }
        Double dValueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d) : null;
        int i12 = 11;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("excludeCredentials");
            arrayList = new ArrayList();
            int i13 = 0;
            while (i13 < jSONArray4.length()) {
                JSONObject jSONObject5 = jSONArray4.getJSONObject(i13);
                Parcelable.Creator<C7095k> creator = C7095k.CREATOR;
                String string = jSONObject5.getString("type");
                boolean z11 = z10;
                byte[] bArrDecode = Base64.decode(jSONObject5.getString(str3), i12);
                if (!jSONObject5.has("transports") || (jSONArray2 = jSONObject5.getJSONArray("transports")) == null) {
                    str = str3;
                    arrayList3 = null;
                } else {
                    HashSet hashSet = new HashSet(jSONArray2.length());
                    int i14 = 0;
                    while (i14 < jSONArray2.length()) {
                        String string2 = jSONArray2.getString(i14);
                        if (string2 == null || string2.isEmpty()) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                            try {
                                hashSet.add(Transport.a(string2));
                            } catch (Transport.a unused2) {
                                "Ignoring unrecognized transport ".concat(string2);
                            }
                        }
                        i14++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList3 = new ArrayList(hashSet);
                }
                arrayList.add(new C7095k(string, bArrDecode, arrayList3));
                i13++;
                z10 = z11;
                jSONArray4 = jSONArray4;
                str3 = str;
                i12 = 11;
            }
        } else {
            arrayList = null;
        }
        boolean z12 = z10;
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            c7089e = new C7089e(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            c7089e = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            C7092h c7092h = jSONObject7.has("fidoAppIdExtension") ? new C7092h(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                c7092h = new C7092h(jSONObject7.getString("appid"));
            }
            C7092h c7092h2 = c7092h;
            if (!jSONObject7.has("prf")) {
                i10 = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    gA0 = G.a0(jSONObject7.getJSONObject("prfAlreadyHashed"), z12);
                } else {
                    g10 = null;
                }
                if (jSONObject7.has("cableAuthenticationExtension")) {
                    jSONArray = jSONObject7.getJSONArray("cableAuthenticationExtension");
                    arrayList2 = new ArrayList();
                    while (i10 < jSONArray.length()) {
                        JSONObject jSONObject8 = jSONArray.getJSONObject(i10);
                        arrayList2.add(new b0(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                        i10++;
                    }
                    d0Var = new d0(arrayList2);
                } else {
                    d0Var = null;
                }
                if (jSONObject7.has("userVerificationMethodExtension")) {
                    c7103t = new C7103t(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
                } else {
                    c7103t = null;
                }
                if (jSONObject7.has("google_multiAssertionExtension")) {
                    i0Var = new i0(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
                } else {
                    i0Var = null;
                }
                if (jSONObject7.has("google_sessionIdExtension")) {
                    c7107x = new C7107x(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
                } else {
                    c7107x = null;
                }
                if (jSONObject7.has("google_silentVerificationExtension")) {
                    c7109z = new C7109z(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
                } else {
                    c7109z = null;
                }
                if (jSONObject7.has("devicePublicKeyExtension")) {
                    jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                    f0Var = new f0();
                } else {
                    f0Var = null;
                }
                if (jSONObject7.has("google_tunnelServerIdExtension")) {
                    c10 = new C(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
                } else {
                    c10 = null;
                }
                if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                    c7093i = new C7093i(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
                } else {
                    c7093i = null;
                }
                if (jSONObject7.has("txAuthSimple")) {
                    p8 = new P(jSONObject7.getString("txAuthSimple"));
                } else {
                    p8 = null;
                }
                c7088d = new C7088d(c7092h2, d0Var, c7103t, i0Var, c7107x, c7109z, f0Var, c10, c7093i, g10, p8, null);
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i10 = 0;
                gA0 = G.a0(jSONObject7.getJSONObject("prf"), false);
            }
            g10 = gA0;
            if (jSONObject7.has("cableAuthenticationExtension")) {
                jSONArray = jSONObject7.getJSONArray("cableAuthenticationExtension");
                arrayList2 = new ArrayList();
                while (i10 < jSONArray.length()) {
                    JSONObject jSONObject9 = jSONArray.getJSONObject(i10);
                    arrayList2.add(new b0(jSONObject9.getLong("version"), Base64.decode(jSONObject9.getString("clientEid"), 11), Base64.decode(jSONObject9.getString("authenticatorEid"), 11), Base64.decode(jSONObject9.getString("sessionPreKey"), 11)));
                    i10++;
                }
                d0Var = new d0(arrayList2);
            } else {
                d0Var = null;
            }
            if (jSONObject7.has("userVerificationMethodExtension")) {
                c7103t = new C7103t(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
            } else {
                c7103t = null;
            }
            if (jSONObject7.has("google_multiAssertionExtension")) {
                i0Var = new i0(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
            } else {
                i0Var = null;
            }
            if (jSONObject7.has("google_sessionIdExtension")) {
                c7107x = new C7107x(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
            } else {
                c7107x = null;
            }
            if (jSONObject7.has("google_silentVerificationExtension")) {
                c7109z = new C7109z(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
            } else {
                c7109z = null;
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
                jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                f0Var = new f0();
            } else {
                f0Var = null;
            }
            if (jSONObject7.has("google_tunnelServerIdExtension")) {
                c10 = new C(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
            } else {
                c10 = null;
            }
            if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                c7093i = new C7093i(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
            } else {
                c7093i = null;
            }
            if (jSONObject7.has("txAuthSimple")) {
                p8 = new P(jSONObject7.getString("txAuthSimple"));
            } else {
                p8 = null;
            }
            c7088d = new C7088d(c7092h2, d0Var, c7103t, i0Var, c7107x, c7109z, f0Var, c10, c7093i, g10, p8, null);
        } else {
            c7088d = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                enumC7087cA = EnumC7087c.a(jSONObject.getString("attestation"));
            } catch (EnumC7087c.a unused3) {
                enumC7087cA = EnumC7087c.NONE;
            }
        } else {
            enumC7087cA = null;
        }
        return new C7094j(c7097m, c7099o, bArrD, arrayList4, dValueOf, arrayList, c7089e, null, null, enumC7087cA == null ? null : enumC7087cA.toString(), c7088d, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7094j)) {
            return false;
        }
        C7094j c7094j = (C7094j) obj;
        if (!C5537l.a(this.f87477a, c7094j.f87477a) || !C5537l.a(this.f87478b, c7094j.f87478b) || !Arrays.equals(this.f87479c, c7094j.f87479c) || !C5537l.a(this.f87481e, c7094j.f87481e)) {
            return false;
        }
        ArrayList arrayList = this.f87480d;
        ArrayList arrayList2 = c7094j.f87480d;
        if (!arrayList.containsAll(arrayList2) || !arrayList2.containsAll(arrayList)) {
            return false;
        }
        ArrayList arrayList3 = this.f87482f;
        ArrayList arrayList4 = c7094j.f87482f;
        return ((arrayList3 == null && arrayList4 == null) || (arrayList3 != null && arrayList4 != null && arrayList3.containsAll(arrayList4) && arrayList4.containsAll(arrayList3))) && C5537l.a(this.f87483g, c7094j.f87483g) && C5537l.a(this.f87484h, c7094j.f87484h) && C5537l.a(this.f87485j, c7094j.f87485j) && C5537l.a(this.f87486k, c7094j.f87486k) && C5537l.a(this.l, c7094j.l) && C5537l.a(this.f87487x, c7094j.f87487x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87477a, this.f87478b, Integer.valueOf(Arrays.hashCode(this.f87479c)), this.f87480d, this.f87481e, this.f87482f, this.f87483g, this.f87484h, this.f87485j, this.f87486k, this.l, this.f87487x});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f87477a);
        String strValueOf2 = String.valueOf(this.f87478b);
        String strE = j.e(this.f87479c);
        String strValueOf3 = String.valueOf(this.f87480d);
        String strValueOf4 = String.valueOf(this.f87482f);
        String strValueOf5 = String.valueOf(this.f87483g);
        String strValueOf6 = String.valueOf(this.f87485j);
        String strValueOf7 = String.valueOf(this.f87486k);
        String strValueOf8 = String.valueOf(this.l);
        StringBuilder sbB = m.b("PublicKeyCredentialCreationOptions{\n rp=", strValueOf, ", \n user=", strValueOf2, ", \n challenge=");
        A.c(sbB, strE, ", \n parameters=", strValueOf3, ", \n timeoutSeconds=");
        sbB.append(this.f87481e);
        sbB.append(", \n excludeList=");
        sbB.append(strValueOf4);
        sbB.append(", \n authenticatorSelection=");
        sbB.append(strValueOf5);
        sbB.append(", \n requestId=");
        sbB.append(this.f87484h);
        sbB.append(", \n tokenBinding=");
        sbB.append(strValueOf6);
        sbB.append(", \n attestationConveyancePreference=");
        return C1283d.e(sbB, strValueOf7, ", \n authenticationExtensions=", strValueOf8, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 2, this.f87477a, i10);
        C4609h0.r(parcel, 3, this.f87478b, i10);
        C4609h0.l(parcel, 4, this.f87479c);
        C4609h0.v(parcel, 5, this.f87480d);
        Double d10 = this.f87481e;
        if (d10 != null) {
            C4609h0.w(parcel, 6, 8);
            parcel.writeDouble(d10.doubleValue());
        }
        C4609h0.v(parcel, 7, this.f87482f);
        C4609h0.r(parcel, 8, this.f87483g, i10);
        C4609h0.p(parcel, 9, this.f87484h);
        C4609h0.r(parcel, 10, this.f87485j, i10);
        EnumC7087c enumC7087c = this.f87486k;
        C4609h0.s(parcel, 11, enumC7087c == null ? null : enumC7087c.toString());
        C4609h0.r(parcel, 12, this.l, i10);
        C4609h0.s(parcel, 13, this.f87487x);
        C4609h0.r(parcel, 14, this.f87488y, i10);
        C4609h0.y(parcel, iX);
    }
}
