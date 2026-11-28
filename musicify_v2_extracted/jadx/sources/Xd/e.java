package Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Arrays;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class e extends p304oe.a {
    public static final Parcelable.Creator<e> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f26349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26351c;

    public e(g gVar, String str, int i10) {
        C5538m.h(gVar);
        this.f26349a = gVar;
        this.f26350b = str;
        this.f26351c = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return C5537l.a(this.f26349a, eVar.f26349a) && C5537l.a(this.f26350b, eVar.f26350b) && this.f26351c == eVar.f26351c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26349a, this.f26350b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f26349a, i10);
        C4609h0.s(parcel, 2, this.f26350b);
        C4609h0.w(parcel, 3, 4);
        parcel.writeInt(this.f26351c);
        C4609h0.y(parcel, iX);
    }
}
