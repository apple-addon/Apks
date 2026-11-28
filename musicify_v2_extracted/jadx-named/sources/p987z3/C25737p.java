package p987z3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p047C3.C0519d0;
import p195J3.C2448C;

/* JADX INFO: renamed from: z3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25737p implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<C25737p> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    public final b[] f88751a;

    /* JADX INFO: renamed from: b */
    public int f88752b;

    /* JADX INFO: renamed from: c */
    public final String f88753c;

    /* JADX INFO: renamed from: d */
    public final int f88754d;

    /* JADX INFO: renamed from: z3.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C25737p> {
        @Override // android.os.Parcelable.Creator
        public final C25737p createFromParcel(Parcel parcel) {
            return new C25737p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C25737p[] newArray(int i10) {
            return new C25737p[i10];
        }
    }

    /* JADX INFO: renamed from: z3.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f88755a;

        /* JADX INFO: renamed from: b */
        public final UUID f88756b;

        /* JADX INFO: renamed from: c */
        public final String f88757c;

        /* JADX INFO: renamed from: d */
        public final String f88758d;

        /* JADX INFO: renamed from: e */
        public final byte[] f88759e;

        /* JADX INFO: renamed from: f */
        public final String f88760f;

        /* JADX INFO: renamed from: g */
        public final byte[] f88761g;

        /* JADX INFO: renamed from: h */
        public final byte[] f88762h;

        /* JADX INFO: renamed from: z3.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr, null, null, null);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m32147a(UUID uuid) {
            UUID uuid2 = C25732k.f88694b;
            UUID uuid3 = this.f88756b;
            return uuid2.equals(uuid3) || uuid.equals(uuid3);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f88757c, bVar.f88757c) && Objects.equals(this.f88758d, bVar.f88758d) && Objects.equals(this.f88756b, bVar.f88756b) && Arrays.equals(this.f88759e, bVar.f88759e) && Objects.equals(this.f88760f, bVar.f88760f) && Arrays.equals(this.f88761g, bVar.f88761g) && Arrays.equals(this.f88762h, bVar.f88762h);
        }

        public final int hashCode() {
            if (this.f88755a == 0) {
                int iHashCode = this.f88756b.hashCode() * 31;
                String str = this.f88757c;
                int iHashCode2 = (Arrays.hashCode(this.f88759e) + C2448C.m3853a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f88758d)) * 31;
                String str2 = this.f88760f;
                int iHashCode3 = str2 != null ? str2.hashCode() : 0;
                this.f88755a = Arrays.hashCode(this.f88762h) + ((Arrays.hashCode(this.f88761g) + ((iHashCode2 + iHashCode3) * 31)) * 31);
            }
            return this.f88755a;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            UUID uuid = this.f88756b;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f88757c);
            parcel.writeString(this.f88758d);
            parcel.writeByteArray(this.f88759e);
            parcel.writeString(this.f88760f);
            parcel.writeByteArray(this.f88761g);
            parcel.writeByteArray(this.f88762h);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr, String str3, byte[] bArr2, byte[] bArr3) {
            uuid.getClass();
            this.f88756b = uuid;
            this.f88757c = str;
            str2.getClass();
            this.f88758d = C25700A.m32069n(str2);
            this.f88759e = bArr;
            this.f88760f = str3;
            this.f88761g = bArr2;
            this.f88762h = bArr3;
        }

        public b(Parcel parcel) {
            this.f88756b = new UUID(parcel.readLong(), parcel.readLong());
            this.f88757c = parcel.readString();
            String string = parcel.readString();
            int i10 = C0519d0.f1713a;
            this.f88758d = string;
            this.f88759e = parcel.createByteArray();
            this.f88760f = parcel.readString();
            this.f88761g = parcel.createByteArray();
            this.f88762h = parcel.createByteArray();
        }
    }

    public C25737p() {
        throw null;
    }

    public C25737p(List<b> list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    /* JADX INFO: renamed from: a */
    public final C25737p m32146a(String str) {
        return Objects.equals(this.f88753c, str) ? this : new C25737p(str, false, this.f88751a);
    }

    @Override // java.util.Comparator
    public final int compare(b bVar, b bVar2) {
        b bVar3 = bVar;
        b bVar4 = bVar2;
        UUID uuid = C25732k.f88694b;
        if (uuid.equals(bVar3.f88756b)) {
            return uuid.equals(bVar4.f88756b) ? 0 : 1;
        }
        return bVar3.f88756b.compareTo(bVar4.f88756b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C25737p.class == obj.getClass()) {
            C25737p c25737p = (C25737p) obj;
            if (Objects.equals(this.f88753c, c25737p.f88753c) && Arrays.equals(this.f88751a, c25737p.f88751a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f88752b == 0) {
            String str = this.f88753c;
            this.f88752b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f88751a);
        }
        return this.f88752b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f88753c);
        parcel.writeTypedArray(this.f88751a, 0);
    }

    public C25737p(String str, boolean z10, b... bVarArr) {
        this.f88753c = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f88751a = bVarArr;
        this.f88754d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    public C25737p(Parcel parcel) {
        this.f88753c = parcel.readString();
        b[] bVarArr = (b[]) parcel.createTypedArray(b.CREATOR);
        int i10 = C0519d0.f1713a;
        this.f88751a = bVarArr;
        this.f88754d = bVarArr.length;
    }
}
