package Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1926i extends p304oe.a {
    public static final Parcelable.Creator<C1926i> CREATOR = new C1921h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i4 f17868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f17872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17873h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public G f17874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f17875k;
    public final G l;

    public C1926i(C1926i c1926i) {
        C5538m.h(c1926i);
        this.f17866a = c1926i.f17866a;
        this.f17867b = c1926i.f17867b;
        this.f17868c = c1926i.f17868c;
        this.f17869d = c1926i.f17869d;
        this.f17870e = c1926i.f17870e;
        this.f17871f = c1926i.f17871f;
        this.f17872g = c1926i.f17872g;
        this.f17873h = c1926i.f17873h;
        this.f17874j = c1926i.f17874j;
        this.f17875k = c1926i.f17875k;
        this.l = c1926i.l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f17866a);
        C4609h0.s(parcel, 3, this.f17867b);
        C4609h0.r(parcel, 4, this.f17868c, i10);
        long j10 = this.f17869d;
        C4609h0.w(parcel, 5, 8);
        parcel.writeLong(j10);
        boolean z10 = this.f17870e;
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C4609h0.s(parcel, 7, this.f17871f);
        C4609h0.r(parcel, 8, this.f17872g, i10);
        long j11 = this.f17873h;
        C4609h0.w(parcel, 9, 8);
        parcel.writeLong(j11);
        C4609h0.r(parcel, 10, this.f17874j, i10);
        C4609h0.w(parcel, 11, 8);
        parcel.writeLong(this.f17875k);
        C4609h0.r(parcel, 12, this.l, i10);
        C4609h0.y(parcel, iX);
    }

    public C1926i(String str, String str2, i4 i4Var, long j10, boolean z10, String str3, G g10, long j11, G g11, long j12, G g12) {
        this.f17866a = str;
        this.f17867b = str2;
        this.f17868c = i4Var;
        this.f17869d = j10;
        this.f17870e = z10;
        this.f17871f = str3;
        this.f17872g = g10;
        this.f17873h = j11;
        this.f17874j = g11;
        this.f17875k = j12;
        this.l = g12;
    }
}
