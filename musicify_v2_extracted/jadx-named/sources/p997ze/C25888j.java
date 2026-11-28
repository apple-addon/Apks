package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import ne.C20854l;
import ne.C20856m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p006A6.C0087m;
import p134G4.C1505A;
import p174I3.C2212d;
import p206Je.AbstractC2898i;
import p206Je.C2896g;
import p206Je.C2900k;

/* JADX INFO: renamed from: ze.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25888j extends AbstractC25895q {
    public static final Parcelable.Creator<C25888j> CREATOR = new C25853I();

    /* JADX INFO: renamed from: a */
    public final C25891m f89427a;

    /* JADX INFO: renamed from: b */
    public final C25893o f89428b;

    /* JADX INFO: renamed from: c */
    public final byte[] f89429c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f89430d;

    /* JADX INFO: renamed from: e */
    public final Double f89431e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f89432f;

    /* JADX INFO: renamed from: g */
    public final C25878e f89433g;

    /* JADX INFO: renamed from: h */
    public final Integer f89434h;

    /* JADX INFO: renamed from: j */
    public final C25897s f89435j;

    /* JADX INFO: renamed from: k */
    public final EnumC25874c f89436k;

    /* JADX INFO: renamed from: l */
    public final C25876d f89437l;

    /* JADX INFO: renamed from: x */
    public final String f89438x;

    /* JADX INFO: renamed from: y */
    public final ResultReceiver f89439y;

    public C25888j(C25891m c25891m, C25893o c25893o, byte[] bArr, ArrayList arrayList, Double d10, ArrayList arrayList2, C25878e c25878e, Integer num, C25897s c25897s, String str, C25876d c25876d, String str2, ResultReceiver resultReceiver) {
        this.f89439y = resultReceiver;
        if (str2 != null) {
            try {
                C25888j c25888jM32250a0 = m32250a0(new JSONObject(str2));
                this.f89427a = c25888jM32250a0.f89427a;
                this.f89428b = c25888jM32250a0.f89428b;
                this.f89429c = c25888jM32250a0.f89429c;
                this.f89430d = c25888jM32250a0.f89430d;
                this.f89431e = c25888jM32250a0.f89431e;
                this.f89432f = c25888jM32250a0.f89432f;
                this.f89433g = c25888jM32250a0.f89433g;
                this.f89434h = c25888jM32250a0.f89434h;
                this.f89435j = c25888jM32250a0.f89435j;
                this.f89436k = c25888jM32250a0.f89436k;
                this.f89437l = c25888jM32250a0.f89437l;
                this.f89438x = str2;
                return;
            } catch (JSONException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        C20856m.m27427h(c25891m);
        this.f89427a = c25891m;
        C20856m.m27427h(c25893o);
        this.f89428b = c25893o;
        C20856m.m27427h(bArr);
        this.f89429c = bArr;
        C20856m.m27427h(arrayList);
        this.f89430d = arrayList;
        this.f89431e = d10;
        this.f89432f = arrayList2;
        this.f89433g = c25878e;
        this.f89434h = num;
        this.f89435j = c25897s;
        if (str != null) {
            try {
                this.f89436k = EnumC25874c.m32247a(str);
            } catch (EnumC25874c.a e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            this.f89436k = null;
        }
        this.f89437l = c25876d;
        this.f89438x = null;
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
    /* JADX INFO: renamed from: a0 */
    public static C25888j m32250a0(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        C25878e c25878e;
        C25876d c25876d;
        EnumC25874c enumC25874cM32247a;
        int i10;
        C25851G c25851g;
        C25851G c25851gM32240a0;
        C25877d0 c25877d0;
        C25898t c25898t;
        C25887i0 c25887i0;
        C25902x c25902x;
        C25904z c25904z;
        C25881f0 c25881f0;
        C25847C c25847c;
        C25886i c25886i;
        C25860P c25860p;
        JSONArray jSONArray;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        JSONArray jSONArray2;
        String str2;
        AbstractC2898i c2900k;
        boolean z10 = true;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        C25891m c25891m = new C25891m(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        C25893o c25893o = new C25893o(jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString(PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME), C13012j.m16719d(jSONObject3.getString("id")));
        byte[] bArrM16719d = C13012j.m16719d(jSONObject.getString("challenge"));
        C20856m.m27427h(bArrM16719d);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList4 = new ArrayList();
        for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i11);
            try {
                c2900k = new C2900k(new C25890l(jSONObject4.getString("type"), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                c2900k = C2896g.f9466a;
            }
            if (c2900k.mo4731b()) {
                arrayList4.add(c2900k.mo4730a());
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
                Parcelable.Creator<C25889k> creator = C25889k.CREATOR;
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
                                hashSet.add(Transport.m20365a(string2));
                            } catch (Transport.C16489a unused2) {
                                "Ignoring unrecognized transport ".concat(string2);
                            }
                        }
                        i14++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList3 = new ArrayList(hashSet);
                }
                arrayList.add(new C25889k(string, bArrDecode, arrayList3));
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
            c25878e = new C25878e(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            c25878e = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            C25884h c25884h = jSONObject7.has("fidoAppIdExtension") ? new C25884h(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                c25884h = new C25884h(jSONObject7.getString("appid"));
            }
            C25884h c25884h2 = c25884h;
            if (!jSONObject7.has("prf")) {
                i10 = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    c25851gM32240a0 = C25851G.m32240a0(jSONObject7.getJSONObject("prfAlreadyHashed"), z12);
                } else {
                    c25851g = null;
                }
                if (jSONObject7.has("cableAuthenticationExtension")) {
                    jSONArray = jSONObject7.getJSONArray("cableAuthenticationExtension");
                    arrayList2 = new ArrayList();
                    while (i10 < jSONArray.length()) {
                        JSONObject jSONObject8 = jSONArray.getJSONObject(i10);
                        arrayList2.add(new C25873b0(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                        i10++;
                    }
                    c25877d0 = new C25877d0(arrayList2);
                } else {
                    c25877d0 = null;
                }
                if (jSONObject7.has("userVerificationMethodExtension")) {
                    c25898t = new C25898t(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
                } else {
                    c25898t = null;
                }
                if (jSONObject7.has("google_multiAssertionExtension")) {
                    c25887i0 = new C25887i0(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
                } else {
                    c25887i0 = null;
                }
                if (jSONObject7.has("google_sessionIdExtension")) {
                    c25902x = new C25902x(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
                } else {
                    c25902x = null;
                }
                if (jSONObject7.has("google_silentVerificationExtension")) {
                    c25904z = new C25904z(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
                } else {
                    c25904z = null;
                }
                if (jSONObject7.has("devicePublicKeyExtension")) {
                    jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                    c25881f0 = new C25881f0();
                } else {
                    c25881f0 = null;
                }
                if (jSONObject7.has("google_tunnelServerIdExtension")) {
                    c25847c = new C25847C(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
                } else {
                    c25847c = null;
                }
                if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                    c25886i = new C25886i(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
                } else {
                    c25886i = null;
                }
                if (jSONObject7.has("txAuthSimple")) {
                    c25860p = new C25860P(jSONObject7.getString("txAuthSimple"));
                } else {
                    c25860p = null;
                }
                c25876d = new C25876d(c25884h2, c25877d0, c25898t, c25887i0, c25902x, c25904z, c25881f0, c25847c, c25886i, c25851g, c25860p, null);
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i10 = 0;
                c25851gM32240a0 = C25851G.m32240a0(jSONObject7.getJSONObject("prf"), false);
            }
            c25851g = c25851gM32240a0;
            if (jSONObject7.has("cableAuthenticationExtension")) {
                jSONArray = jSONObject7.getJSONArray("cableAuthenticationExtension");
                arrayList2 = new ArrayList();
                while (i10 < jSONArray.length()) {
                    JSONObject jSONObject9 = jSONArray.getJSONObject(i10);
                    arrayList2.add(new C25873b0(jSONObject9.getLong("version"), Base64.decode(jSONObject9.getString("clientEid"), 11), Base64.decode(jSONObject9.getString("authenticatorEid"), 11), Base64.decode(jSONObject9.getString("sessionPreKey"), 11)));
                    i10++;
                }
                c25877d0 = new C25877d0(arrayList2);
            } else {
                c25877d0 = null;
            }
            if (jSONObject7.has("userVerificationMethodExtension")) {
                c25898t = new C25898t(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm"));
            } else {
                c25898t = null;
            }
            if (jSONObject7.has("google_multiAssertionExtension")) {
                c25887i0 = new C25887i0(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion"));
            } else {
                c25887i0 = null;
            }
            if (jSONObject7.has("google_sessionIdExtension")) {
                c25902x = new C25902x(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId"));
            } else {
                c25902x = null;
            }
            if (jSONObject7.has("google_silentVerificationExtension")) {
                c25904z = new C25904z(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification"));
            } else {
                c25904z = null;
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
                jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                c25881f0 = new C25881f0();
            } else {
                c25881f0 = null;
            }
            if (jSONObject7.has("google_tunnelServerIdExtension")) {
                c25847c = new C25847C(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId"));
            } else {
                c25847c = null;
            }
            if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                c25886i = new C25886i(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment"));
            } else {
                c25886i = null;
            }
            if (jSONObject7.has("txAuthSimple")) {
                c25860p = new C25860P(jSONObject7.getString("txAuthSimple"));
            } else {
                c25860p = null;
            }
            c25876d = new C25876d(c25884h2, c25877d0, c25898t, c25887i0, c25902x, c25904z, c25881f0, c25847c, c25886i, c25851g, c25860p, null);
        } else {
            c25876d = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                enumC25874cM32247a = EnumC25874c.m32247a(jSONObject.getString("attestation"));
            } catch (EnumC25874c.a unused3) {
                enumC25874cM32247a = EnumC25874c.NONE;
            }
        } else {
            enumC25874cM32247a = null;
        }
        return new C25888j(c25891m, c25893o, bArrM16719d, arrayList4, dValueOf, arrayList, c25878e, null, null, enumC25874cM32247a == null ? null : enumC25874cM32247a.toString(), c25876d, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25888j)) {
            return false;
        }
        C25888j c25888j = (C25888j) obj;
        if (!C20854l.m27418a(this.f89427a, c25888j.f89427a) || !C20854l.m27418a(this.f89428b, c25888j.f89428b) || !Arrays.equals(this.f89429c, c25888j.f89429c) || !C20854l.m27418a(this.f89431e, c25888j.f89431e)) {
            return false;
        }
        ArrayList arrayList = this.f89430d;
        ArrayList arrayList2 = c25888j.f89430d;
        if (!arrayList.containsAll(arrayList2) || !arrayList2.containsAll(arrayList)) {
            return false;
        }
        ArrayList arrayList3 = this.f89432f;
        ArrayList arrayList4 = c25888j.f89432f;
        return ((arrayList3 == null && arrayList4 == null) || (arrayList3 != null && arrayList4 != null && arrayList3.containsAll(arrayList4) && arrayList4.containsAll(arrayList3))) && C20854l.m27418a(this.f89433g, c25888j.f89433g) && C20854l.m27418a(this.f89434h, c25888j.f89434h) && C20854l.m27418a(this.f89435j, c25888j.f89435j) && C20854l.m27418a(this.f89436k, c25888j.f89436k) && C20854l.m27418a(this.f89437l, c25888j.f89437l) && C20854l.m27418a(this.f89438x, c25888j.f89438x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89427a, this.f89428b, Integer.valueOf(Arrays.hashCode(this.f89429c)), this.f89430d, this.f89431e, this.f89432f, this.f89433g, this.f89434h, this.f89435j, this.f89436k, this.f89437l, this.f89438x});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f89427a);
        String strValueOf2 = String.valueOf(this.f89428b);
        String strM16720e = C13012j.m16720e(this.f89429c);
        String strValueOf3 = String.valueOf(this.f89430d);
        String strValueOf4 = String.valueOf(this.f89432f);
        String strValueOf5 = String.valueOf(this.f89433g);
        String strValueOf6 = String.valueOf(this.f89435j);
        String strValueOf7 = String.valueOf(this.f89436k);
        String strValueOf8 = String.valueOf(this.f89437l);
        StringBuilder sbM226b = C0087m.m226b("PublicKeyCredentialCreationOptions{\n rp=", strValueOf, ", \n user=", strValueOf2, ", \n challenge=");
        C1505A.m2596c(sbM226b, strM16720e, ", \n parameters=", strValueOf3, ", \n timeoutSeconds=");
        sbM226b.append(this.f89431e);
        sbM226b.append(", \n excludeList=");
        sbM226b.append(strValueOf4);
        sbM226b.append(", \n authenticatorSelection=");
        sbM226b.append(strValueOf5);
        sbM226b.append(", \n requestId=");
        sbM226b.append(this.f89434h);
        sbM226b.append(", \n tokenBinding=");
        sbM226b.append(strValueOf6);
        sbM226b.append(", \n attestationConveyancePreference=");
        return C2212d.m3578e(sbM226b, strValueOf7, ", \n authenticationExtensions=", strValueOf8, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 2, this.f89427a, i10);
        C17167h0.m21490r(parcel, 3, this.f89428b, i10);
        C17167h0.m21484l(parcel, 4, this.f89429c);
        C17167h0.m21494v(parcel, 5, this.f89430d);
        Double d10 = this.f89431e;
        if (d10 != null) {
            C17167h0.m21495w(parcel, 6, 8);
            parcel.writeDouble(d10.doubleValue());
        }
        C17167h0.m21494v(parcel, 7, this.f89432f);
        C17167h0.m21490r(parcel, 8, this.f89433g, i10);
        C17167h0.m21488p(parcel, 9, this.f89434h);
        C17167h0.m21490r(parcel, 10, this.f89435j, i10);
        EnumC25874c enumC25874c = this.f89436k;
        C17167h0.m21491s(parcel, 11, enumC25874c == null ? null : enumC25874c.toString());
        C17167h0.m21490r(parcel, 12, this.f89437l, i10);
        C17167h0.m21491s(parcel, 13, this.f89438x);
        C17167h0.m21490r(parcel, 14, this.f89439y, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
