package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import org.json.JSONObject;
import p146ge.C4993b;
import p283ne.C5537l;
import p304oe.a;
import p384se.d;

/* JADX INFO: renamed from: be.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3121j extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaInfo f36007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3124m f36008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f36009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f36011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f36012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f36013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JSONObject f36014h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f36015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f36016k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f36017x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long f36018y;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C4993b f36006H = new C4993b("MediaLoadRequestData", null);
    public static final Parcelable.Creator<C3121j> CREATOR = new W();

    public C3121j(MediaInfo mediaInfo, C3124m c3124m, Boolean bool, long j10, double d10, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j11) {
        this.f36007a = mediaInfo;
        this.f36008b = c3124m;
        this.f36009c = bool;
        this.f36010d = j10;
        this.f36011e = d10;
        this.f36012f = jArr;
        this.f36014h = jSONObject;
        this.f36015j = str;
        this.f36016k = str2;
        this.l = str3;
        this.f36017x = str4;
        this.f36018y = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3121j)) {
            return false;
        }
        C3121j c3121j = (C3121j) obj;
        return d.a(this.f36014h, c3121j.f36014h) && C5537l.a(this.f36007a, c3121j.f36007a) && C5537l.a(this.f36008b, c3121j.f36008b) && C5537l.a(this.f36009c, c3121j.f36009c) && this.f36010d == c3121j.f36010d && this.f36011e == c3121j.f36011e && Arrays.equals(this.f36012f, c3121j.f36012f) && C5537l.a(this.f36015j, c3121j.f36015j) && C5537l.a(this.f36016k, c3121j.f36016k) && C5537l.a(this.l, c3121j.l) && C5537l.a(this.f36017x, c3121j.f36017x) && this.f36018y == c3121j.f36018y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36007a, this.f36008b, this.f36009c, Long.valueOf(this.f36010d), Double.valueOf(this.f36011e), this.f36012f, String.valueOf(this.f36014h), this.f36015j, this.f36016k, this.l, this.f36017x, Long.valueOf(this.f36018y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36014h;
        this.f36013g = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 2, this.f36007a, i10);
        C4609h0.r(parcel, 3, this.f36008b, i10);
        C4609h0.j(parcel, 4, this.f36009c);
        C4609h0.w(parcel, 5, 8);
        parcel.writeLong(this.f36010d);
        C4609h0.w(parcel, 6, 8);
        parcel.writeDouble(this.f36011e);
        C4609h0.q(parcel, 7, this.f36012f);
        C4609h0.s(parcel, 8, this.f36013g);
        C4609h0.s(parcel, 9, this.f36015j);
        C4609h0.s(parcel, 10, this.f36016k);
        C4609h0.s(parcel, 11, this.l);
        C4609h0.s(parcel, 12, this.f36017x);
        C4609h0.w(parcel, 13, 8);
        parcel.writeLong(this.f36018y);
        C4609h0.y(parcel, iX);
    }
}
