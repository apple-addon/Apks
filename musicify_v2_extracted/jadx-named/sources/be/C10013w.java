package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10013w extends AbstractC21206a {
    public static final Parcelable.Creator<C10013w> CREATOR = new C10014x();

    /* JADX INFO: renamed from: a */
    public final float f36659a;

    /* JADX INFO: renamed from: b */
    public final float f36660b;

    /* JADX INFO: renamed from: c */
    public final float f36661c;

    public C10013w(float f10, float f11, float f12) {
        this.f36659a = f10;
        this.f36660b = f11;
        this.f36661c = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10013w)) {
            return false;
        }
        C10013w c10013w = (C10013w) obj;
        return this.f36659a == c10013w.f36659a && this.f36660b == c10013w.f36660b && this.f36661c == c10013w.f36661c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f36659a), Float.valueOf(this.f36660b), Float.valueOf(this.f36661c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeFloat(this.f36659a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeFloat(this.f36660b);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeFloat(this.f36661c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
