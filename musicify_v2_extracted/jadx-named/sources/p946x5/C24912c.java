package p946x5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
import p108F.C1199a;
import p195J3.C2446B;

/* JADX INFO: renamed from: x5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24912c extends AbstractC24911b {

    /* JADX INFO: renamed from: d */
    public final SparseIntArray f84846d;

    /* JADX INFO: renamed from: e */
    public final Parcel f84847e;

    /* JADX INFO: renamed from: f */
    public final int f84848f;

    /* JADX INFO: renamed from: g */
    public final int f84849g;

    /* JADX INFO: renamed from: h */
    public final String f84850h;

    /* JADX INFO: renamed from: i */
    public int f84851i;

    /* JADX INFO: renamed from: j */
    public int f84852j;

    /* JADX INFO: renamed from: k */
    public int f84853k;

    public C24912c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C1199a(), new C1199a(), new C1199a());
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: a */
    public final C24912c mo31081a() {
        Parcel parcel = this.f84847e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f84852j;
        if (i10 == this.f84848f) {
            i10 = this.f84849g;
        }
        return new C24912c(parcel, iDataPosition, i10, C2446B.m3847a(new StringBuilder(), this.f84850h, "  "), this.f84843a, this.f84844b, this.f84845c);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: e */
    public final boolean mo31085e() {
        return this.f84847e.readInt() != 0;
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: f */
    public final byte[] mo31086f() {
        Parcel parcel = this.f84847e;
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: g */
    public final CharSequence mo31087g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f84847e);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: h */
    public final boolean mo31088h(int i10) {
        while (this.f84852j < this.f84849g) {
            int i11 = this.f84853k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            int i12 = this.f84852j;
            Parcel parcel = this.f84847e;
            parcel.setDataPosition(i12);
            int i13 = parcel.readInt();
            this.f84853k = parcel.readInt();
            this.f84852j += i13;
        }
        return this.f84853k == i10;
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: i */
    public final int mo31089i() {
        return this.f84847e.readInt();
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: k */
    public final <T extends Parcelable> T mo31091k() {
        return (T) this.f84847e.readParcelable(C24912c.class.getClassLoader());
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: l */
    public final String mo31092l() {
        return this.f84847e.readString();
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: n */
    public final void mo31094n(int i10) {
        m31103w();
        this.f84851i = i10;
        this.f84846d.put(i10, this.f84847e.dataPosition());
        mo31098r(0);
        mo31098r(i10);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: o */
    public final void mo31095o(boolean z10) {
        this.f84847e.writeInt(z10 ? 1 : 0);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: p */
    public final void mo31096p(byte[] bArr) {
        Parcel parcel = this.f84847e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: q */
    public final void mo31097q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f84847e, 0);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: r */
    public final void mo31098r(int i10) {
        this.f84847e.writeInt(i10);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: t */
    public final void mo31100t(Parcelable parcelable) {
        this.f84847e.writeParcelable(parcelable, 0);
    }

    @Override // p946x5.AbstractC24911b
    /* JADX INFO: renamed from: u */
    public final void mo31101u(String str) {
        this.f84847e.writeString(str);
    }

    /* JADX INFO: renamed from: w */
    public final void m31103w() {
        int i10 = this.f84851i;
        if (i10 >= 0) {
            int i11 = this.f84846d.get(i10);
            Parcel parcel = this.f84847e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
    }

    public C24912c(Parcel parcel, int i10, int i11, String str, C1199a<String, Method> c1199a, C1199a<String, Method> c1199a2, C1199a<String, Class> c1199a3) {
        super(c1199a, c1199a2, c1199a3);
        this.f84846d = new SparseIntArray();
        this.f84851i = -1;
        this.f84853k = -1;
        this.f84847e = parcel;
        this.f84848f = i10;
        this.f84849g = i11;
        this.f84852j = i10;
        this.f84850h = str;
    }
}
