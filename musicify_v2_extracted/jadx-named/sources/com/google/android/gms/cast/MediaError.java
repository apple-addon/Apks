package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import be.C9971T;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import org.json.JSONObject;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaError extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaError> CREATOR = new C9971T();

    /* JADX INFO: renamed from: a */
    public final String f54194a;

    /* JADX INFO: renamed from: b */
    public final long f54195b;

    /* JADX INFO: renamed from: c */
    public final Integer f54196c;

    /* JADX INFO: renamed from: d */
    public final String f54197d;

    /* JADX INFO: renamed from: e */
    public String f54198e;

    /* JADX INFO: renamed from: f */
    public final JSONObject f54199f;

    public MediaError(String str, long j10, Integer num, String str2, JSONObject jSONObject) {
        this.f54194a = str;
        this.f54195b = j10;
        this.f54196c = num;
        this.f54197d = str2;
        this.f54199f = jSONObject;
    }

    /* JADX INFO: renamed from: a0 */
    public static MediaError m20337a0(JSONObject jSONObject) {
        return new MediaError(jSONObject.optString("type", "ERROR"), jSONObject.optLong("requestId"), jSONObject.has("detailedErrorCode") ? Integer.valueOf(jSONObject.optInt("detailedErrorCode")) : null, C18731a.m24851b(jSONObject, "reason"), jSONObject.has("customData") ? jSONObject.optJSONObject("customData") : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f54199f;
        this.f54198e = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f54194a);
        C17167h0.m21495w(parcel, 3, 8);
        parcel.writeLong(this.f54195b);
        C17167h0.m21488p(parcel, 4, this.f54196c);
        C17167h0.m21491s(parcel, 5, this.f54197d);
        C17167h0.m21491s(parcel, 6, this.f54198e);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
