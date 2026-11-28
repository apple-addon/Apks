package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p195J3.C2446B;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25891m extends AbstractC21206a {
    public static final Parcelable.Creator<C25891m> CREATOR = new C25856L();

    /* JADX INFO: renamed from: a */
    public final String f89445a;

    /* JADX INFO: renamed from: b */
    public final String f89446b;

    /* JADX INFO: renamed from: c */
    public final String f89447c;

    public C25891m(String str, String str2, String str3) {
        C20856m.m27427h(str);
        this.f89445a = str;
        C20856m.m27427h(str2);
        this.f89446b = str2;
        this.f89447c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25891m)) {
            return false;
        }
        C25891m c25891m = (C25891m) obj;
        return C20854l.m27418a(this.f89445a, c25891m.f89445a) && C20854l.m27418a(this.f89446b, c25891m.f89446b) && C20854l.m27418a(this.f89447c, c25891m.f89447c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89445a, this.f89446b, this.f89447c});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PublicKeyCredentialRpEntity{\n id='");
        sb2.append(this.f89445a);
        sb2.append("', \n name='");
        sb2.append(this.f89446b);
        sb2.append("', \n icon='");
        return C2446B.m3847a(sb2, this.f89447c, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f89445a);
        C17167h0.m21491s(parcel, 3, this.f89446b);
        C17167h0.m21491s(parcel, 4, this.f89447c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
