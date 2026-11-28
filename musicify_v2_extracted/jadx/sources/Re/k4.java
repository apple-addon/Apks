package Re;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.List;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k4 extends p304oe.a {
    public static final Parcelable.Creator<k4> CREATOR = new S3();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f17931H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f17932L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final String f17933M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Boolean f17934Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final long f17935T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final List<String> f17936U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final String f17937V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final String f17938W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final String f17939X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final String f17940Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final boolean f17941Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17942a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final long f17943a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17944b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f17945b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17946c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final String f17947c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17948d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f17949d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17950e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final long f17951e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17952f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final String f17953f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17954g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final String f17955g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17956h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final long f17957h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f17958i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f17959j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f17960k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f17961x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f17962y;

    public k4(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j14, List list, String str8, String str9, String str10, boolean z14, long j15, int i11, String str11, int i12, long j16, String str12, String str13, long j17, int i13) {
        C5538m.e(str);
        this.f17942a = str;
        this.f17944b = TextUtils.isEmpty(str2) ? null : str2;
        this.f17946c = str3;
        this.f17960k = j10;
        this.f17948d = str4;
        this.f17950e = j11;
        this.f17952f = j12;
        this.f17954g = str5;
        this.f17956h = z10;
        this.f17959j = z11;
        this.l = str6;
        this.f17961x = j13;
        this.f17962y = i10;
        this.f17931H = z12;
        this.f17932L = z13;
        this.f17933M = str7;
        this.f17934Q = bool;
        this.f17935T = j14;
        this.f17936U = list;
        this.f17937V = null;
        this.f17938W = str8;
        this.f17939X = str9;
        this.f17940Y = str10;
        this.f17941Z = z14;
        this.f17943a0 = j15;
        this.f17945b0 = i11;
        this.f17947c0 = str11;
        this.f17949d0 = i12;
        this.f17951e0 = j16;
        this.f17953f0 = str12;
        this.f17955g0 = str13;
        this.f17957h0 = j17;
        this.f17958i0 = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f17942a);
        C4609h0.s(parcel, 3, this.f17944b);
        C4609h0.s(parcel, 4, this.f17946c);
        C4609h0.s(parcel, 5, this.f17948d);
        C4609h0.w(parcel, 6, 8);
        parcel.writeLong(this.f17950e);
        C4609h0.w(parcel, 7, 8);
        parcel.writeLong(this.f17952f);
        C4609h0.s(parcel, 8, this.f17954g);
        C4609h0.w(parcel, 9, 4);
        parcel.writeInt(this.f17956h ? 1 : 0);
        C4609h0.w(parcel, 10, 4);
        parcel.writeInt(this.f17959j ? 1 : 0);
        C4609h0.w(parcel, 11, 8);
        parcel.writeLong(this.f17960k);
        C4609h0.s(parcel, 12, this.l);
        C4609h0.w(parcel, 14, 8);
        parcel.writeLong(this.f17961x);
        C4609h0.w(parcel, 15, 4);
        parcel.writeInt(this.f17962y);
        C4609h0.w(parcel, 16, 4);
        parcel.writeInt(this.f17931H ? 1 : 0);
        C4609h0.w(parcel, 18, 4);
        parcel.writeInt(this.f17932L ? 1 : 0);
        C4609h0.s(parcel, 19, this.f17933M);
        C4609h0.j(parcel, 21, this.f17934Q);
        C4609h0.w(parcel, 22, 8);
        parcel.writeLong(this.f17935T);
        C4609h0.t(parcel, 23, this.f17936U);
        C4609h0.s(parcel, 24, this.f17937V);
        C4609h0.s(parcel, 25, this.f17938W);
        C4609h0.s(parcel, 26, this.f17939X);
        C4609h0.s(parcel, 27, this.f17940Y);
        C4609h0.w(parcel, 28, 4);
        parcel.writeInt(this.f17941Z ? 1 : 0);
        C4609h0.w(parcel, 29, 8);
        parcel.writeLong(this.f17943a0);
        C4609h0.w(parcel, 30, 4);
        parcel.writeInt(this.f17945b0);
        C4609h0.s(parcel, 31, this.f17947c0);
        C4609h0.w(parcel, 32, 4);
        parcel.writeInt(this.f17949d0);
        C4609h0.w(parcel, 34, 8);
        parcel.writeLong(this.f17951e0);
        C4609h0.s(parcel, 35, this.f17953f0);
        C4609h0.s(parcel, 36, this.f17955g0);
        C4609h0.w(parcel, 37, 8);
        parcel.writeLong(this.f17957h0);
        C4609h0.w(parcel, 38, 4);
        parcel.writeInt(this.f17958i0);
        C4609h0.y(parcel, iX);
    }

    public k4(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j14, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z14, long j15, int i11, String str12, int i12, long j16, String str13, String str14, long j17, int i13) {
        this.f17942a = str;
        this.f17944b = str2;
        this.f17946c = str3;
        this.f17960k = j12;
        this.f17948d = str4;
        this.f17950e = j10;
        this.f17952f = j11;
        this.f17954g = str5;
        this.f17956h = z10;
        this.f17959j = z11;
        this.l = str6;
        this.f17961x = j13;
        this.f17962y = i10;
        this.f17931H = z12;
        this.f17932L = z13;
        this.f17933M = str7;
        this.f17934Q = bool;
        this.f17935T = j14;
        this.f17936U = arrayList;
        this.f17937V = str8;
        this.f17938W = str9;
        this.f17939X = str10;
        this.f17940Y = str11;
        this.f17941Z = z14;
        this.f17943a0 = j15;
        this.f17945b0 = i11;
        this.f17947c0 = str12;
        this.f17949d0 = i12;
        this.f17951e0 = j16;
        this.f17953f0 = str13;
        this.f17955g0 = str14;
        this.f17957h0 = j17;
        this.f17958i0 = i13;
    }
}
