package p371Re;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.U3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5216U3 extends AbstractC21206a {
    public static final Parcelable.Creator<C5216U3> CREATOR = new C5231X3();

    /* JADX INFO: renamed from: a */
    public final ArrayList f17882a;

    public C5216U3(ArrayList arrayList) {
        this.f17882a = arrayList;
    }

    /* JADX INFO: renamed from: a0 */
    public static C5216U3 m7630a0(EnumC5121B2... enumC5121B2Arr) {
        ArrayList arrayList = new ArrayList(enumC5121B2Arr.length);
        for (EnumC5121B2 enumC5121B2 : enumC5121B2Arr) {
            arrayList.add(Integer.valueOf(enumC5121B2.m7417a()));
        }
        return new C5216U3(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21487o(parcel, 1, this.f17882a);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
