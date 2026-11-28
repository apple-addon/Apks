package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p384se.d;

/* JADX INFO: renamed from: be.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3125n extends p304oe.a {
    public static final Parcelable.Creator<C3125n> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaInfo f36041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f36044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f36045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f36046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f36047g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f36048h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public JSONObject f36049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f36050k;

    /* JADX INFO: renamed from: be.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3125n f36052a;

        public b(C3125n c3125n) {
            Objects.requireNonNull(c3125n);
            this.f36052a = c3125n;
        }
    }

    public C3125n(MediaInfo mediaInfo, int i10, boolean z10, double d10, double d11, double d12, long[] jArr, String str) {
        this.f36044d = Double.NaN;
        this.f36050k = new b(this);
        this.f36041a = mediaInfo;
        this.f36042b = i10;
        this.f36043c = z10;
        this.f36044d = d10;
        this.f36045e = d11;
        this.f36046f = d12;
        this.f36047g = jArr;
        this.f36048h = str;
        if (str == null) {
            this.f36049j = null;
            return;
        }
        try {
            this.f36049j = new JSONObject(this.f36048h);
        } catch (JSONException unused) {
            this.f36049j = null;
            this.f36048h = null;
        }
    }

    public final boolean a0(JSONObject jSONObject) throws JSONException {
        boolean z10;
        long[] jArr;
        boolean z11;
        int i10;
        boolean z12 = false;
        if (jSONObject.has("media")) {
            this.f36041a = new MediaInfo(jSONObject.getJSONObject("media"));
            z10 = true;
        } else {
            z10 = false;
        }
        if (jSONObject.has(PlayerConstants.KEY_ITEMID) && this.f36042b != (i10 = jSONObject.getInt(PlayerConstants.KEY_ITEMID))) {
            this.f36042b = i10;
            z10 = true;
        }
        if (jSONObject.has("autoplay") && this.f36043c != (z11 = jSONObject.getBoolean("autoplay"))) {
            this.f36043c = z11;
            z10 = true;
        }
        double dOptDouble = jSONObject.optDouble("startTime");
        if (Double.isNaN(dOptDouble) != Double.isNaN(this.f36044d) || (!Double.isNaN(dOptDouble) && Math.abs(dOptDouble - this.f36044d) > 1.0E-7d)) {
            this.f36044d = dOptDouble;
            z10 = true;
        }
        if (jSONObject.has(CarPlaybackEvent.KEY_PLAYBACK_DURATION)) {
            double d10 = jSONObject.getDouble(CarPlaybackEvent.KEY_PLAYBACK_DURATION);
            if (Math.abs(d10 - this.f36045e) > 1.0E-7d) {
                this.f36045e = d10;
                z10 = true;
            }
        }
        if (jSONObject.has("preloadTime")) {
            double d11 = jSONObject.getDouble("preloadTime");
            if (Math.abs(d11 - this.f36046f) > 1.0E-7d) {
                this.f36046f = d11;
                z10 = true;
            }
        }
        if (jSONObject.has("activeTrackIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("activeTrackIds");
            int length = jSONArray.length();
            jArr = new long[length];
            for (int i11 = 0; i11 < length; i11++) {
                jArr[i11] = jSONArray.getLong(i11);
            }
            long[] jArr2 = this.f36047g;
            if (jArr2 == null || jArr2.length != length) {
                z12 = true;
                break;
            }
            for (int i12 = 0; i12 < length; i12++) {
                if (this.f36047g[i12] != jArr[i12]) {
                    z12 = true;
                    break;
                }
            }
        } else {
            jArr = null;
        }
        if (z12) {
            this.f36047g = jArr;
            z10 = true;
        }
        if (!jSONObject.has("customData")) {
            return z10;
        }
        this.f36049j = jSONObject.getJSONObject("customData");
        return true;
    }

    public final JSONObject b0() {
        JSONObject jSONObject = new JSONObject();
        try {
            MediaInfo mediaInfo = this.f36041a;
            if (mediaInfo != null) {
                jSONObject.put("media", mediaInfo.b0());
            }
            int i10 = this.f36042b;
            if (i10 != 0) {
                jSONObject.put(PlayerConstants.KEY_ITEMID, i10);
            }
            jSONObject.put("autoplay", this.f36043c);
            if (!Double.isNaN(this.f36044d)) {
                jSONObject.put("startTime", this.f36044d);
            }
            double d10 = this.f36045e;
            if (d10 != Double.POSITIVE_INFINITY) {
                jSONObject.put(CarPlaybackEvent.KEY_PLAYBACK_DURATION, d10);
            }
            jSONObject.put("preloadTime", this.f36046f);
            if (this.f36047g != null) {
                JSONArray jSONArray = new JSONArray();
                for (long j10 : this.f36047g) {
                    jSONArray.put(j10);
                }
                jSONObject.put("activeTrackIds", jSONArray);
            }
            JSONObject jSONObject2 = this.f36049j;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3125n)) {
            return false;
        }
        C3125n c3125n = (C3125n) obj;
        JSONObject jSONObject = this.f36049j;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = c3125n.f36049j;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || d.a(jSONObject, jSONObject2)) && C4992a.d(this.f36041a, c3125n.f36041a) && this.f36042b == c3125n.f36042b && this.f36043c == c3125n.f36043c && ((Double.isNaN(this.f36044d) && Double.isNaN(c3125n.f36044d)) || this.f36044d == c3125n.f36044d) && this.f36045e == c3125n.f36045e && this.f36046f == c3125n.f36046f && Arrays.equals(this.f36047g, c3125n.f36047g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36041a, Integer.valueOf(this.f36042b), Boolean.valueOf(this.f36043c), Double.valueOf(this.f36044d), Double.valueOf(this.f36045e), Double.valueOf(this.f36046f), Integer.valueOf(Arrays.hashCode(this.f36047g)), String.valueOf(this.f36049j)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36049j;
        this.f36048h = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 2, this.f36041a, i10);
        int i11 = this.f36042b;
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(i11);
        boolean z10 = this.f36043c;
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(z10 ? 1 : 0);
        double d10 = this.f36044d;
        C4609h0.w(parcel, 5, 8);
        parcel.writeDouble(d10);
        double d11 = this.f36045e;
        C4609h0.w(parcel, 6, 8);
        parcel.writeDouble(d11);
        double d12 = this.f36046f;
        C4609h0.w(parcel, 7, 8);
        parcel.writeDouble(d12);
        C4609h0.q(parcel, 8, this.f36047g);
        C4609h0.s(parcel, 9, this.f36048h);
        C4609h0.y(parcel, iX);
    }

    public C3125n(JSONObject jSONObject) throws JSONException {
        this(null, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        a0(jSONObject);
    }

    /* JADX INFO: renamed from: be.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3125n f36051a;

        public a(MediaInfo mediaInfo) throws IllegalArgumentException {
            C3125n c3125n = new C3125n(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
            if (mediaInfo == null) {
                throw new IllegalArgumentException("media cannot be null.");
            }
            this.f36051a = c3125n;
        }

        public final C3125n a() {
            C3125n c3125n = this.f36051a;
            if (c3125n.f36041a == null) {
                throw new IllegalArgumentException("media cannot be null.");
            }
            if (!Double.isNaN(c3125n.f36044d) && c3125n.f36044d < 0.0d) {
                throw new IllegalArgumentException("startTime cannot be negative or NaN.");
            }
            if (Double.isNaN(c3125n.f36045e)) {
                throw new IllegalArgumentException("playbackDuration cannot be NaN.");
            }
            if (Double.isNaN(c3125n.f36046f) || c3125n.f36046f < 0.0d) {
                throw new IllegalArgumentException("preloadTime cannot be negative or Nan.");
            }
            return c3125n;
        }

        public a(JSONObject jSONObject) throws JSONException {
            this.f36051a = new C3125n(jSONObject);
        }
    }
}
