package p997ze;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p206Je.AbstractC2876K;
import p206Je.C2875J;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ze.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25873b0 extends AbstractC21206a {
    public static final Parcelable.Creator<C25873b0> CREATOR = new C25875c0();

    /* JADX INFO: renamed from: a */
    public final long f89402a;

    /* JADX INFO: renamed from: b */
    public final C2875J f89403b;

    /* JADX INFO: renamed from: c */
    public final C2875J f89404c;

    /* JADX INFO: renamed from: d */
    public final C2875J f89405d;

    public C25873b0(long j10, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        C20856m.m27427h(bArr);
        C2875J c2875jM4724s = AbstractC2876K.m4724s(bArr.length, bArr);
        C20856m.m27427h(bArr2);
        C2875J c2875jM4724s2 = AbstractC2876K.m4724s(bArr2.length, bArr2);
        C20856m.m27427h(bArr3);
        C2875J c2875jM4724s3 = AbstractC2876K.m4724s(bArr3.length, bArr3);
        this.f89402a = j10;
        this.f89403b = c2875jM4724s;
        this.f89404c = c2875jM4724s2;
        this.f89405d = c2875jM4724s3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C25873b0)) {
            return false;
        }
        C25873b0 c25873b0 = (C25873b0) obj;
        return this.f89402a == c25873b0.f89402a && C20854l.m27418a(this.f89403b, c25873b0.f89403b) && C20854l.m27418a(this.f89404c, c25873b0.f89404c) && C20854l.m27418a(this.f89405d, c25873b0.f89405d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f89402a), this.f89403b, this.f89404c, this.f89405d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 8);
        parcel.writeLong(this.f89402a);
        C17167h0.m21484l(parcel, 2, this.f89403b.m4725u());
        C17167h0.m21484l(parcel, 3, this.f89404c.m4725u());
        C17167h0.m21484l(parcel, 4, this.f89405d.m4725u());
        C17167h0.m21497y(parcel, iM21496x);
    }
}
