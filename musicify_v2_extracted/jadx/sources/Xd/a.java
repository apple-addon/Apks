package Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import p283ne.C5537l;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class a extends p304oe.a {
    public static final Parcelable.Creator<a> CREATOR = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f26320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0278a f26321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f26325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f26326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f26327h;

    /* JADX INFO: renamed from: Xd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class C0278a extends p304oe.a {
        public static final Parcelable.Creator<C0278a> CREATOR = new m();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f26329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f26330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f26331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f26332e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f26333f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f26334g;

        public C0278a(boolean z10, String str, String str2, boolean z11, String str3, ArrayList arrayList, boolean z12) {
            boolean z13 = true;
            if (z11 && z12) {
                z13 = false;
            }
            C5538m.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z13);
            this.f26328a = z10;
            if (z10) {
                C5538m.i(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f26329b = str;
            this.f26330c = str2;
            this.f26331d = z11;
            ArrayList arrayList2 = null;
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2);
            }
            this.f26333f = arrayList2;
            this.f26332e = str3;
            this.f26334g = z12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C0278a)) {
                return false;
            }
            C0278a c0278a = (C0278a) obj;
            return this.f26328a == c0278a.f26328a && C5537l.a(this.f26329b, c0278a.f26329b) && C5537l.a(this.f26330c, c0278a.f26330c) && this.f26331d == c0278a.f26331d && C5537l.a(this.f26332e, c0278a.f26332e) && C5537l.a(this.f26333f, c0278a.f26333f) && this.f26334g == c0278a.f26334g;
        }

        public final int hashCode() {
            Boolean boolValueOf = Boolean.valueOf(this.f26328a);
            Boolean boolValueOf2 = Boolean.valueOf(this.f26331d);
            Boolean boolValueOf3 = Boolean.valueOf(this.f26334g);
            return Arrays.hashCode(new Object[]{boolValueOf, this.f26329b, this.f26330c, boolValueOf2, this.f26332e, this.f26333f, boolValueOf3});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iX = C4609h0.x(parcel, 20293);
            C4609h0.w(parcel, 1, 4);
            parcel.writeInt(this.f26328a ? 1 : 0);
            C4609h0.s(parcel, 2, this.f26329b);
            C4609h0.s(parcel, 3, this.f26330c);
            C4609h0.w(parcel, 4, 4);
            parcel.writeInt(this.f26331d ? 1 : 0);
            C4609h0.s(parcel, 5, this.f26332e);
            C4609h0.t(parcel, 6, this.f26333f);
            C4609h0.w(parcel, 7, 4);
            parcel.writeInt(this.f26334g ? 1 : 0);
            C4609h0.y(parcel, iX);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class b extends p304oe.a {
        public static final Parcelable.Creator<b> CREATOR = new n();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f26336b;

        public b(boolean z10, String str) {
            if (z10) {
                C5538m.h(str);
            }
            this.f26335a = z10;
            this.f26336b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f26335a == bVar.f26335a && C5537l.a(this.f26336b, bVar.f26336b);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f26335a), this.f26336b});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iX = C4609h0.x(parcel, 20293);
            C4609h0.w(parcel, 1, 4);
            parcel.writeInt(this.f26335a ? 1 : 0);
            C4609h0.s(parcel, 2, this.f26336b);
            C4609h0.y(parcel, iX);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class c extends p304oe.a {
        public static final Parcelable.Creator<c> CREATOR = new o();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f26338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f26339c;

        public c(boolean z10, byte[] bArr, String str) {
            if (z10) {
                C5538m.h(bArr);
                C5538m.h(str);
            }
            this.f26337a = z10;
            this.f26338b = bArr;
            this.f26339c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f26337a == cVar.f26337a && Arrays.equals(this.f26338b, cVar.f26338b) && Objects.equals(this.f26339c, cVar.f26339c);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f26338b) + (Objects.hash(Boolean.valueOf(this.f26337a), this.f26339c) * 31);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iX = C4609h0.x(parcel, 20293);
            C4609h0.w(parcel, 1, 4);
            parcel.writeInt(this.f26337a ? 1 : 0);
            C4609h0.l(parcel, 2, this.f26338b);
            C4609h0.s(parcel, 3, this.f26339c);
            C4609h0.y(parcel, iX);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class d extends p304oe.a {
        public static final Parcelable.Creator<d> CREATOR = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26340a;

        public d(boolean z10) {
            this.f26340a = z10;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof d) && this.f26340a == ((d) obj).f26340a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f26340a)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iX = C4609h0.x(parcel, 20293);
            C4609h0.w(parcel, 1, 4);
            parcel.writeInt(this.f26340a ? 1 : 0);
            C4609h0.y(parcel, iX);
        }
    }

    public a(d dVar, C0278a c0278a, String str, boolean z10, int i10, c cVar, b bVar, boolean z11) {
        C5538m.h(dVar);
        this.f26320a = dVar;
        C5538m.h(c0278a);
        this.f26321b = c0278a;
        this.f26322c = str;
        this.f26323d = z10;
        this.f26324e = i10;
        this.f26325f = cVar == null ? new c(false, null, null) : cVar;
        this.f26326g = bVar == null ? new b(false, null) : bVar;
        this.f26327h = z11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return C5537l.a(this.f26320a, aVar.f26320a) && C5537l.a(this.f26321b, aVar.f26321b) && C5537l.a(this.f26325f, aVar.f26325f) && C5537l.a(this.f26326g, aVar.f26326g) && C5537l.a(this.f26322c, aVar.f26322c) && this.f26323d == aVar.f26323d && this.f26324e == aVar.f26324e && this.f26327h == aVar.f26327h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26320a, this.f26321b, this.f26325f, this.f26326g, this.f26322c, Boolean.valueOf(this.f26323d), Integer.valueOf(this.f26324e), Boolean.valueOf(this.f26327h)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.r(parcel, 1, this.f26320a, i10);
        C4609h0.r(parcel, 2, this.f26321b, i10);
        C4609h0.s(parcel, 3, this.f26322c);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f26323d ? 1 : 0);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f26324e);
        C4609h0.r(parcel, 6, this.f26325f, i10);
        C4609h0.r(parcel, 7, this.f26326g, i10);
        C4609h0.w(parcel, 8, 4);
        parcel.writeInt(this.f26327h ? 1 : 0);
        C4609h0.y(parcel, iX);
    }
}
