package p038be;

import E0.x;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p146ge.C4992a;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: be.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3124m extends a {
    public static final Parcelable.Creator<C3124m> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f36029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f36030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f36032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3123l f36033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f36035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36036h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f36037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36038k;

    public C3124m() {
        throw null;
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f36029a)) {
                jSONObject.put("id", this.f36029a);
            }
            if (!TextUtils.isEmpty(this.f36030b)) {
                jSONObject.put("entity", this.f36030b);
            }
            switch (this.f36031c) {
                case 1:
                    jSONObject.put("queueType", "ALBUM");
                    break;
                case 2:
                    jSONObject.put("queueType", "PLAYLIST");
                    break;
                case 3:
                    jSONObject.put("queueType", "AUDIOBOOK");
                    break;
                case 4:
                    jSONObject.put("queueType", "RADIO_STATION");
                    break;
                case 5:
                    jSONObject.put("queueType", "PODCAST_SERIES");
                    break;
                case 6:
                    jSONObject.put("queueType", "TV_SERIES");
                    break;
                case 7:
                    jSONObject.put("queueType", "VIDEO_PLAYLIST");
                    break;
                case 8:
                    jSONObject.put("queueType", "LIVE_TV");
                    break;
                case 9:
                    jSONObject.put("queueType", "MOVIE");
                    break;
            }
            if (!TextUtils.isEmpty(this.f36032d)) {
                jSONObject.put("name", this.f36032d);
            }
            C3123l c3123l = this.f36033e;
            if (c3123l != null) {
                jSONObject.put("containerMetadata", c3123l.a0());
            }
            String strQ = x.q(Integer.valueOf(this.f36034f));
            if (strQ != null) {
                jSONObject.put("repeatMode", strQ);
            }
            ArrayList arrayList = this.f36035g;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f36035g.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C3125n) it.next()).b0());
                }
                jSONObject.put("items", jSONArray);
            }
            jSONObject.put("startIndex", this.f36036h);
            long j10 = this.f36037j;
            if (j10 != -1) {
                Pattern pattern = C4992a.f58768a;
                jSONObject.put("startTime", j10 / 1000.0d);
            }
            jSONObject.put("shuffle", this.f36038k);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final void b0() {
        this.f36029a = null;
        this.f36030b = null;
        this.f36031c = 0;
        this.f36032d = null;
        this.f36034f = 0;
        this.f36035g = null;
        this.f36036h = 0;
        this.f36037j = -1L;
        this.f36038k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3124m)) {
            return false;
        }
        C3124m c3124m = (C3124m) obj;
        return TextUtils.equals(this.f36029a, c3124m.f36029a) && TextUtils.equals(this.f36030b, c3124m.f36030b) && this.f36031c == c3124m.f36031c && TextUtils.equals(this.f36032d, c3124m.f36032d) && C5537l.a(this.f36033e, c3124m.f36033e) && this.f36034f == c3124m.f36034f && C5537l.a(this.f36035g, c3124m.f36035g) && this.f36036h == c3124m.f36036h && this.f36037j == c3124m.f36037j && this.f36038k == c3124m.f36038k;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36029a, this.f36030b, Integer.valueOf(this.f36031c), this.f36032d, this.f36033e, Integer.valueOf(this.f36034f), this.f36035g, Integer.valueOf(this.f36036h), Long.valueOf(this.f36037j), Boolean.valueOf(this.f36038k)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f36029a);
        C4609h0.s(parcel, 3, this.f36030b);
        int i11 = this.f36031c;
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(i11);
        C4609h0.s(parcel, 5, this.f36032d);
        C4609h0.r(parcel, 6, this.f36033e, i10);
        int i12 = this.f36034f;
        C4609h0.w(parcel, 7, 4);
        parcel.writeInt(i12);
        ArrayList arrayList = this.f36035g;
        C4609h0.v(parcel, 8, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        int i13 = this.f36036h;
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(i13);
        long j10 = this.f36037j;
        C4609h0.w(parcel, 10, 8);
        parcel.writeLong(j10);
        boolean z10 = this.f36038k;
        C4609h0.w(parcel, 11, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
