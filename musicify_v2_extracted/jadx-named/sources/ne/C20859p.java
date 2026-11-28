package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ne.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20859p extends AbstractC21206a {
    public static final Parcelable.Creator<C20859p> CREATOR = new C20862s();

    /* JADX INFO: renamed from: a */
    public final int f67700a;

    /* JADX INFO: renamed from: b */
    public List f67701b;

    public C20859p(int i10, List list) {
        this.f67700a = i10;
        this.f67701b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f67700a);
        C17167h0.m21494v(parcel, 2, this.f67701b);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
