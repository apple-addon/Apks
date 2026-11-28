package p283ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p304oe.a;

/* JADX INFO: renamed from: ne.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5528c extends a {
    public static final Parcelable.Creator<C5528c> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65963b;

    public C5528c(int i10, String str) {
        this.f65962a = i10;
        this.f65963b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5528c)) {
            return false;
        }
        C5528c c5528c = (C5528c) obj;
        return c5528c.f65962a == this.f65962a && C5537l.a(c5528c.f65963b, this.f65963b);
    }

    public final int hashCode() {
        return this.f65962a;
    }

    public final String toString() {
        int i10 = this.f65962a;
        int length = String.valueOf(i10).length();
        String str = this.f65963b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb2.append(i10);
        sb2.append(":");
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f65962a);
        C4609h0.s(parcel, 2, this.f65963b);
        C4609h0.y(parcel, iX);
    }
}
