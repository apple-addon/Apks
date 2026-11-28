package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import be.C9985d0;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p799oe.AbstractC21206a;
import se.C23190d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaTrack extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaTrack> CREATOR = new C9985d0();

    /* JADX INFO: renamed from: a */
    public final long f54224a;

    /* JADX INFO: renamed from: b */
    public final int f54225b;

    /* JADX INFO: renamed from: c */
    public final String f54226c;

    /* JADX INFO: renamed from: d */
    public final String f54227d;

    /* JADX INFO: renamed from: e */
    public final String f54228e;

    /* JADX INFO: renamed from: f */
    public final String f54229f;

    /* JADX INFO: renamed from: g */
    public final int f54230g;

    /* JADX INFO: renamed from: h */
    public final AbstractCollection f54231h;

    /* JADX INFO: renamed from: j */
    public String f54232j;

    /* JADX INFO: renamed from: k */
    public final JSONObject f54233k;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaTrack(long j10, int i10, String str, String str2, String str3, String str4, int i11, List list, JSONObject jSONObject) {
        this.f54224a = j10;
        this.f54225b = i10;
        this.f54226c = str;
        this.f54227d = str2;
        this.f54228e = str3;
        this.f54229f = str4;
        this.f54230g = i11;
        this.f54231h = (AbstractCollection) list;
        this.f54233k = jSONObject;
    }

    /* JADX INFO: renamed from: a0 */
    public final JSONObject m20340a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackId", this.f54224a);
            int i10 = this.f54225b;
            if (i10 == 1) {
                jSONObject.put("type", "TEXT");
            } else if (i10 == 2) {
                jSONObject.put("type", "AUDIO");
            } else if (i10 == 3) {
                jSONObject.put("type", "VIDEO");
            }
            String str = this.f54226c;
            if (str != null) {
                jSONObject.put("trackContentId", str);
            }
            String str2 = this.f54227d;
            if (str2 != null) {
                jSONObject.put("trackContentType", str2);
            }
            String str3 = this.f54228e;
            if (str3 != null) {
                jSONObject.put("name", str3);
            }
            String str4 = this.f54229f;
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("language", str4);
            }
            int i11 = this.f54230g;
            if (i11 == 1) {
                jSONObject.put("subtype", "SUBTITLES");
            } else if (i11 == 2) {
                jSONObject.put("subtype", "CAPTIONS");
            } else if (i11 == 3) {
                jSONObject.put("subtype", "DESCRIPTIONS");
            } else if (i11 == 4) {
                jSONObject.put("subtype", "CHAPTERS");
            } else if (i11 == 5) {
                jSONObject.put("subtype", "METADATA");
            }
            AbstractCollection abstractCollection = this.f54231h;
            if (abstractCollection != null) {
                jSONObject.put("roles", new JSONArray((Collection) abstractCollection));
            }
            JSONObject jSONObject2 = this.f54233k;
            if (jSONObject2 != null) {
                jSONObject.put("customData", jSONObject2);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaTrack) {
                MediaTrack mediaTrack = (MediaTrack) obj;
                JSONObject jSONObject = this.f54233k;
                boolean z10 = jSONObject == null;
                JSONObject jSONObject2 = mediaTrack.f54233k;
                if (z10 == (jSONObject2 == null) && ((jSONObject == null || jSONObject2 == null || C23190d.m29489a(jSONObject, jSONObject2)) && this.f54224a == mediaTrack.f54224a && this.f54225b == mediaTrack.f54225b && C18731a.m24853d(this.f54226c, mediaTrack.f54226c) && C18731a.m24853d(this.f54227d, mediaTrack.f54227d) && C18731a.m24853d(this.f54228e, mediaTrack.f54228e) && C18731a.m24853d(this.f54229f, mediaTrack.f54229f) && this.f54230g == mediaTrack.f54230g && C18731a.m24853d(this.f54231h, mediaTrack.f54231h))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Long lValueOf = Long.valueOf(this.f54224a);
        Integer numValueOf = Integer.valueOf(this.f54225b);
        Integer numValueOf2 = Integer.valueOf(this.f54230g);
        String strValueOf = String.valueOf(this.f54233k);
        return Arrays.hashCode(new Object[]{lValueOf, numValueOf, this.f54226c, this.f54227d, this.f54228e, this.f54229f, numValueOf2, this.f54231h, strValueOf});
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.AbstractCollection, java.util.List] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f54233k;
        this.f54232j = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 8);
        parcel.writeLong(this.f54224a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f54225b);
        C17167h0.m21491s(parcel, 4, this.f54226c);
        C17167h0.m21491s(parcel, 5, this.f54227d);
        C17167h0.m21491s(parcel, 6, this.f54228e);
        C17167h0.m21491s(parcel, 7, this.f54229f);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f54230g);
        C17167h0.m21492t(parcel, 9, this.f54231h);
        C17167h0.m21491s(parcel, 10, this.f54232j);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
