package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.librarypin.C13012j;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p006A6.C0087m;
import p195J3.C2446B;
import p206Je.AbstractC2876K;
import p206Je.AbstractC2908s;
import p206Je.C2875J;
import p206Je.C2877L;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25889k extends AbstractC21206a {
    public static final Parcelable.Creator<C25889k> CREATOR;

    /* JADX INFO: renamed from: a */
    public final EnumC25892n f89440a;

    /* JADX INFO: renamed from: b */
    public final C2875J f89441b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f89442c;

    static {
        AbstractC2908s.m4744q(2, C2877L.f9453a, C2877L.f9454b);
        CREATOR = new C25854J();
    }

    public C25889k() {
        throw null;
    }

    public C25889k(String str, byte[] bArr, ArrayList arrayList) {
        C2875J c2875j = AbstractC2876K.f9451b;
        C2875J c2875jM4724s = AbstractC2876K.m4724s(bArr.length, bArr);
        C20856m.m27427h(str);
        try {
            this.f89440a = EnumC25892n.m32251a(str);
            this.f89441b = c2875jM4724s;
            this.f89442c = arrayList;
        } catch (EnumC25892n.a e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25889k)) {
            return false;
        }
        C25889k c25889k = (C25889k) obj;
        if (!this.f89440a.equals(c25889k.f89440a) || !C20854l.m27418a(this.f89441b, c25889k.f89441b)) {
            return false;
        }
        ArrayList arrayList = this.f89442c;
        ArrayList arrayList2 = c25889k.f89442c;
        if (arrayList == null && arrayList2 == null) {
            return true;
        }
        return arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89440a, this.f89441b, this.f89442c});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f89440a);
        String strM16720e = C13012j.m16720e(this.f89441b.m4725u());
        return C2446B.m3847a(C0087m.m226b("PublicKeyCredentialDescriptor{\n type=", strValueOf, ", \n id=", strM16720e, ", \n transports="), String.valueOf(this.f89442c), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f89440a.toString());
        C17167h0.m21484l(parcel, 3, this.f89441b.m4725u());
        C17167h0.m21494v(parcel, 4, this.f89442c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
