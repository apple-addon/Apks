package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import org.json.JSONObject;
import p038be.T;
import p146ge.C4992a;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaError extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaError> CREATOR = new T();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f52763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f52765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JSONObject f52766f;

    public MediaError(String str, long j10, Integer num, String str2, JSONObject jSONObject) {
        this.f52761a = str;
        this.f52762b = j10;
        this.f52763c = num;
        this.f52764d = str2;
        this.f52766f = jSONObject;
    }

    public static MediaError a0(JSONObject jSONObject) {
        return new MediaError(jSONObject.optString("type", "ERROR"), jSONObject.optLong("requestId"), jSONObject.has("detailedErrorCode") ? Integer.valueOf(jSONObject.optInt("detailedErrorCode")) : null, C4992a.b(jSONObject, "reason"), jSONObject.has("customData") ? jSONObject.optJSONObject("customData") : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f52766f;
        this.f52765e = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f52761a);
        C4609h0.w(parcel, 3, 8);
        parcel.writeLong(this.f52762b);
        C4609h0.p(parcel, 4, this.f52763c);
        C4609h0.s(parcel, 5, this.f52764d);
        C4609h0.s(parcel, 6, this.f52765e);
        C4609h0.y(parcel, iX);
    }
}
