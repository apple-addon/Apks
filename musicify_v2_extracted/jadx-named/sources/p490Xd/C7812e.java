package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import ne.C20854l;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7812e extends AbstractC21206a {
    public static final Parcelable.Creator<C7812e> CREATOR = new C7824q();

    /* JADX INFO: renamed from: a */
    public final C7814g f26702a;

    /* JADX INFO: renamed from: b */
    public final String f26703b;

    /* JADX INFO: renamed from: c */
    public final int f26704c;

    public C7812e(C7814g c7814g, String str, int i10) {
        C20856m.m27427h(c7814g);
        this.f26702a = c7814g;
        this.f26703b = str;
        this.f26704c = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7812e)) {
            return false;
        }
        C7812e c7812e = (C7812e) obj;
        return C20854l.m27418a(this.f26702a, c7812e.f26702a) && C20854l.m27418a(this.f26703b, c7812e.f26703b) && this.f26704c == c7812e.f26704c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26702a, this.f26703b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f26702a, i10);
        C17167h0.m21491s(parcel, 2, this.f26703b);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f26704c);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
