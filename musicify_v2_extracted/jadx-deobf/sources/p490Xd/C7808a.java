package p490Xd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import ne.C20854l;
import ne.C20856m;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Xd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7808a extends AbstractC21206a {
    public static final Parcelable.Creator<C7808a> CREATOR = new C7815h();

    /* JADX INFO: renamed from: a */
    public final d f26673a;

    /* JADX INFO: renamed from: b */
    public final a f26674b;

    /* JADX INFO: renamed from: c */
    public final String f26675c;

    /* JADX INFO: renamed from: d */
    public final boolean f26676d;

    /* JADX INFO: renamed from: e */
    public final int f26677e;

    /* JADX INFO: renamed from: f */
    public final c f26678f;

    /* JADX INFO: renamed from: g */
    public final b f26679g;

    /* JADX INFO: renamed from: h */
    public final boolean f26680h;

    /* JADX INFO: renamed from: Xd.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class a extends AbstractC21206a {
        public static final Parcelable.Creator<a> CREATOR = new C7820m();

        /* JADX INFO: renamed from: a */
        public final boolean f26681a;

        /* JADX INFO: renamed from: b */
        public final String f26682b;

        /* JADX INFO: renamed from: c */
        public final String f26683c;

        /* JADX INFO: renamed from: d */
        public final boolean f26684d;

        /* JADX INFO: renamed from: e */
        public final String f26685e;

        /* JADX INFO: renamed from: f */
        public final ArrayList f26686f;

        /* JADX INFO: renamed from: g */
        public final boolean f26687g;

        public a(boolean z10, String str, String str2, boolean z11, String str3, ArrayList arrayList, boolean z12) {
            boolean z13 = true;
            if (z11 && z12) {
                z13 = false;
            }
            C20856m.m27420a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z13);
            this.f26681a = z10;
            if (z10) {
                C20856m.m27428i(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f26682b = str;
            this.f26683c = str2;
            this.f26684d = z11;
            ArrayList arrayList2 = null;
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2);
            }
            this.f26686f = arrayList2;
            this.f26685e = str3;
            this.f26687g = z12;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26681a == aVar.f26681a && C20854l.m27418a(this.f26682b, aVar.f26682b) && C20854l.m27418a(this.f26683c, aVar.f26683c) && this.f26684d == aVar.f26684d && C20854l.m27418a(this.f26685e, aVar.f26685e) && C20854l.m27418a(this.f26686f, aVar.f26686f) && this.f26687g == aVar.f26687g;
        }

        public final int hashCode() {
            Boolean boolValueOf = Boolean.valueOf(this.f26681a);
            Boolean boolValueOf2 = Boolean.valueOf(this.f26684d);
            Boolean boolValueOf3 = Boolean.valueOf(this.f26687g);
            return Arrays.hashCode(new Object[]{boolValueOf, this.f26682b, this.f26683c, boolValueOf2, this.f26685e, this.f26686f, boolValueOf3});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iM21496x = C17167h0.m21496x(parcel, 20293);
            C17167h0.m21495w(parcel, 1, 4);
            parcel.writeInt(this.f26681a ? 1 : 0);
            C17167h0.m21491s(parcel, 2, this.f26682b);
            C17167h0.m21491s(parcel, 3, this.f26683c);
            C17167h0.m21495w(parcel, 4, 4);
            parcel.writeInt(this.f26684d ? 1 : 0);
            C17167h0.m21491s(parcel, 5, this.f26685e);
            C17167h0.m21492t(parcel, 6, this.f26686f);
            C17167h0.m21495w(parcel, 7, 4);
            parcel.writeInt(this.f26687g ? 1 : 0);
            C17167h0.m21497y(parcel, iM21496x);
        }
    }

    /* JADX INFO: renamed from: Xd.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class b extends AbstractC21206a {
        public static final Parcelable.Creator<b> CREATOR = new C7821n();

        /* JADX INFO: renamed from: a */
        public final boolean f26688a;

        /* JADX INFO: renamed from: b */
        public final String f26689b;

        public b(boolean z10, String str) {
            if (z10) {
                C20856m.m27427h(str);
            }
            this.f26688a = z10;
            this.f26689b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f26688a == bVar.f26688a && C20854l.m27418a(this.f26689b, bVar.f26689b);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f26688a), this.f26689b});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iM21496x = C17167h0.m21496x(parcel, 20293);
            C17167h0.m21495w(parcel, 1, 4);
            parcel.writeInt(this.f26688a ? 1 : 0);
            C17167h0.m21491s(parcel, 2, this.f26689b);
            C17167h0.m21497y(parcel, iM21496x);
        }
    }

    /* JADX INFO: renamed from: Xd.a$c */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class c extends AbstractC21206a {
        public static final Parcelable.Creator<c> CREATOR = new C7822o();

        /* JADX INFO: renamed from: a */
        public final boolean f26690a;

        /* JADX INFO: renamed from: b */
        public final byte[] f26691b;

        /* JADX INFO: renamed from: c */
        public final String f26692c;

        public c(boolean z10, byte[] bArr, String str) {
            if (z10) {
                C20856m.m27427h(bArr);
                C20856m.m27427h(str);
            }
            this.f26690a = z10;
            this.f26691b = bArr;
            this.f26692c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f26690a == cVar.f26690a && Arrays.equals(this.f26691b, cVar.f26691b) && Objects.equals(this.f26692c, cVar.f26692c);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f26691b) + (Objects.hash(Boolean.valueOf(this.f26690a), this.f26692c) * 31);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iM21496x = C17167h0.m21496x(parcel, 20293);
            C17167h0.m21495w(parcel, 1, 4);
            parcel.writeInt(this.f26690a ? 1 : 0);
            C17167h0.m21484l(parcel, 2, this.f26691b);
            C17167h0.m21491s(parcel, 3, this.f26692c);
            C17167h0.m21497y(parcel, iM21496x);
        }
    }

    /* JADX INFO: renamed from: Xd.a$d */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class d extends AbstractC21206a {
        public static final Parcelable.Creator<d> CREATOR = new C7823p();

        /* JADX INFO: renamed from: a */
        public final boolean f26693a;

        public d(boolean z10) {
            this.f26693a = z10;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof d) && this.f26693a == ((d) obj).f26693a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f26693a)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int iM21496x = C17167h0.m21496x(parcel, 20293);
            C17167h0.m21495w(parcel, 1, 4);
            parcel.writeInt(this.f26693a ? 1 : 0);
            C17167h0.m21497y(parcel, iM21496x);
        }
    }

    public C7808a(d dVar, a aVar, String str, boolean z10, int i10, c cVar, b bVar, boolean z11) {
        C20856m.m27427h(dVar);
        this.f26673a = dVar;
        C20856m.m27427h(aVar);
        this.f26674b = aVar;
        this.f26675c = str;
        this.f26676d = z10;
        this.f26677e = i10;
        this.f26678f = cVar == null ? new c(false, null, null) : cVar;
        this.f26679g = bVar == null ? new b(false, null) : bVar;
        this.f26680h = z11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7808a)) {
            return false;
        }
        C7808a c7808a = (C7808a) obj;
        return C20854l.m27418a(this.f26673a, c7808a.f26673a) && C20854l.m27418a(this.f26674b, c7808a.f26674b) && C20854l.m27418a(this.f26678f, c7808a.f26678f) && C20854l.m27418a(this.f26679g, c7808a.f26679g) && C20854l.m27418a(this.f26675c, c7808a.f26675c) && this.f26676d == c7808a.f26676d && this.f26677e == c7808a.f26677e && this.f26680h == c7808a.f26680h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26673a, this.f26674b, this.f26678f, this.f26679g, this.f26675c, Boolean.valueOf(this.f26676d), Integer.valueOf(this.f26677e), Boolean.valueOf(this.f26680h)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21490r(parcel, 1, this.f26673a, i10);
        C17167h0.m21490r(parcel, 2, this.f26674b, i10);
        C17167h0.m21491s(parcel, 3, this.f26675c);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f26676d ? 1 : 0);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f26677e);
        C17167h0.m21490r(parcel, 6, this.f26678f, i10);
        C17167h0.m21490r(parcel, 7, this.f26679g, i10);
        C17167h0.m21495w(parcel, 8, 4);
        parcel.writeInt(this.f26680h ? 1 : 0);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
