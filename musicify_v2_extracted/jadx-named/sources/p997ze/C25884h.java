package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20856m;
import p195J3.C2446B;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25884h extends AbstractC21206a {
    public static final Parcelable.Creator<C25884h> CREATOR = new C25885h0();

    /* JADX INFO: renamed from: a */
    public final String f89424a;

    public C25884h(String str) {
        C20856m.m27427h(str);
        this.f89424a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25884h) {
            return this.f89424a.equals(((C25884h) obj).f89424a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89424a});
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("FidoAppIdExtension{appid='"), this.f89424a, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f89424a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
