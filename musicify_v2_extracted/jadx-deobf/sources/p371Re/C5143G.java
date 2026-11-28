package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import ne.C20856m;
import p118F9.C1365k;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5143G extends AbstractC21206a {
    public static final Parcelable.Creator<C5143G> CREATOR = new C5158J();

    /* JADX INFO: renamed from: a */
    public final String f17479a;

    /* JADX INFO: renamed from: b */
    public final C5138F f17480b;

    /* JADX INFO: renamed from: c */
    public final String f17481c;

    /* JADX INFO: renamed from: d */
    public final long f17482d;

    public C5143G(C5143G c5143g, long j10) {
        C20856m.m27427h(c5143g);
        this.f17479a = c5143g.f17479a;
        this.f17480b = c5143g.f17480b;
        this.f17481c = c5143g.f17481c;
        this.f17482d = j10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f17480b);
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(this.f17481c);
        sb2.append(",name=");
        return C1365k.m2299c(sb2, this.f17479a, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f17479a);
        C17167h0.m21490r(parcel, 3, this.f17480b, i10);
        C17167h0.m21491s(parcel, 4, this.f17481c);
        C17167h0.m21495w(parcel, 5, 8);
        parcel.writeLong(this.f17482d);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C5143G(String str, C5138F c5138f, String str2, long j10) {
        this.f17479a = str;
        this.f17480b = c5138f;
        this.f17481c = str2;
        this.f17482d = j10;
    }
}
