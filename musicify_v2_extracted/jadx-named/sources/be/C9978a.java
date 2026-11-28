package be;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9978a extends AbstractC21206a {
    public static final Parcelable.Creator<C9978a> CREATOR = new C10011u();

    /* JADX INFO: renamed from: a */
    public final String f36509a;

    /* JADX INFO: renamed from: b */
    public final String f36510b;

    /* JADX INFO: renamed from: c */
    public final long f36511c;

    /* JADX INFO: renamed from: d */
    public final String f36512d;

    /* JADX INFO: renamed from: e */
    public final String f36513e;

    /* JADX INFO: renamed from: f */
    public final String f36514f;

    /* JADX INFO: renamed from: g */
    public final String f36515g;

    /* JADX INFO: renamed from: h */
    public final String f36516h;

    /* JADX INFO: renamed from: j */
    public final String f36517j;

    /* JADX INFO: renamed from: k */
    public final long f36518k;

    /* JADX INFO: renamed from: l */
    public final String f36519l;

    /* JADX INFO: renamed from: x */
    public final C10009s f36520x;

    /* JADX INFO: renamed from: y */
    public final JSONObject f36521y;

    public C9978a(String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, long j11, String str9, C10009s c10009s) {
        this.f36509a = str;
        this.f36510b = str2;
        this.f36511c = j10;
        this.f36512d = str3;
        this.f36513e = str4;
        this.f36514f = str5;
        this.f36515g = str6;
        this.f36516h = str7;
        this.f36517j = str8;
        this.f36518k = j11;
        this.f36519l = str9;
        this.f36520x = c10009s;
        if (TextUtils.isEmpty(str6)) {
            this.f36521y = new JSONObject();
            return;
        }
        try {
            this.f36521y = new JSONObject(str6);
        } catch (JSONException e10) {
            Locale locale = Locale.ROOT;
            new StringBuilder("Error creating AdBreakClipInfo: ").append(e10.getMessage());
            this.f36515g = null;
            this.f36521y = new JSONObject();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m14228a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f36509a);
            long j10 = this.f36511c;
            Pattern pattern = C18731a.f60326a;
            jSONObject.put("duration", j10 / 1000.0d);
            long j11 = this.f36518k;
            if (j11 != -1) {
                jSONObject.put("whenSkippable", j11 / 1000.0d);
            }
            String str = this.f36516h;
            if (str != null) {
                jSONObject.put("contentId", str);
            }
            String str2 = this.f36513e;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            String str3 = this.f36510b;
            if (str3 != null) {
                jSONObject.put("title", str3);
            }
            String str4 = this.f36512d;
            if (str4 != null) {
                jSONObject.put("contentUrl", str4);
            }
            String str5 = this.f36514f;
            if (str5 != null) {
                jSONObject.put("clickThroughUrl", str5);
            }
            JSONObject jSONObject2 = this.f36521y;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str6 = this.f36517j;
            if (str6 != null) {
                jSONObject.put("posterUrl", str6);
            }
            String str7 = this.f36519l;
            if (str7 != null) {
                jSONObject.put("hlsSegmentFormat", str7);
            }
            C10009s c10009s = this.f36520x;
            if (c10009s != null) {
                jSONObject.put("vastAdsRequest", c10009s.m14257a0());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9978a)) {
            return false;
        }
        C9978a c9978a = (C9978a) obj;
        return C18731a.m24853d(this.f36509a, c9978a.f36509a) && C18731a.m24853d(this.f36510b, c9978a.f36510b) && this.f36511c == c9978a.f36511c && C18731a.m24853d(this.f36512d, c9978a.f36512d) && C18731a.m24853d(this.f36513e, c9978a.f36513e) && C18731a.m24853d(this.f36514f, c9978a.f36514f) && C18731a.m24853d(this.f36515g, c9978a.f36515g) && C18731a.m24853d(this.f36516h, c9978a.f36516h) && C18731a.m24853d(this.f36517j, c9978a.f36517j) && this.f36518k == c9978a.f36518k && C18731a.m24853d(this.f36519l, c9978a.f36519l) && C18731a.m24853d(this.f36520x, c9978a.f36520x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36509a, this.f36510b, Long.valueOf(this.f36511c), this.f36512d, this.f36513e, this.f36514f, this.f36515g, this.f36516h, this.f36517j, Long.valueOf(this.f36518k), this.f36519l, this.f36520x});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f36509a);
        C17167h0.m21491s(parcel, 3, this.f36510b);
        C17167h0.m21495w(parcel, 4, 8);
        parcel.writeLong(this.f36511c);
        C17167h0.m21491s(parcel, 5, this.f36512d);
        C17167h0.m21491s(parcel, 6, this.f36513e);
        C17167h0.m21491s(parcel, 7, this.f36514f);
        C17167h0.m21491s(parcel, 8, this.f36515g);
        C17167h0.m21491s(parcel, 9, this.f36516h);
        C17167h0.m21491s(parcel, 10, this.f36517j);
        C17167h0.m21495w(parcel, 11, 8);
        parcel.writeLong(this.f36518k);
        C17167h0.m21491s(parcel, 12, this.f36519l);
        C17167h0.m21490r(parcel, 13, this.f36520x, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
