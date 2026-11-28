package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25860P extends AbstractC21206a {
    public static final Parcelable.Creator<C25860P> CREATOR = new C25861Q();

    /* JADX INFO: renamed from: a */
    public final String f89401a;

    public C25860P(String str) {
        this.f89401a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25860P) {
            return C20854l.m27418a(this.f89401a, ((C25860P) obj).f89401a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89401a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f89401a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
