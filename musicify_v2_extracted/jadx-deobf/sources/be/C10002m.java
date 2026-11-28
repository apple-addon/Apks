package be;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.Pattern;
import ne.C20854l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p088E0.C0938x;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10002m extends AbstractC21206a {
    public static final Parcelable.Creator<C10002m> CREATOR = new C9977Z();

    /* JADX INFO: renamed from: a */
    public String f36588a;

    /* JADX INFO: renamed from: b */
    public String f36589b;

    /* JADX INFO: renamed from: c */
    public int f36590c;

    /* JADX INFO: renamed from: d */
    public String f36591d;

    /* JADX INFO: renamed from: e */
    public C10000l f36592e;

    /* JADX INFO: renamed from: f */
    public int f36593f;

    /* JADX INFO: renamed from: g */
    public ArrayList f36594g;

    /* JADX INFO: renamed from: h */
    public int f36595h;

    /* JADX INFO: renamed from: j */
    public long f36596j;

    /* JADX INFO: renamed from: k */
    public boolean f36597k;

    public C10002m() {
        throw null;
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m14245a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f36588a)) {
                jSONObject.put("id", this.f36588a);
            }
            if (!TextUtils.isEmpty(this.f36589b)) {
                jSONObject.put("entity", this.f36589b);
            }
            switch (this.f36590c) {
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
            if (!TextUtils.isEmpty(this.f36591d)) {
                jSONObject.put("name", this.f36591d);
            }
            C10000l c10000l = this.f36592e;
            if (c10000l != null) {
                jSONObject.put("containerMetadata", c10000l.m14244a0());
            }
            String strM1643q = C0938x.m1643q(Integer.valueOf(this.f36593f));
            if (strM1643q != null) {
                jSONObject.put("repeatMode", strM1643q);
            }
            ArrayList arrayList = this.f36594g;
            if (arrayList != null && !arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f36594g.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((C10004n) it.next()).m14249b0());
                }
                jSONObject.put("items", jSONArray);
            }
            jSONObject.put("startIndex", this.f36595h);
            long j10 = this.f36596j;
            if (j10 != -1) {
                Pattern pattern = C18731a.f60326a;
                jSONObject.put("startTime", j10 / 1000.0d);
            }
            jSONObject.put("shuffle", this.f36597k);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m14246b0() {
        this.f36588a = null;
        this.f36589b = null;
        this.f36590c = 0;
        this.f36591d = null;
        this.f36593f = 0;
        this.f36594g = null;
        this.f36595h = 0;
        this.f36596j = -1L;
        this.f36597k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10002m)) {
            return false;
        }
        C10002m c10002m = (C10002m) obj;
        return TextUtils.equals(this.f36588a, c10002m.f36588a) && TextUtils.equals(this.f36589b, c10002m.f36589b) && this.f36590c == c10002m.f36590c && TextUtils.equals(this.f36591d, c10002m.f36591d) && C20854l.m27418a(this.f36592e, c10002m.f36592e) && this.f36593f == c10002m.f36593f && C20854l.m27418a(this.f36594g, c10002m.f36594g) && this.f36595h == c10002m.f36595h && this.f36596j == c10002m.f36596j && this.f36597k == c10002m.f36597k;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36588a, this.f36589b, Integer.valueOf(this.f36590c), this.f36591d, this.f36592e, Integer.valueOf(this.f36593f), this.f36594g, Integer.valueOf(this.f36595h), Long.valueOf(this.f36596j), Boolean.valueOf(this.f36597k)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f36588a);
        C17167h0.m21491s(parcel, 3, this.f36589b);
        int i11 = this.f36590c;
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(i11);
        C17167h0.m21491s(parcel, 5, this.f36591d);
        C17167h0.m21490r(parcel, 6, this.f36592e, i10);
        int i12 = this.f36593f;
        C17167h0.m21495w(parcel, 7, 4);
        parcel.writeInt(i12);
        ArrayList arrayList = this.f36594g;
        C17167h0.m21494v(parcel, 8, arrayList == null ? null : Collections.unmodifiableList(arrayList));
        int i13 = this.f36595h;
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(i13);
        long j10 = this.f36596j;
        C17167h0.m21495w(parcel, 10, 8);
        parcel.writeLong(j10);
        boolean z10 = this.f36597k;
        C17167h0.m21495w(parcel, 11, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
