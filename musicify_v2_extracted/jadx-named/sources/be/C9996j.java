package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18732b;
import java.util.Arrays;
import ne.C20854l;
import org.json.JSONObject;
import p799oe.AbstractC21206a;
import se.C23190d;

/* JADX INFO: renamed from: be.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C9996j extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final MediaInfo f36565a;

    /* JADX INFO: renamed from: b */
    public final C10002m f36566b;

    /* JADX INFO: renamed from: c */
    public final Boolean f36567c;

    /* JADX INFO: renamed from: d */
    public final long f36568d;

    /* JADX INFO: renamed from: e */
    public final double f36569e;

    /* JADX INFO: renamed from: f */
    public final long[] f36570f;

    /* JADX INFO: renamed from: g */
    public String f36571g;

    /* JADX INFO: renamed from: h */
    public final JSONObject f36572h;

    /* JADX INFO: renamed from: j */
    public final String f36573j;

    /* JADX INFO: renamed from: k */
    public final String f36574k;

    /* JADX INFO: renamed from: l */
    public final String f36575l;

    /* JADX INFO: renamed from: x */
    public final String f36576x;

    /* JADX INFO: renamed from: y */
    public final long f36577y;

    /* JADX INFO: renamed from: H */
    public static final C18732b f36564H = new C18732b("MediaLoadRequestData", null);
    public static final Parcelable.Creator<C9996j> CREATOR = new C9974W();

    public C9996j(MediaInfo mediaInfo, C10002m c10002m, Boolean bool, long j10, double d10, long[] jArr, JSONObject jSONObject, String str, String str2, String str3, String str4, long j11) {
        this.f36565a = mediaInfo;
        this.f36566b = c10002m;
        this.f36567c = bool;
        this.f36568d = j10;
        this.f36569e = d10;
        this.f36570f = jArr;
        this.f36572h = jSONObject;
        this.f36573j = str;
        this.f36574k = str2;
        this.f36575l = str3;
        this.f36576x = str4;
        this.f36577y = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9996j)) {
            return false;
        }
        C9996j c9996j = (C9996j) obj;
        return C23190d.m29489a(this.f36572h, c9996j.f36572h) && C20854l.m27418a(this.f36565a, c9996j.f36565a) && C20854l.m27418a(this.f36566b, c9996j.f36566b) && C20854l.m27418a(this.f36567c, c9996j.f36567c) && this.f36568d == c9996j.f36568d && this.f36569e == c9996j.f36569e && Arrays.equals(this.f36570f, c9996j.f36570f) && C20854l.m27418a(this.f36573j, c9996j.f36573j) && C20854l.m27418a(this.f36574k, c9996j.f36574k) && C20854l.m27418a(this.f36575l, c9996j.f36575l) && C20854l.m27418a(this.f36576x, c9996j.f36576x) && this.f36577y == c9996j.f36577y;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36565a, this.f36566b, this.f36567c, Long.valueOf(this.f36568d), Double.valueOf(this.f36569e), this.f36570f, String.valueOf(this.f36572h), this.f36573j, this.f36574k, this.f36575l, this.f36576x, Long.valueOf(this.f36577y)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36572h;
        this.f36571g = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 2, this.f36565a, i10);
        C17167h0.m21490r(parcel, 3, this.f36566b, i10);
        C17167h0.m21482j(parcel, 4, this.f36567c);
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeLong(this.f36568d);
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeDouble(this.f36569e);
        C17167h0.m21489q(parcel, 7, this.f36570f);
        C17167h0.m21491s(parcel, 8, this.f36571g);
        C17167h0.m21491s(parcel, 9, this.f36573j);
        C17167h0.m21491s(parcel, 10, this.f36574k);
        C17167h0.m21491s(parcel, 11, this.f36575l);
        C17167h0.m21491s(parcel, 12, this.f36576x);
        C17167h0.m21495w(parcel, 13, 8);
        parcel.writeLong(this.f36577y);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
