package p471x5;

import F.C1093a;
import J3.B;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f82992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f82993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f82995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f82997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f82998j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f82999k;

    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1093a(), new C1093a(), new C1093a());
    }

    @Override // p471x5.b
    public final c a() {
        Parcel parcel = this.f82993e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f82998j;
        if (i10 == this.f82994f) {
            i10 = this.f82995g;
        }
        return new c(parcel, iDataPosition, i10, B.a(new StringBuilder(), this.f82996h, "  "), this.f82989a, this.f82990b, this.f82991c);
    }

    @Override // p471x5.b
    public final boolean e() {
        return this.f82993e.readInt() != 0;
    }

    @Override // p471x5.b
    public final byte[] f() {
        Parcel parcel = this.f82993e;
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // p471x5.b
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f82993e);
    }

    @Override // p471x5.b
    public final boolean h(int i10) {
        while (this.f82998j < this.f82995g) {
            int i11 = this.f82999k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            int i12 = this.f82998j;
            Parcel parcel = this.f82993e;
            parcel.setDataPosition(i12);
            int i13 = parcel.readInt();
            this.f82999k = parcel.readInt();
            this.f82998j += i13;
        }
        return this.f82999k == i10;
    }

    @Override // p471x5.b
    public final int i() {
        return this.f82993e.readInt();
    }

    @Override // p471x5.b
    public final <T extends Parcelable> T k() {
        return (T) this.f82993e.readParcelable(c.class.getClassLoader());
    }

    @Override // p471x5.b
    public final String l() {
        return this.f82993e.readString();
    }

    @Override // p471x5.b
    public final void n(int i10) {
        w();
        this.f82997i = i10;
        this.f82992d.put(i10, this.f82993e.dataPosition());
        r(0);
        r(i10);
    }

    @Override // p471x5.b
    public final void o(boolean z10) {
        this.f82993e.writeInt(z10 ? 1 : 0);
    }

    @Override // p471x5.b
    public final void p(byte[] bArr) {
        Parcel parcel = this.f82993e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // p471x5.b
    public final void q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f82993e, 0);
    }

    @Override // p471x5.b
    public final void r(int i10) {
        this.f82993e.writeInt(i10);
    }

    @Override // p471x5.b
    public final void t(Parcelable parcelable) {
        this.f82993e.writeParcelable(parcelable, 0);
    }

    @Override // p471x5.b
    public final void u(String str) {
        this.f82993e.writeString(str);
    }

    public final void w() {
        int i10 = this.f82997i;
        if (i10 >= 0) {
            int i11 = this.f82992d.get(i10);
            Parcel parcel = this.f82993e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
    }

    public c(Parcel parcel, int i10, int i11, String str, C1093a<String, Method> c1093a, C1093a<String, Method> c1093a2, C1093a<String, Class> c1093a3) {
        super(c1093a, c1093a2, c1093a3);
        this.f82992d = new SparseIntArray();
        this.f82997i = -1;
        this.f82999k = -1;
        this.f82993e = parcel;
        this.f82994f = i10;
        this.f82995g = i11;
        this.f82998j = i10;
        this.f82996h = str;
    }
}
