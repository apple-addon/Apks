package p509z3;

import C3.d0;
import J3.C;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: z3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7053p implements Comparator<b>, Parcelable {
    public static final Parcelable.Creator<C7053p> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b[] f86820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f86821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f86822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86823d;

    /* JADX INFO: renamed from: z3.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C7053p> {
        @Override // android.os.Parcelable.Creator
        public final C7053p createFromParcel(Parcel parcel) {
            return new C7053p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C7053p[] newArray(int i10) {
            return new C7053p[i10];
        }
    }

    /* JADX INFO: renamed from: z3.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f86824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f86825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f86826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f86827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f86828e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f86829f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f86830g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final byte[] f86831h;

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

        public final boolean a(UUID uuid) {
            UUID uuid2 = C7048k.f86765b;
            UUID uuid3 = this.f86825b;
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
            return Objects.equals(this.f86826c, bVar.f86826c) && Objects.equals(this.f86827d, bVar.f86827d) && Objects.equals(this.f86825b, bVar.f86825b) && Arrays.equals(this.f86828e, bVar.f86828e) && Objects.equals(this.f86829f, bVar.f86829f) && Arrays.equals(this.f86830g, bVar.f86830g) && Arrays.equals(this.f86831h, bVar.f86831h);
        }

        public final int hashCode() {
            if (this.f86824a == 0) {
                int iHashCode = this.f86825b.hashCode() * 31;
                String str = this.f86826c;
                int iHashCode2 = (Arrays.hashCode(this.f86828e) + C.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f86827d)) * 31;
                String str2 = this.f86829f;
                int iHashCode3 = str2 != null ? str2.hashCode() : 0;
                this.f86824a = Arrays.hashCode(this.f86831h) + ((Arrays.hashCode(this.f86830g) + ((iHashCode2 + iHashCode3) * 31)) * 31);
            }
            return this.f86824a;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            UUID uuid = this.f86825b;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f86826c);
            parcel.writeString(this.f86827d);
            parcel.writeByteArray(this.f86828e);
            parcel.writeString(this.f86829f);
            parcel.writeByteArray(this.f86830g);
            parcel.writeByteArray(this.f86831h);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr, String str3, byte[] bArr2, byte[] bArr3) {
            uuid.getClass();
            this.f86825b = uuid;
            this.f86826c = str;
            str2.getClass();
            this.f86827d = A.n(str2);
            this.f86828e = bArr;
            this.f86829f = str3;
            this.f86830g = bArr2;
            this.f86831h = bArr3;
        }

        public b(Parcel parcel) {
            this.f86825b = new UUID(parcel.readLong(), parcel.readLong());
            this.f86826c = parcel.readString();
            String string = parcel.readString();
            int i10 = d0.f1720a;
            this.f86827d = string;
            this.f86828e = parcel.createByteArray();
            this.f86829f = parcel.readString();
            this.f86830g = parcel.createByteArray();
            this.f86831h = parcel.createByteArray();
        }
    }

    public C7053p() {
        throw null;
    }

    public C7053p(List<b> list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    public final C7053p a(String str) {
        return Objects.equals(this.f86822c, str) ? this : new C7053p(str, false, this.f86820a);
    }

    @Override // java.util.Comparator
    public final int compare(b bVar, b bVar2) {
        b bVar3 = bVar;
        b bVar4 = bVar2;
        UUID uuid = C7048k.f86765b;
        if (uuid.equals(bVar3.f86825b)) {
            return uuid.equals(bVar4.f86825b) ? 0 : 1;
        }
        return bVar3.f86825b.compareTo(bVar4.f86825b);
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
        if (obj != null && C7053p.class == obj.getClass()) {
            C7053p c7053p = (C7053p) obj;
            if (Objects.equals(this.f86822c, c7053p.f86822c) && Arrays.equals(this.f86820a, c7053p.f86820a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f86821b == 0) {
            String str = this.f86822c;
            this.f86821b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f86820a);
        }
        return this.f86821b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f86822c);
        parcel.writeTypedArray(this.f86820a, 0);
    }

    public C7053p(String str, boolean z10, b... bVarArr) {
        this.f86822c = str;
        bVarArr = z10 ? (b[]) bVarArr.clone() : bVarArr;
        this.f86820a = bVarArr;
        this.f86823d = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    public C7053p(Parcel parcel) {
        this.f86822c = parcel.readString();
        b[] bVarArr = (b[]) parcel.createTypedArray(b.CREATOR);
        int i10 = d0.f1720a;
        this.f86820a = bVarArr;
        this.f86823d = bVarArr.length;
    }
}
