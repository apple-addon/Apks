package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import org.json.JSONObject;
import p283ne.C5537l;
import p304oe.a;
import p384se.d;

/* JADX INFO: renamed from: be.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3128q extends a {
    public static final Parcelable.Creator<C3128q> CREATOR = new f0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3121j f36077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f36078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f36079c;

    public C3128q(C3121j c3121j, JSONObject jSONObject) {
        this.f36077a = c3121j;
        this.f36079c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3128q)) {
            return false;
        }
        C3128q c3128q = (C3128q) obj;
        if (d.a(this.f36079c, c3128q.f36079c)) {
            return C5537l.a(this.f36077a, c3128q.f36077a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36077a, String.valueOf(this.f36079c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36079c;
        this.f36078b = jSONObject == null ? null : jSONObject.toString();
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 2, this.f36077a, i10);
        C4609h0.s(parcel, 3, this.f36078b);
        C4609h0.y(parcel, iX);
    }
}
