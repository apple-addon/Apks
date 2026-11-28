package ge;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ge.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18733c extends AbstractC21206a {
    public static final Parcelable.Creator<C18733c> CREATOR = new C18751u();

    /* JADX INFO: renamed from: a */
    public final String f60331a;

    public C18733c() {
        this.f60331a = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C18733c) {
            return C18731a.m24853d(this.f60331a, ((C18733c) obj).f60331a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f60331a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f60331a);
        C17167h0.m21497y(parcel, iM21496x);
    }

    public C18733c(String str) {
        this.f60331a = str;
    }
}
