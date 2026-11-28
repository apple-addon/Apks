package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18731a;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10015y extends AbstractC21206a {
    public static final Parcelable.Creator<C10015y> CREATOR = new C10016z();

    /* JADX INFO: renamed from: a */
    public final C10013w f36662a;

    /* JADX INFO: renamed from: b */
    public final C10013w f36663b;

    public C10015y(C10013w c10013w, C10013w c10013w2) {
        this.f36662a = c10013w;
        this.f36663b = c10013w2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10015y)) {
            return false;
        }
        C10015y c10015y = (C10015y) obj;
        return C18731a.m24853d(this.f36662a, c10015y.f36662a) && C18731a.m24853d(this.f36663b, c10015y.f36663b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36662a, this.f36663b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 2, this.f36662a, i10);
        C17167h0.m21490r(parcel, 3, this.f36663b, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
