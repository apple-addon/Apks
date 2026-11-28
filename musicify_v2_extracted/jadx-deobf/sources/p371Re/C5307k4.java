package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.List;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.k4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5307k4 extends AbstractC21206a {
    public static final Parcelable.Creator<C5307k4> CREATOR = new C5206S3();

    /* JADX INFO: renamed from: H */
    public final boolean f18163H;

    /* JADX INFO: renamed from: L */
    public final boolean f18164L;

    /* JADX INFO: renamed from: M */
    public final String f18165M;

    /* JADX INFO: renamed from: Q */
    public final Boolean f18166Q;

    /* JADX INFO: renamed from: T */
    public final long f18167T;

    /* JADX INFO: renamed from: U */
    public final List<String> f18168U;

    /* JADX INFO: renamed from: V */
    public final String f18169V;

    /* JADX INFO: renamed from: W */
    public final String f18170W;

    /* JADX INFO: renamed from: X */
    public final String f18171X;

    /* JADX INFO: renamed from: Y */
    public final String f18172Y;

    /* JADX INFO: renamed from: Z */
    public final boolean f18173Z;

    /* JADX INFO: renamed from: a */
    public final String f18174a;

    /* JADX INFO: renamed from: a0 */
    public final long f18175a0;

    /* JADX INFO: renamed from: b */
    public final String f18176b;

    /* JADX INFO: renamed from: b0 */
    public final int f18177b0;

    /* JADX INFO: renamed from: c */
    public final String f18178c;

    /* JADX INFO: renamed from: c0 */
    public final String f18179c0;

    /* JADX INFO: renamed from: d */
    public final String f18180d;

    /* JADX INFO: renamed from: d0 */
    public final int f18181d0;

    /* JADX INFO: renamed from: e */
    public final long f18182e;

    /* JADX INFO: renamed from: e0 */
    public final long f18183e0;

    /* JADX INFO: renamed from: f */
    public final long f18184f;

    /* JADX INFO: renamed from: f0 */
    public final String f18185f0;

    /* JADX INFO: renamed from: g */
    public final String f18186g;

    /* JADX INFO: renamed from: g0 */
    public final String f18187g0;

    /* JADX INFO: renamed from: h */
    public final boolean f18188h;

    /* JADX INFO: renamed from: h0 */
    public final long f18189h0;

    /* JADX INFO: renamed from: i0 */
    public final int f18190i0;

    /* JADX INFO: renamed from: j */
    public final boolean f18191j;

    /* JADX INFO: renamed from: k */
    public final long f18192k;

    /* JADX INFO: renamed from: l */
    public final String f18193l;

    /* JADX INFO: renamed from: x */
    public final long f18194x;

    /* JADX INFO: renamed from: y */
    public final int f18195y;

    public C5307k4(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j14, List list, String str8, String str9, String str10, boolean z14, long j15, int i11, String str11, int i12, long j16, String str12, String str13, long j17, int i13) {
        C20856m.m27424e(str);
        this.f18174a = str;
        this.f18176b = TextUtils.isEmpty(str2) ? null : str2;
        this.f18178c = str3;
        this.f18192k = j10;
        this.f18180d = str4;
        this.f18182e = j11;
        this.f18184f = j12;
        this.f18186g = str5;
        this.f18188h = z10;
        this.f18191j = z11;
        this.f18193l = str6;
        this.f18194x = j13;
        this.f18195y = i10;
        this.f18163H = z12;
        this.f18164L = z13;
        this.f18165M = str7;
        this.f18166Q = bool;
        this.f18167T = j14;
        this.f18168U = list;
        this.f18169V = null;
        this.f18170W = str8;
        this.f18171X = str9;
        this.f18172Y = str10;
        this.f18173Z = z14;
        this.f18175a0 = j15;
        this.f18177b0 = i11;
        this.f18179c0 = str11;
        this.f18181d0 = i12;
        this.f18183e0 = j16;
        this.f18185f0 = str12;
        this.f18187g0 = str13;
        this.f18189h0 = j17;
        this.f18190i0 = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f18174a);
        C17167h0.m21491s(parcel, 3, this.f18176b);
        C17167h0.m21491s(parcel, 4, this.f18178c);
        C17167h0.m21491s(parcel, 5, this.f18180d);
        C17167h0.m21495w(parcel, 6, 8);
        parcel.writeLong(this.f18182e);
        C17167h0.m21495w(parcel, 7, 8);
        parcel.writeLong(this.f18184f);
        C17167h0.m21491s(parcel, 8, this.f18186g);
        C17167h0.m21495w(parcel, 9, 4);
        parcel.writeInt(this.f18188h ? 1 : 0);
        C17167h0.m21495w(parcel, 10, 4);
        parcel.writeInt(this.f18191j ? 1 : 0);
        C17167h0.m21495w(parcel, 11, 8);
        parcel.writeLong(this.f18192k);
        C17167h0.m21491s(parcel, 12, this.f18193l);
        C17167h0.m21495w(parcel, 14, 8);
        parcel.writeLong(this.f18194x);
        C17167h0.m21495w(parcel, 15, 4);
        parcel.writeInt(this.f18195y);
        C17167h0.m21495w(parcel, 16, 4);
        parcel.writeInt(this.f18163H ? 1 : 0);
        C17167h0.m21495w(parcel, 18, 4);
        parcel.writeInt(this.f18164L ? 1 : 0);
        C17167h0.m21491s(parcel, 19, this.f18165M);
        C17167h0.m21482j(parcel, 21, this.f18166Q);
        C17167h0.m21495w(parcel, 22, 8);
        parcel.writeLong(this.f18167T);
        C17167h0.m21492t(parcel, 23, this.f18168U);
        C17167h0.m21491s(parcel, 24, this.f18169V);
        C17167h0.m21491s(parcel, 25, this.f18170W);
        C17167h0.m21491s(parcel, 26, this.f18171X);
        C17167h0.m21491s(parcel, 27, this.f18172Y);
        C17167h0.m21495w(parcel, 28, 4);
        parcel.writeInt(this.f18173Z ? 1 : 0);
        C17167h0.m21495w(parcel, 29, 8);
        parcel.writeLong(this.f18175a0);
        C17167h0.m21495w(parcel, 30, 4);
        parcel.writeInt(this.f18177b0);
        C17167h0.m21491s(parcel, 31, this.f18179c0);
        C17167h0.m21495w(parcel, 32, 4);
        parcel.writeInt(this.f18181d0);
        C17167h0.m21495w(parcel, 34, 8);
        parcel.writeLong(this.f18183e0);
        C17167h0.m21491s(parcel, 35, this.f18185f0);
        C17167h0.m21491s(parcel, 36, this.f18187g0);
        C17167h0.m21495w(parcel, 37, 8);
        parcel.writeLong(this.f18189h0);
        C17167h0.m21495w(parcel, 38, 4);
        parcel.writeInt(this.f18190i0);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C5307k4(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j14, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z14, long j15, int i11, String str12, int i12, long j16, String str13, String str14, long j17, int i13) {
        this.f18174a = str;
        this.f18176b = str2;
        this.f18178c = str3;
        this.f18192k = j12;
        this.f18180d = str4;
        this.f18182e = j10;
        this.f18184f = j11;
        this.f18186g = str5;
        this.f18188h = z10;
        this.f18191j = z11;
        this.f18193l = str6;
        this.f18194x = j13;
        this.f18195y = i10;
        this.f18163H = z12;
        this.f18164L = z13;
        this.f18165M = str7;
        this.f18166Q = bool;
        this.f18167T = j14;
        this.f18168U = arrayList;
        this.f18169V = str8;
        this.f18170W = str9;
        this.f18171X = str10;
        this.f18172Y = str11;
        this.f18173Z = z14;
        this.f18175a0 = j15;
        this.f18177b0 = i11;
        this.f18179c0 = str12;
        this.f18181d0 = i12;
        this.f18183e0 = j16;
        this.f18185f0 = str13;
        this.f18187g0 = str14;
        this.f18189h0 = j17;
        this.f18190i0 = i13;
    }
}
