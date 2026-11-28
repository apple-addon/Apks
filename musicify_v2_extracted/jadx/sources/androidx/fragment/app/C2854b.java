package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC2922u;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C2854b implements Parcelable {
    public static final Parcelable.Creator<C2854b> CREATOR = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f31031H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f31032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f31033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f31034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f31035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f31037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f31039h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f31040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f31041k;
    public final CharSequence l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList<String> f31042x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList<String> f31043y;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C2854b> {
        @Override // android.os.Parcelable.Creator
        public final C2854b createFromParcel(Parcel parcel) {
            return new C2854b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C2854b[] newArray(int i10) {
            return new C2854b[i10];
        }
    }

    public C2854b(C2853a c2853a) {
        int size = c2853a.f30979a.size();
        this.f31032a = new int[size * 6];
        if (!c2853a.f30985g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f31033b = new ArrayList<>(size);
        this.f31034c = new int[size];
        this.f31035d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            S.a aVar = c2853a.f30979a.get(i11);
            int i12 = i10 + 1;
            this.f31032a[i10] = aVar.f30995a;
            ArrayList<String> arrayList = this.f31033b;
            ComponentCallbacksC2867o componentCallbacksC2867o = aVar.f30996b;
            arrayList.add(componentCallbacksC2867o != null ? componentCallbacksC2867o.mWho : null);
            int[] iArr = this.f31032a;
            iArr[i12] = aVar.f30997c ? 1 : 0;
            iArr[i10 + 2] = aVar.f30998d;
            iArr[i10 + 3] = aVar.f30999e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f31000f;
            i10 += 6;
            iArr[i13] = aVar.f31001g;
            this.f31034c[i11] = aVar.f31002h.ordinal();
            this.f31035d[i11] = aVar.f31003i.ordinal();
        }
        this.f31036e = c2853a.f30984f;
        this.f31037f = c2853a.f30987i;
        this.f31038g = c2853a.f31029t;
        this.f31039h = c2853a.f30988j;
        this.f31040j = c2853a.f30989k;
        this.f31041k = c2853a.l;
        this.l = c2853a.f30990m;
        this.f31042x = c2853a.f30991n;
        this.f31043y = c2853a.f30992o;
        this.f31031H = c2853a.f30993p;
    }

    public final void a(C2853a c2853a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f31032a;
            boolean z10 = true;
            if (i10 >= iArr.length) {
                c2853a.f30984f = this.f31036e;
                c2853a.f30987i = this.f31037f;
                c2853a.f30985g = true;
                c2853a.f30988j = this.f31039h;
                c2853a.f30989k = this.f31040j;
                c2853a.l = this.f31041k;
                c2853a.f30990m = this.l;
                c2853a.f30991n = this.f31042x;
                c2853a.f30992o = this.f31043y;
                c2853a.f30993p = this.f31031H;
                return;
            }
            S.a aVar = new S.a();
            int i12 = i10 + 1;
            aVar.f30995a = iArr[i10];
            if (G.M(2)) {
                Objects.toString(c2853a);
                int i13 = iArr[i12];
            }
            aVar.f31002h = AbstractC2922u.b.values()[this.f31034c[i11]];
            aVar.f31003i = AbstractC2922u.b.values()[this.f31035d[i11]];
            int i14 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f30997c = z10;
            int i15 = iArr[i14];
            aVar.f30998d = i15;
            int i16 = iArr[i10 + 3];
            aVar.f30999e = i16;
            int i17 = i10 + 5;
            int i18 = iArr[i10 + 4];
            aVar.f31000f = i18;
            i10 += 6;
            int i19 = iArr[i17];
            aVar.f31001g = i19;
            c2853a.f30980b = i15;
            c2853a.f30981c = i16;
            c2853a.f30982d = i18;
            c2853a.f30983e = i19;
            c2853a.b(aVar);
            i11++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f31032a);
        parcel.writeStringList(this.f31033b);
        parcel.writeIntArray(this.f31034c);
        parcel.writeIntArray(this.f31035d);
        parcel.writeInt(this.f31036e);
        parcel.writeString(this.f31037f);
        parcel.writeInt(this.f31038g);
        parcel.writeInt(this.f31039h);
        TextUtils.writeToParcel(this.f31040j, parcel, 0);
        parcel.writeInt(this.f31041k);
        TextUtils.writeToParcel(this.l, parcel, 0);
        parcel.writeStringList(this.f31042x);
        parcel.writeStringList(this.f31043y);
        parcel.writeInt(this.f31031H ? 1 : 0);
    }

    public C2854b(Parcel parcel) {
        this.f31032a = parcel.createIntArray();
        this.f31033b = parcel.createStringArrayList();
        this.f31034c = parcel.createIntArray();
        this.f31035d = parcel.createIntArray();
        this.f31036e = parcel.readInt();
        this.f31037f = parcel.readString();
        this.f31038g = parcel.readInt();
        this.f31039h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f31040j = (CharSequence) creator.createFromParcel(parcel);
        this.f31041k = parcel.readInt();
        this.l = (CharSequence) creator.createFromParcel(parcel);
        this.f31042x = parcel.createStringArrayList();
        this.f31043y = parcel.createStringArrayList();
        this.f31031H = parcel.readInt() != 0;
    }
}
