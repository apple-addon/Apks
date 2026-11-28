package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC9187u;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.fragment.app.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C9010b implements Parcelable {
    public static final Parcelable.Creator<C9010b> CREATOR = new a();

    /* JADX INFO: renamed from: H */
    public final boolean f31492H;

    /* JADX INFO: renamed from: a */
    public final int[] f31493a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> f31494b;

    /* JADX INFO: renamed from: c */
    public final int[] f31495c;

    /* JADX INFO: renamed from: d */
    public final int[] f31496d;

    /* JADX INFO: renamed from: e */
    public final int f31497e;

    /* JADX INFO: renamed from: f */
    public final String f31498f;

    /* JADX INFO: renamed from: g */
    public final int f31499g;

    /* JADX INFO: renamed from: h */
    public final int f31500h;

    /* JADX INFO: renamed from: j */
    public final CharSequence f31501j;

    /* JADX INFO: renamed from: k */
    public final int f31502k;

    /* JADX INFO: renamed from: l */
    public final CharSequence f31503l;

    /* JADX INFO: renamed from: x */
    public final ArrayList<String> f31504x;

    /* JADX INFO: renamed from: y */
    public final ArrayList<String> f31505y;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C9010b> {
        @Override // android.os.Parcelable.Creator
        public final C9010b createFromParcel(Parcel parcel) {
            return new C9010b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C9010b[] newArray(int i10) {
            return new C9010b[i10];
        }
    }

    public C9010b(C9008a c9008a) {
        int size = c9008a.f31439a.size();
        this.f31493a = new int[size * 6];
        if (!c9008a.f31445g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f31494b = new ArrayList<>(size);
        this.f31495c = new int[size];
        this.f31496d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC9000S.a aVar = c9008a.f31439a.get(i11);
            int i12 = i10 + 1;
            this.f31493a[i10] = aVar.f31456a;
            ArrayList<String> arrayList = this.f31494b;
            ComponentCallbacksC9028o componentCallbacksC9028o = aVar.f31457b;
            arrayList.add(componentCallbacksC9028o != null ? componentCallbacksC9028o.mWho : null);
            int[] iArr = this.f31493a;
            iArr[i12] = aVar.f31458c ? 1 : 0;
            iArr[i10 + 2] = aVar.f31459d;
            iArr[i10 + 3] = aVar.f31460e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f31461f;
            i10 += 6;
            iArr[i13] = aVar.f31462g;
            this.f31495c[i11] = aVar.f31463h.ordinal();
            this.f31496d[i11] = aVar.f31464i.ordinal();
        }
        this.f31497e = c9008a.f31444f;
        this.f31498f = c9008a.f31447i;
        this.f31499g = c9008a.f31490t;
        this.f31500h = c9008a.f31448j;
        this.f31501j = c9008a.f31449k;
        this.f31502k = c9008a.f31450l;
        this.f31503l = c9008a.f31451m;
        this.f31504x = c9008a.f31452n;
        this.f31505y = c9008a.f31453o;
        this.f31492H = c9008a.f31454p;
    }

    /* JADX INFO: renamed from: a */
    public final void m12307a(C9008a c9008a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f31493a;
            boolean z10 = true;
            if (i10 >= iArr.length) {
                c9008a.f31444f = this.f31497e;
                c9008a.f31447i = this.f31498f;
                c9008a.f31445g = true;
                c9008a.f31448j = this.f31500h;
                c9008a.f31449k = this.f31501j;
                c9008a.f31450l = this.f31502k;
                c9008a.f31451m = this.f31503l;
                c9008a.f31452n = this.f31504x;
                c9008a.f31453o = this.f31505y;
                c9008a.f31454p = this.f31492H;
                return;
            }
            AbstractC9000S.a aVar = new AbstractC9000S.a();
            int i12 = i10 + 1;
            aVar.f31456a = iArr[i10];
            if (AbstractC8989G.m12151M(2)) {
                Objects.toString(c9008a);
                int i13 = iArr[i12];
            }
            aVar.f31463h = AbstractC9187u.b.values()[this.f31495c[i11]];
            aVar.f31464i = AbstractC9187u.b.values()[this.f31496d[i11]];
            int i14 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f31458c = z10;
            int i15 = iArr[i14];
            aVar.f31459d = i15;
            int i16 = iArr[i10 + 3];
            aVar.f31460e = i16;
            int i17 = i10 + 5;
            int i18 = iArr[i10 + 4];
            aVar.f31461f = i18;
            i10 += 6;
            int i19 = iArr[i17];
            aVar.f31462g = i19;
            c9008a.f31440b = i15;
            c9008a.f31441c = i16;
            c9008a.f31442d = i18;
            c9008a.f31443e = i19;
            c9008a.m12266b(aVar);
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f31493a);
        parcel.writeStringList(this.f31494b);
        parcel.writeIntArray(this.f31495c);
        parcel.writeIntArray(this.f31496d);
        parcel.writeInt(this.f31497e);
        parcel.writeString(this.f31498f);
        parcel.writeInt(this.f31499g);
        parcel.writeInt(this.f31500h);
        TextUtils.writeToParcel(this.f31501j, parcel, 0);
        parcel.writeInt(this.f31502k);
        TextUtils.writeToParcel(this.f31503l, parcel, 0);
        parcel.writeStringList(this.f31504x);
        parcel.writeStringList(this.f31505y);
        parcel.writeInt(this.f31492H ? 1 : 0);
    }

    public C9010b(Parcel parcel) {
        this.f31493a = parcel.createIntArray();
        this.f31494b = parcel.createStringArrayList();
        this.f31495c = parcel.createIntArray();
        this.f31496d = parcel.createIntArray();
        this.f31497e = parcel.readInt();
        this.f31498f = parcel.readString();
        this.f31499g = parcel.readInt();
        this.f31500h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f31501j = (CharSequence) creator.createFromParcel(parcel);
        this.f31502k = parcel.readInt();
        this.f31503l = (CharSequence) creator.createFromParcel(parcel);
        this.f31504x = parcel.createStringArrayList();
        this.f31505y = parcel.createStringArrayList();
        this.f31492H = parcel.readInt() != 0;
    }
}
