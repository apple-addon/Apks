package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import org.json.JSONObject;
import p799oe.AbstractC21206a;
import se.C23190d;

/* JADX INFO: renamed from: be.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10007q extends AbstractC21206a {
    public static final Parcelable.Creator<C10007q> CREATOR = new C9989f0();

    /* JADX INFO: renamed from: a */
    public final C9996j f36637a;

    /* JADX INFO: renamed from: b */
    public String f36638b;

    /* JADX INFO: renamed from: c */
    public final JSONObject f36639c;

    public C10007q(C9996j c9996j, JSONObject jSONObject) {
        this.f36637a = c9996j;
        this.f36639c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10007q)) {
            return false;
        }
        C10007q c10007q = (C10007q) obj;
        if (C23190d.m29489a(this.f36639c, c10007q.f36639c)) {
            return C20854l.m27418a(this.f36637a, c10007q.f36637a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36637a, String.valueOf(this.f36639c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.f36639c;
        this.f36638b = jSONObject == null ? null : jSONObject.toString();
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 2, this.f36637a, i10);
        C17167h0.m21491s(parcel, 3, this.f36638b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
