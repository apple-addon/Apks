package p519ze;

import H.C1151a;
import J3.B;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p304oe.a;

/* JADX INFO: renamed from: ze.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7089e extends a {
    public static final Parcelable.Creator<C7089e> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC7086b f87469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f87470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC7104u f87471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f87472d;

    public C7089e(String str, Boolean bool, String str2, String str3) {
        EnumC7086b enumC7086bA;
        r rVarA = null;
        if (str == null) {
            enumC7086bA = null;
        } else {
            try {
                enumC7086bA = EnumC7086b.a(str);
            } catch (X | EnumC7086b.a | r.a e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f87469a = enumC7086bA;
        this.f87470b = bool;
        this.f87471c = str2 == null ? null : EnumC7104u.a(str2);
        if (str3 != null) {
            rVarA = r.a(str3);
        }
        this.f87472d = rVarA;
    }

    public final r a0() {
        r rVar = this.f87472d;
        if (rVar == null) {
            rVar = null;
            Boolean bool = this.f87470b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return r.RESIDENT_KEY_REQUIRED;
                }
                return null;
            }
        }
        return rVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7089e)) {
            return false;
        }
        C7089e c7089e = (C7089e) obj;
        return C5537l.a(this.f87469a, c7089e.f87469a) && C5537l.a(this.f87470b, c7089e.f87470b) && C5537l.a(this.f87471c, c7089e.f87471c) && C5537l.a(a0(), c7089e.a0());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87469a, this.f87470b, this.f87471c, a0()});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f87469a);
        String strValueOf2 = String.valueOf(this.f87471c);
        String strValueOf3 = String.valueOf(this.f87472d);
        StringBuilder sbH = C1151a.h("AuthenticatorSelectionCriteria{\n attachment=", strValueOf, ", \n requireResidentKey=");
        sbH.append(this.f87470b);
        sbH.append(", \n requireUserVerification=");
        sbH.append(strValueOf2);
        sbH.append(", \n residentKeyRequirement=");
        return B.a(sbH, strValueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        EnumC7086b enumC7086b = this.f87469a;
        C4609h0.s(parcel, 2, enumC7086b == null ? null : enumC7086b.toString());
        C4609h0.j(parcel, 3, this.f87470b);
        EnumC7104u enumC7104u = this.f87471c;
        C4609h0.s(parcel, 4, enumC7104u == null ? null : enumC7104u.toString());
        r rVarA0 = a0();
        C4609h0.s(parcel, 5, rVarA0 != null ? rVarA0.toString() : null);
        C4609h0.y(parcel, iX);
    }
}
