package be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ge.C18732b;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: be.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10010t extends AbstractC21206a {

    /* JADX INFO: renamed from: a */
    public final int f36656a;

    /* JADX INFO: renamed from: b */
    public final int f36657b;

    /* JADX INFO: renamed from: c */
    public final int f36658c;

    /* JADX INFO: renamed from: d */
    public static final C18732b f36655d = new C18732b("VideoInfo", null);
    public static final Parcelable.Creator<C10010t> CREATOR = new C9995i0();

    public C10010t(int i10, int i11, int i12) {
        this.f36656a = i10;
        this.f36657b = i11;
        this.f36658c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10010t)) {
            return false;
        }
        C10010t c10010t = (C10010t) obj;
        return this.f36657b == c10010t.f36657b && this.f36656a == c10010t.f36656a && this.f36658c == c10010t.f36658c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f36657b), Integer.valueOf(this.f36656a), Integer.valueOf(this.f36658c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f36656a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f36657b);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f36658c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
