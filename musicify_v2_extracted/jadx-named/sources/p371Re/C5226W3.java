package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.W3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5226W3 extends AbstractC21206a {
    public static final Parcelable.Creator<C5226W3> CREATOR = new C5241Z3();

    /* JADX INFO: renamed from: a */
    public final List<C5201R3> f17898a;

    public C5226W3(List<C5201R3> list) {
        this.f17898a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21494v(parcel, 1, this.f17898a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
