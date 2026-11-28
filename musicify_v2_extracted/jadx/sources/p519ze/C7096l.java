package p519ze;

import J3.C1344j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: renamed from: ze.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7096l extends a {
    public static final Parcelable.Creator<C7096l> CREATOR = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC7098n f87492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C7090f f87493b;

    public C7096l(String str, int i10) {
        C5538m.h(str);
        try {
            this.f87492a = EnumC7098n.a(str);
            try {
                this.f87493b = C7090f.a(i10);
            } catch (C7090f.a e10) {
                throw new IllegalArgumentException(e10);
            }
        } catch (EnumC7098n.a e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7096l)) {
            return false;
        }
        C7096l c7096l = (C7096l) obj;
        return this.f87492a.equals(c7096l.f87492a) && this.f87493b.equals(c7096l.f87493b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87492a, this.f87493b});
    }

    public final String toString() {
        return C1344j.e("PublicKeyCredentialParameters{\n type=", String.valueOf(this.f87492a), ", \n algorithm=", String.valueOf(this.f87493b), "\n }");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ze.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f87492a.toString());
        C4609h0.p(parcel, 3, Integer.valueOf(this.f87493b.f87473a.a()));
        C4609h0.y(parcel, iX);
    }
}
