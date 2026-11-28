package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;
import se.C23190d;

/* JADX INFO: renamed from: be.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10004n extends AbstractC21206a {
    public static final Parcelable.Creator<C10004n> CREATOR = new C9979a0();

    /* JADX INFO: renamed from: a */
    public MediaInfo f36600a;

    /* JADX INFO: renamed from: b */
    public int f36601b;

    /* JADX INFO: renamed from: c */
    public boolean f36602c;

    /* JADX INFO: renamed from: d */
    public double f36603d;

    /* JADX INFO: renamed from: e */
    public double f36604e;

    /* JADX INFO: renamed from: f */
    public double f36605f;

    /* JADX INFO: renamed from: g */
    public long[] f36606g;

    /* JADX INFO: renamed from: h */
    public String f36607h;

    /* JADX INFO: renamed from: j */
    public JSONObject f36608j;

    /* JADX INFO: renamed from: k */
    public final b f36609k;

    /* JADX INFO: renamed from: be.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10004n f36611a;

        public b(C10004n c10004n) {
            Objects.requireNonNull(c10004n);
            this.f36611a = c10004n;
        }
    }

    public C10004n(MediaInfo mediaInfo, int i10, boolean z10, double d10, double d11, double d12, long[] jArr, String str) {
        this.f36603d = Double.NaN;
        this.f36609k = new b(this);
        this.f36600a = mediaInfo;
        this.f36601b = i10;
        this.f36602c = z10;
        this.f36603d = d10;
        this.f36604e = d11;
        this.f36605f = d12;
        this.f36606g = jArr;
        this.f36607h = str;
        if (str == null) {
            this.f36608j = null;
            return;
        }
        try {
            this.f36608j = new JSONObject(this.f36607h);
        } catch (JSONException unused) {
            this.f36608j = null;
            this.f36607h = null;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m14248a0(JSONObject jSONObject) throws JSONException {
        boolean z10;
        long[] jArr;
        boolean z11;
        int i10;
        boolean z12 = false;
        if (jSONObject.has("media")) {
            this.f36600a = new MediaInfo(jSONObject.getJSONObject("media"));
            z10 = true;
        } else {
            z10 = false;
        }
        if (jSONObject.has(PlayerConstants.KEY_ITEMID) && this.f36601b != (i10 = jSONObject.getInt(PlayerConstants.KEY_ITEMID))) {
            this.f36601b = i10;
            z10 = true;
        }
        if (jSONObject.has("autoplay") && this.f36602c != (z11 = jSONObject.getBoolean("autoplay"))) {
            this.f36602c = z11;
            z10 = true;
        }
        double dOptDouble = jSONObject.optDouble("startTime");
        if (Double.isNaN(dOptDouble) != Double.isNaN(this.f36603d) || (!Double.isNaN(dOptDouble) && Math.abs(dOptDouble - this.f36603d) > 1.0E-7d)) {
            this.f36603d = dOptDouble;
            z10 = true;
        }
        if (jSONObject.has(CarPlaybackEvent.KEY_PLAYBACK_DURATION)) {
            double d10 = jSONObject.getDouble(CarPlaybackEvent.KEY_PLAYBACK_DURATION);
            if (Math.abs(d10 - this.f36604e) > 1.0E-7d) {
                this.f36604e = d10;
                z10 = true;
            }
        }
        if (jSONObject.has("preloadTime")) {
            double d11 = jSONObject.getDouble("preloadTime");
            if (Math.abs(d11 - this.f36605f) > 1.0E-7d) {
                this.f36605f = d11;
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
            long[] jArr2 = this.f36606g;
            if (jArr2 == null || jArr2.length != length) {
                z12 = true;
                break;
            }
            for (int i12 = 0; i12 < length; i12++) {
                if (this.f36606g[i12] != jArr[i12]) {
                    z12 = true;
                    break;
                }
            }
        } else {
            jArr = null;
        }
        if (z12) {
            this.f36606g = jArr;
            z10 = true;
        }
        if (!jSONObject.has("customData")) {
            return z10;
        }
        this.f36608j = jSONObject.getJSONObject("customData");
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public final JSONObject m14249b0() {
        JSONObject jSONObject = new JSONObject();
        try {
            MediaInfo mediaInfo = this.f36600a;
            if (mediaInfo != null) {
                jSONObject.put("media", mediaInfo.m20339b0());
            }
            int i10 = this.f36601b;
            if (i10 != 0) {
                jSONObject.put(PlayerConstants.KEY_ITEMID, i10);
            }
            jSONObject.put("autoplay", this.f36602c);
            if (!Double.isNaN(this.f36603d)) {
                jSONObject.put("startTime", this.f36603d);
            }
            double d10 = this.f36604e;
            if (d10 != Double.POSITIVE_INFINITY) {
                jSONObject.put(CarPlaybackEvent.KEY_PLAYBACK_DURATION, d10);
            }
            jSONObject.put("preloadTime", this.f36605f);
            if (this.f36606g != null) {
                JSONArray jSONArray = new JSONArray();
                for (long j10 : this.f36606g) {
                    jSONArray.put(j10);
                }
                jSONObject.put("activeTrackIds", jSONArray);
            }
            JSONObject jSONObject2 = this.f36608j;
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
        if (!(obj instanceof C10004n)) {
            return false;
        }
        C10004n c10004n = (C10004n) obj;
        JSONObject jSONObject = this.f36608j;
        boolean z10 = jSONObject == null;
        JSONObject jSONObject2 = c10004n.f36608j;
        if (z10 != (jSONObject2 == null)) {
            return false;
        }
        return (jSONObject == null || jSONObject2 == null || C23190d.m29489a(jSONObject, jSONObject2)) && C18731a.m24853d(this.f36600a, c10004n.f36600a) && this.f36601b == c10004n.f36601b && this.f36602c == c10004n.f36602c && ((Double.isNaN(this.f36603d) && Double.isNaN(c10004n.f36603d)) || this.f36603d == c10004n.f36603d) && this.f36604e == c10004n.f36604e && this.f36605f == c10004n.f36605f && Arrays.equals(this.f36606g, c10004n.f36606g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36600a, Integer.valueOf(this.f36601b), Boolean.valueOf(this.f36602c), Double.valueOf(this.f36603d), Double.valueOf(this.f36604e), Double.valueOf(this.f36605f), Integer.valueOf(Arrays.hashCode(this.f36606g)), String.valueOf(this.f36608j)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36608j;
        this.f36607h = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 2, this.f36600a, i10);
        int i11 = this.f36601b;
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(i11);
        boolean z10 = this.f36602c;
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(z10 ? 1 : 0);
        double d10 = this.f36603d;
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeDouble(d10);
        double d11 = this.f36604e;
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeDouble(d11);
        double d12 = this.f36605f;
        C17167h0.m21495w(parcel, 7, 8);
        parcel.writeDouble(d12);
        C17167h0.m21489q(parcel, 8, this.f36606g);
        C17167h0.m21491s(parcel, 9, this.f36607h);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C10004n(JSONObject jSONObject) throws JSONException {
        this(null, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        m14248a0(jSONObject);
    }

    /* JADX INFO: renamed from: be.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final C10004n f36610a;

        public a(MediaInfo mediaInfo) throws IllegalArgumentException {
            C10004n c10004n = new C10004n(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
            if (mediaInfo == null) {
                throw new IllegalArgumentException("media cannot be null.");
            }
            this.f36610a = c10004n;
        }

        /* JADX INFO: renamed from: a */
        public final C10004n m14250a() {
            C10004n c10004n = this.f36610a;
            if (c10004n.f36600a == null) {
                throw new IllegalArgumentException("media cannot be null.");
            }
            if (!Double.isNaN(c10004n.f36603d) && c10004n.f36603d < 0.0d) {
                throw new IllegalArgumentException("startTime cannot be negative or NaN.");
            }
            if (Double.isNaN(c10004n.f36604e)) {
                throw new IllegalArgumentException("playbackDuration cannot be NaN.");
            }
            if (Double.isNaN(c10004n.f36605f) || c10004n.f36605f < 0.0d) {
                throw new IllegalArgumentException("preloadTime cannot be negative or Nan.");
            }
            return c10004n;
        }

        public a(JSONObject jSONObject) throws JSONException {
            this.f36610a = new C10004n(jSONObject);
        }
    }
}
