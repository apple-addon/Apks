package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20856m;
import p195J3.C2505j;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25890l extends AbstractC21206a {
    public static final Parcelable.Creator<C25890l> CREATOR = new C25855K();

    /* JADX INFO: renamed from: a */
    public final EnumC25892n f89443a;

    /* JADX INFO: renamed from: b */
    public final C25880f f89444b;

    public C25890l(String str, int i10) {
        C20856m.m27427h(str);
        try {
            this.f89443a = EnumC25892n.m32251a(str);
            try {
                this.f89444b = C25880f.m32249a(i10);
            } catch (C25880f.a e10) {
                throw new IllegalArgumentException(e10);
            }
        } catch (EnumC25892n.a e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25890l)) {
            return false;
        }
        C25890l c25890l = (C25890l) obj;
        return this.f89443a.equals(c25890l.f89443a) && this.f89444b.equals(c25890l.f89444b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89443a, this.f89444b});
    }

    public final String toString() {
        return C2505j.m3999e("PublicKeyCredentialParameters{\n type=", String.valueOf(this.f89443a), ", \n algorithm=", String.valueOf(this.f89444b), "\n }");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ze.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f89443a.toString());
        C17167h0.m21488p(parcel, 3, Integer.valueOf(this.f89444b.f89423a.mo32245a()));
        C17167h0.m21497y(parcel, iM21496x);
    }
}
