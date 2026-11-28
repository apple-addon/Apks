package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import ne.C20856m;
import p118F9.C1364j;
import p195J3.C2519q;

/* JADX INFO: renamed from: ze.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25880f implements Parcelable {
    public static final Parcelable.Creator<C25880f> CREATOR = new C25871a0();

    /* JADX INFO: renamed from: a */
    public final Enum f89423a;

    /* JADX INFO: renamed from: ze.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C25880f(InterfaceC25870a interfaceC25870a) {
        C20856m.m27427h(interfaceC25870a);
        this.f89423a = (Enum) interfaceC25870a;
    }

    /* JADX INFO: renamed from: a */
    public static C25880f m32249a(int i10) throws a {
        InterfaceC25870a interfaceC25870a;
        if (i10 != EnumC25894p.LEGACY_RS1.mo32245a()) {
            for (EnumC25894p enumC25894p : EnumC25894p.values()) {
                if (enumC25894p.mo32245a() == i10) {
                    interfaceC25870a = enumC25894p;
                }
            }
            for (EnumC25882g enumC25882g : EnumC25882g.values()) {
                if (enumC25882g.mo32245a() == i10) {
                    interfaceC25870a = enumC25882g;
                }
            }
            throw new a(C2519q.m4021d(i10, "Algorithm with COSE value ", " not supported"));
        }
        interfaceC25870a = EnumC25894p.RS1;
        return new C25880f(interfaceC25870a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Enum, ze.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ze.a] */
    public final boolean equals(Object obj) {
        return (obj instanceof C25880f) && this.f89423a.mo32245a() == ((C25880f) obj).f89423a.mo32245a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89423a});
    }

    public final String toString() {
        return C1364j.m2297c("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.f89423a), "}");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Enum, ze.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f89423a.mo32245a());
    }
}
