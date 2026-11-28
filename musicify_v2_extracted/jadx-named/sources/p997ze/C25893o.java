package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.library3.librarypin.C13012j;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p150H.C1787a;
import p195J3.C2446B;
import p206Je.AbstractC2876K;
import p206Je.C2875J;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25893o extends AbstractC21206a {
    public static final Parcelable.Creator<C25893o> CREATOR = new C25858N();

    /* JADX INFO: renamed from: a */
    public final C2875J f89448a;

    /* JADX INFO: renamed from: b */
    public final String f89449b;

    /* JADX INFO: renamed from: c */
    public final String f89450c;

    /* JADX INFO: renamed from: d */
    public final String f89451d;

    public C25893o(String str, String str2, String str3, byte[] bArr) {
        C20856m.m27427h(bArr);
        this.f89448a = AbstractC2876K.m4724s(bArr.length, bArr);
        C20856m.m27427h(str);
        this.f89449b = str;
        this.f89450c = str2;
        C20856m.m27427h(str3);
        this.f89451d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25893o)) {
            return false;
        }
        C25893o c25893o = (C25893o) obj;
        return C20854l.m27418a(this.f89448a, c25893o.f89448a) && C20854l.m27418a(this.f89449b, c25893o.f89449b) && C20854l.m27418a(this.f89450c, c25893o.f89450c) && C20854l.m27418a(this.f89451d, c25893o.f89451d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f89448a, this.f89449b, this.f89450c, this.f89451d});
    }

    public final String toString() {
        StringBuilder sbM3022h = C1787a.m3022h("PublicKeyCredentialUserEntity{\n id=", C13012j.m16720e(this.f89448a.m4725u()), ", \n name='");
        sbM3022h.append(this.f89449b);
        sbM3022h.append("', \n icon='");
        sbM3022h.append(this.f89450c);
        sbM3022h.append("', \n displayName='");
        return C2446B.m3847a(sbM3022h, this.f89451d, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21484l(parcel, 2, this.f89448a.m4725u());
        C17167h0.m21491s(parcel, 3, this.f89449b);
        C17167h0.m21491s(parcel, 4, this.f89450c);
        C17167h0.m21491s(parcel, 5, this.f89451d);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
