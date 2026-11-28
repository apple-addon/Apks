package p038be;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: renamed from: be.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3133w extends a {
    public static final Parcelable.Creator<C3133w> CREATOR = new C3134x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f36098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f36099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f36100c;

    public C3133w(float f10, float f11, float f12) {
        this.f36098a = f10;
        this.f36099b = f11;
        this.f36100c = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3133w)) {
            return false;
        }
        C3133w c3133w = (C3133w) obj;
        return this.f36098a == c3133w.f36098a && this.f36099b == c3133w.f36099b && this.f36100c == c3133w.f36100c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f36098a), Float.valueOf(this.f36099b), Float.valueOf(this.f36100c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 2, 4);
        parcel.writeFloat(this.f36098a);
        C4609h0.w(parcel, 3, 4);
        parcel.writeFloat(this.f36099b);
        C4609h0.w(parcel, 4, 4);
        parcel.writeFloat(this.f36100c);
        C4609h0.y(parcel, iX);
    }
}
