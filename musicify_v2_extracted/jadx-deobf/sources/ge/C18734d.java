package ge;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Arrays;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: ge.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18734d extends AbstractC21206a {
    public static final Parcelable.Creator<C18734d> CREATOR = new C18735e();

    /* JADX INFO: renamed from: a */
    public final int f60332a;

    /* JADX INFO: renamed from: b */
    public final boolean f60333b;

    /* JADX INFO: renamed from: c */
    public final boolean f60334c;

    /* JADX INFO: renamed from: d */
    public final String f60335d;

    /* JADX INFO: renamed from: e */
    public final String f60336e;

    /* JADX INFO: renamed from: f */
    public final String f60337f;

    /* JADX INFO: renamed from: g */
    public final String f60338g;

    /* JADX INFO: renamed from: h */
    public final String f60339h;

    /* JADX INFO: renamed from: j */
    public final boolean f60340j;

    /* JADX INFO: renamed from: k */
    public final boolean f60341k;

    public C18734d(int i10, boolean z10, boolean z11, String str, String str2, String str3, String str4, String str5, boolean z12, boolean z13) {
        this.f60332a = i10;
        this.f60333b = z10;
        this.f60334c = z11;
        this.f60335d = str;
        this.f60336e = str2;
        this.f60337f = str3;
        this.f60338g = str4;
        this.f60339h = str5;
        this.f60340j = z12;
        this.f60341k = z13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C18734d)) {
            return false;
        }
        C18734d c18734d = (C18734d) obj;
        return this.f60332a == c18734d.f60332a && this.f60333b == c18734d.f60333b && this.f60334c == c18734d.f60334c && TextUtils.equals(this.f60335d, c18734d.f60335d) && TextUtils.equals(this.f60336e, c18734d.f60336e) && TextUtils.equals(this.f60337f, c18734d.f60337f) && TextUtils.equals(this.f60338g, c18734d.f60338g) && TextUtils.equals(this.f60339h, c18734d.f60339h) && this.f60340j == c18734d.f60340j && this.f60341k == c18734d.f60341k;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f60332a), Boolean.valueOf(this.f60333b), Boolean.valueOf(this.f60334c), this.f60335d, this.f60336e, this.f60337f, this.f60338g, this.f60339h, Boolean.valueOf(this.f60340j), Boolean.valueOf(this.f60341k)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 2, 4);
        parcel.writeInt(this.f60332a);
        C17167h0.m21495w(parcel, 3, 4);
        parcel.writeInt(this.f60333b ? 1 : 0);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f60334c ? 1 : 0);
        C17167h0.m21491s(parcel, 5, this.f60335d);
        C17167h0.m21491s(parcel, 6, this.f60336e);
        C17167h0.m21491s(parcel, 7, this.f60337f);
        C17167h0.m21491s(parcel, 8, this.f60338g);
        C17167h0.m21491s(parcel, 9, this.f60339h);
        C17167h0.m21495w(parcel, 10, 4);
        parcel.writeInt(this.f60340j ? 1 : 0);
        C17167h0.m21495w(parcel, 11, 4);
        parcel.writeInt(this.f60341k ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
