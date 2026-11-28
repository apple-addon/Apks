package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7811d extends AbstractC21206a {
    public static final Parcelable.Creator<C7811d> CREATOR = new C7819l();

    /* JADX INFO: renamed from: a */
    public final String f26696a;

    /* JADX INFO: renamed from: b */
    public final String f26697b;

    /* JADX INFO: renamed from: c */
    public final String f26698c;

    /* JADX INFO: renamed from: d */
    public final String f26699d;

    /* JADX INFO: renamed from: e */
    public final boolean f26700e;

    /* JADX INFO: renamed from: f */
    public final int f26701f;

    public C7811d(String str, String str2, String str3, String str4, boolean z10, int i10) {
        C20856m.m27427h(str);
        this.f26696a = str;
        this.f26697b = str2;
        this.f26698c = str3;
        this.f26699d = str4;
        this.f26700e = z10;
        this.f26701f = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7811d)) {
            return false;
        }
        C7811d c7811d = (C7811d) obj;
        return C20854l.m27418a(this.f26696a, c7811d.f26696a) && C20854l.m27418a(this.f26699d, c7811d.f26699d) && C20854l.m27418a(this.f26697b, c7811d.f26697b) && C20854l.m27418a(Boolean.valueOf(this.f26700e), Boolean.valueOf(c7811d.f26700e)) && this.f26701f == c7811d.f26701f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26696a, this.f26697b, this.f26699d, Boolean.valueOf(this.f26700e), Integer.valueOf(this.f26701f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f26696a);
        C17167h0.m21491s(parcel, 2, this.f26697b);
        C17167h0.m21491s(parcel, 3, this.f26698c);
        C17167h0.m21491s(parcel, 4, this.f26699d);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f26700e ? 1 : 0);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f26701f);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
