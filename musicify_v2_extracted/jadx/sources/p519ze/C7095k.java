package p519ze;

import A6.m;
import J3.B;
import Je.AbstractC1515s;
import Je.J;
import Je.K;
import Je.L;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.librarypin.j;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: renamed from: ze.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7095k extends a {
    public static final Parcelable.Creator<C7095k> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC7098n f87489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f87490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f87491c;

    static {
        AbstractC1515s.q(2, L.f9341a, L.f9342b);
        CREATOR = new J();
    }

    public C7095k() {
        throw null;
    }

    public C7095k(String str, byte[] bArr, ArrayList arrayList) {
        J j10 = K.f9339b;
        J jS = K.s(bArr.length, bArr);
        C5538m.h(str);
        try {
            this.f87489a = EnumC7098n.a(str);
            this.f87490b = jS;
            this.f87491c = arrayList;
        } catch (EnumC7098n.a e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7095k)) {
            return false;
        }
        C7095k c7095k = (C7095k) obj;
        if (!this.f87489a.equals(c7095k.f87489a) || !C5537l.a(this.f87490b, c7095k.f87490b)) {
            return false;
        }
        ArrayList arrayList = this.f87491c;
        ArrayList arrayList2 = c7095k.f87491c;
        if (arrayList == null && arrayList2 == null) {
            return true;
        }
        return arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87489a, this.f87490b, this.f87491c});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f87489a);
        String strE = j.e(this.f87490b.u());
        return B.a(m.b("PublicKeyCredentialDescriptor{\n type=", strValueOf, ", \n id=", strE, ", \n transports="), String.valueOf(this.f87491c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f87489a.toString());
        C4609h0.l(parcel, 3, this.f87490b.u());
        C4609h0.v(parcel, 4, this.f87491c);
        C4609h0.y(parcel, iX);
    }
}
