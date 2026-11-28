package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import p150H.C1787a;
import p195J3.C2446B;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25878e extends AbstractC21206a {
    public static final Parcelable.Creator<C25878e> CREATOR = new C25869Z();

    /* JADX INFO: renamed from: a */
    public final EnumC25872b f89419a;

    /* JADX INFO: renamed from: b */
    public final Boolean f89420b;

    /* JADX INFO: renamed from: c */
    public final EnumC25899u f89421c;

    /* JADX INFO: renamed from: d */
    public final EnumC25896r f89422d;

    public C25878e(String str, Boolean bool, String str2, String str3) {
        EnumC25872b enumC25872bM32246a;
        EnumC25896r enumC25896rM32252a = null;
        if (str == null) {
            enumC25872bM32246a = null;
        } else {
            try {
                enumC25872bM32246a = EnumC25872b.m32246a(str);
            } catch (C25867X | EnumC25872b.a | EnumC25896r.a e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        this.f89419a = enumC25872bM32246a;
        this.f89420b = bool;
        this.f89421c = str2 == null ? null : EnumC25899u.m32254a(str2);
        if (str3 != null) {
            enumC25896rM32252a = EnumC25896r.m32252a(str3);
        }
        this.f89422d = enumC25896rM32252a;
    }

    /* JADX INFO: renamed from: a0 */
    public final EnumC25896r m32248a0() {
        EnumC25896r enumC25896r = this.f89422d;
        if (enumC25896r == null) {
            enumC25896r = null;
            Boolean bool = this.f89420b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return EnumC25896r.RESIDENT_KEY_REQUIRED;
                }
                return null;
            }
        }
        return enumC25896r;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25878e)) {
            return false;
        }
        C25878e c25878e = (C25878e) obj;
        return C20854l.m27418a(this.f89419a, c25878e.f89419a) && C20854l.m27418a(this.f89420b, c25878e.f89420b) && C20854l.m27418a(this.f89421c, c25878e.f89421c) && C20854l.m27418a(m32248a0(), c25878e.m32248a0());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89419a, this.f89420b, this.f89421c, m32248a0()});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f89419a);
        String strValueOf2 = String.valueOf(this.f89421c);
        String strValueOf3 = String.valueOf(this.f89422d);
        StringBuilder sbM3022h = C1787a.m3022h("AuthenticatorSelectionCriteria{\n attachment=", strValueOf, ", \n requireResidentKey=");
        sbM3022h.append(this.f89420b);
        sbM3022h.append(", \n requireUserVerification=");
        sbM3022h.append(strValueOf2);
        sbM3022h.append(", \n residentKeyRequirement=");
        return C2446B.m3847a(sbM3022h, strValueOf3, "\n }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        EnumC25872b enumC25872b = this.f89419a;
        C17167h0.m21491s(parcel, 2, enumC25872b == null ? null : enumC25872b.toString());
        C17167h0.m21482j(parcel, 3, this.f89420b);
        EnumC25899u enumC25899u = this.f89421c;
        C17167h0.m21491s(parcel, 4, enumC25899u == null ? null : enumC25899u.toString());
        EnumC25896r enumC25896rM32248a0 = m32248a0();
        C17167h0.m21491s(parcel, 5, enumC25896rM32248a0 != null ? enumC25896rM32248a0.toString() : null);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
