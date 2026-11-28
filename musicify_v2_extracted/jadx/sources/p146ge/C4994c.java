package p146ge;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p304oe.a;

/* JADX INFO: renamed from: ge.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4994c extends a {
    public static final Parcelable.Creator<C4994c> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58773a;

    public C4994c() {
        this.f58773a = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4994c) {
            return C4992a.d(this.f58773a, ((C4994c) obj).f58773a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f58773a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f58773a);
        C4609h0.y(parcel, iX);
    }

    public C4994c(String str) {
        this.f58773a = str;
    }
}
