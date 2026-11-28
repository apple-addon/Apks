package p519ze;

import F9.j;
import J3.C1358q;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p283ne.C5538m;

/* JADX INFO: renamed from: ze.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7090f implements Parcelable {
    public static final Parcelable.Creator<C7090f> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum f87473a;

    /* JADX INFO: renamed from: ze.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Exception {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7090f(InterfaceC7085a interfaceC7085a) {
        C5538m.h(interfaceC7085a);
        this.f87473a = (Enum) interfaceC7085a;
    }

    public static C7090f a(int i10) throws a {
        InterfaceC7085a interfaceC7085a;
        if (i10 != EnumC7100p.LEGACY_RS1.a()) {
            for (EnumC7100p enumC7100p : EnumC7100p.values()) {
                if (enumC7100p.a() == i10) {
                    interfaceC7085a = enumC7100p;
                }
            }
            for (EnumC7091g enumC7091g : EnumC7091g.values()) {
                if (enumC7091g.a() == i10) {
                    interfaceC7085a = enumC7091g;
                }
            }
            throw new a(C1358q.d(i10, "Algorithm with COSE value ", " not supported"));
        }
        interfaceC7085a = EnumC7100p.RS1;
        return new C7090f(interfaceC7085a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Enum, ze.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, ze.a] */
    public final boolean equals(Object obj) {
        return (obj instanceof C7090f) && this.f87473a.a() == ((C7090f) obj).f87473a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f87473a});
    }

    public final String toString() {
        return j.c("COSEAlgorithmIdentifier{algorithm=", String.valueOf(this.f87473a), "}");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Enum, ze.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f87473a.a());
    }
}
