package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: renamed from: be.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3112a extends a {
    public static final Parcelable.Creator<C3112a> CREATOR = new C3131u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f35959h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f35960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f35961k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C3129s f35962x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final JSONObject f35963y;

    public C3112a(String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, long j11, String str9, C3129s c3129s) {
        this.f35952a = str;
        this.f35953b = str2;
        this.f35954c = j10;
        this.f35955d = str3;
        this.f35956e = str4;
        this.f35957f = str5;
        this.f35958g = str6;
        this.f35959h = str7;
        this.f35960j = str8;
        this.f35961k = j11;
        this.l = str9;
        this.f35962x = c3129s;
        if (TextUtils.isEmpty(str6)) {
            this.f35963y = new JSONObject();
            return;
        }
        try {
            this.f35963y = new JSONObject(str6);
        } catch (JSONException e10) {
            Locale locale = Locale.ROOT;
            new StringBuilder("Error creating AdBreakClipInfo: ").append(e10.getMessage());
            this.f35958g = null;
            this.f35963y = new JSONObject();
        }
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f35952a);
            long j10 = this.f35954c;
            Pattern pattern = C4992a.f58768a;
            jSONObject.put("duration", j10 / 1000.0d);
            long j11 = this.f35961k;
            if (j11 != -1) {
                jSONObject.put("whenSkippable", j11 / 1000.0d);
            }
            String str = this.f35959h;
            if (str != null) {
                jSONObject.put("contentId", str);
            }
            String str2 = this.f35956e;
            if (str2 != null) {
                jSONObject.put("contentType", str2);
            }
            String str3 = this.f35953b;
            if (str3 != null) {
                jSONObject.put("title", str3);
            }
            String str4 = this.f35955d;
            if (str4 != null) {
                jSONObject.put("contentUrl", str4);
            }
            String str5 = this.f35957f;
            if (str5 != null) {
                jSONObject.put("clickThroughUrl", str5);
            }
            JSONObject jSONObject2 = this.f35963y;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
            String str6 = this.f35960j;
            if (str6 != null) {
                jSONObject.put("posterUrl", str6);
            }
            String str7 = this.l;
            if (str7 != null) {
                jSONObject.put("hlsSegmentFormat", str7);
            }
            C3129s c3129s = this.f35962x;
            if (c3129s != null) {
                jSONObject.put("vastAdsRequest", c3129s.a0());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3112a)) {
            return false;
        }
        C3112a c3112a = (C3112a) obj;
        return C4992a.d(this.f35952a, c3112a.f35952a) && C4992a.d(this.f35953b, c3112a.f35953b) && this.f35954c == c3112a.f35954c && C4992a.d(this.f35955d, c3112a.f35955d) && C4992a.d(this.f35956e, c3112a.f35956e) && C4992a.d(this.f35957f, c3112a.f35957f) && C4992a.d(this.f35958g, c3112a.f35958g) && C4992a.d(this.f35959h, c3112a.f35959h) && C4992a.d(this.f35960j, c3112a.f35960j) && this.f35961k == c3112a.f35961k && C4992a.d(this.l, c3112a.l) && C4992a.d(this.f35962x, c3112a.f35962x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35952a, this.f35953b, Long.valueOf(this.f35954c), this.f35955d, this.f35956e, this.f35957f, this.f35958g, this.f35959h, this.f35960j, Long.valueOf(this.f35961k), this.l, this.f35962x});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f35952a);
        C4609h0.s(parcel, 3, this.f35953b);
        C4609h0.w(parcel, 4, 8);
        parcel.writeLong(this.f35954c);
        C4609h0.s(parcel, 5, this.f35955d);
        C4609h0.s(parcel, 6, this.f35956e);
        C4609h0.s(parcel, 7, this.f35957f);
        C4609h0.s(parcel, 8, this.f35958g);
        C4609h0.s(parcel, 9, this.f35959h);
        C4609h0.s(parcel, 10, this.f35960j);
        C4609h0.w(parcel, 11, 8);
        parcel.writeLong(this.f35961k);
        C4609h0.s(parcel, 12, this.l);
        C4609h0.r(parcel, 13, this.f35962x, i10);
        C4609h0.y(parcel, iX);
    }
}
