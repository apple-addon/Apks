package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25847C extends AbstractC21206a {
    public static final Parcelable.Creator<C25847C> CREATOR = new C25848D();

    /* JADX INFO: renamed from: a */
    public final String f89394a;

    public C25847C(String str) {
        C20856m.m27427h(str);
        this.f89394a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C25847C) {
            return this.f89394a.equals(((C25847C) obj).f89394a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89394a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 1, this.f89394a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
