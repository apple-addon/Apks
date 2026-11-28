package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.d0;
import p146ge.C4992a;
import p304oe.a;
import p384se.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MediaTrack extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaTrack> CREATOR = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f52796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractCollection f52797h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f52798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final JSONObject f52799k;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaTrack(long j10, int i10, String str, String str2, String str3, String str4, int i11, List list, JSONObject jSONObject) {
        this.f52790a = j10;
        this.f52791b = i10;
        this.f52792c = str;
        this.f52793d = str2;
        this.f52794e = str3;
        this.f52795f = str4;
        this.f52796g = i11;
        this.f52797h = (AbstractCollection) list;
        this.f52799k = jSONObject;
    }

    public final JSONObject a0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackId", this.f52790a);
            int i10 = this.f52791b;
            if (i10 == 1) {
                jSONObject.put("type", "TEXT");
            } else if (i10 == 2) {
                jSONObject.put("type", "AUDIO");
            } else if (i10 == 3) {
                jSONObject.put("type", "VIDEO");
            }
            String str = this.f52792c;
            if (str != null) {
                jSONObject.put("trackContentId", str);
            }
            String str2 = this.f52793d;
            if (str2 != null) {
                jSONObject.put("trackContentType", str2);
            }
            String str3 = this.f52794e;
            if (str3 != null) {
                jSONObject.put("name", str3);
            }
            String str4 = this.f52795f;
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("language", str4);
            }
            int i11 = this.f52796g;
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
            AbstractCollection abstractCollection = this.f52797h;
            if (abstractCollection != null) {
                jSONObject.put("roles", new JSONArray((Collection) abstractCollection));
            }
            JSONObject jSONObject2 = this.f52799k;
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
                JSONObject jSONObject = this.f52799k;
                boolean z10 = jSONObject == null;
                JSONObject jSONObject2 = mediaTrack.f52799k;
                if (z10 == (jSONObject2 == null) && ((jSONObject == null || jSONObject2 == null || d.a(jSONObject, jSONObject2)) && this.f52790a == mediaTrack.f52790a && this.f52791b == mediaTrack.f52791b && C4992a.d(this.f52792c, mediaTrack.f52792c) && C4992a.d(this.f52793d, mediaTrack.f52793d) && C4992a.d(this.f52794e, mediaTrack.f52794e) && C4992a.d(this.f52795f, mediaTrack.f52795f) && this.f52796g == mediaTrack.f52796g && C4992a.d(this.f52797h, mediaTrack.f52797h))) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Long lValueOf = Long.valueOf(this.f52790a);
        Integer numValueOf = Integer.valueOf(this.f52791b);
        Integer numValueOf2 = Integer.valueOf(this.f52796g);
        String strValueOf = String.valueOf(this.f52799k);
        return Arrays.hashCode(new Object[]{lValueOf, numValueOf, this.f52792c, this.f52793d, this.f52794e, this.f52795f, numValueOf2, this.f52797h, strValueOf});
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.AbstractCollection, java.util.List] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f52799k;
        this.f52798j = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 8);
        parcel.writeLong(this.f52790a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f52791b);
        C4609h0.s(parcel, 4, this.f52792c);
        C4609h0.s(parcel, 5, this.f52793d);
        C4609h0.s(parcel, 6, this.f52794e);
        C4609h0.s(parcel, 7, this.f52795f);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f52796g);
        C4609h0.t(parcel, 9, this.f52797h);
        C4609h0.s(parcel, 10, this.f52798j);
        C4609h0.y(parcel, iX);
    }
}
