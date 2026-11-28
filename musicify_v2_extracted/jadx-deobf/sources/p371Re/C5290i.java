package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5290i extends AbstractC21206a {
    public static final Parcelable.Creator<C5290i> CREATOR = new C5284h();

    /* JADX INFO: renamed from: a */
    public String f18097a;

    /* JADX INFO: renamed from: b */
    public String f18098b;

    /* JADX INFO: renamed from: c */
    public C5295i4 f18099c;

    /* JADX INFO: renamed from: d */
    public long f18100d;

    /* JADX INFO: renamed from: e */
    public boolean f18101e;

    /* JADX INFO: renamed from: f */
    public String f18102f;

    /* JADX INFO: renamed from: g */
    public final C5143G f18103g;

    /* JADX INFO: renamed from: h */
    public long f18104h;

    /* JADX INFO: renamed from: j */
    public C5143G f18105j;

    /* JADX INFO: renamed from: k */
    public final long f18106k;

    /* JADX INFO: renamed from: l */
    public final C5143G f18107l;

    public C5290i(C5290i c5290i) {
        C20856m.m27427h(c5290i);
        this.f18097a = c5290i.f18097a;
        this.f18098b = c5290i.f18098b;
        this.f18099c = c5290i.f18099c;
        this.f18100d = c5290i.f18100d;
        this.f18101e = c5290i.f18101e;
        this.f18102f = c5290i.f18102f;
        this.f18103g = c5290i.f18103g;
        this.f18104h = c5290i.f18104h;
        this.f18105j = c5290i.f18105j;
        this.f18106k = c5290i.f18106k;
        this.f18107l = c5290i.f18107l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f18097a);
        C17167h0.m21491s(parcel, 3, this.f18098b);
        C17167h0.m21490r(parcel, 4, this.f18099c, i10);
        long j10 = this.f18100d;
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeLong(j10);
        boolean z10 = this.f18101e;
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(z10 ? 1 : 0);
        C17167h0.m21491s(parcel, 7, this.f18102f);
        C17167h0.m21490r(parcel, 8, this.f18103g, i10);
        long j11 = this.f18104h;
        C17167h0.m21495w(parcel, 9, 8);
        parcel.writeLong(j11);
        C17167h0.m21490r(parcel, 10, this.f18105j, i10);
        C17167h0.m21495w(parcel, 11, 8);
        parcel.writeLong(this.f18106k);
        C17167h0.m21490r(parcel, 12, this.f18107l, i10);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C5290i(String str, String str2, C5295i4 c5295i4, long j10, boolean z10, String str3, C5143G c5143g, long j11, C5143G c5143g2, long j12, C5143G c5143g3) {
        this.f18097a = str;
        this.f18098b = str2;
        this.f18099c = c5295i4;
        this.f18100d = j10;
        this.f18101e = z10;
        this.f18102f = str3;
        this.f18103g = c5143g;
        this.f18104h = j11;
        this.f18105j = c5143g2;
        this.f18106k = j12;
        this.f18107l = c5143g3;
    }
}
