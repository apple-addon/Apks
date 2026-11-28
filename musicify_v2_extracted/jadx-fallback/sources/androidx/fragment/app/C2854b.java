package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class C2854b implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.C2854b> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f31031H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f31032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.String> f31033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f31034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f31035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f31037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f31039h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.CharSequence f31040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f31041k;
    public final java.lang.CharSequence l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.String> f31042x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.String> f31043y;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<androidx.fragment.app.C2854b> {
        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.C2854b createFromParcel(android.os.Parcel r1) {
                r0 = this;
                androidx.fragment.app.b r0 = new androidx.fragment.app.b
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.C2854b[] newArray(int r1) {
                r0 = this;
                androidx.fragment.app.b[] r0 = new androidx.fragment.app.C2854b[r1]
                return r0
        }
    }

    static {
            androidx.fragment.app.b$a r0 = new androidx.fragment.app.b$a
            r0.<init>()
            androidx.fragment.app.C2854b.CREATOR = r0
            return
    }

    public C2854b(android.os.Parcel r3) {
            r2 = this;
            r2.<init>()
            int[] r0 = r3.createIntArray()
            r2.f31032a = r0
            java.util.ArrayList r0 = r3.createStringArrayList()
            r2.f31033b = r0
            int[] r0 = r3.createIntArray()
            r2.f31034c = r0
            int[] r0 = r3.createIntArray()
            r2.f31035d = r0
            int r0 = r3.readInt()
            r2.f31036e = r0
            java.lang.String r0 = r3.readString()
            r2.f31037f = r0
            int r0 = r3.readInt()
            r2.f31038g = r0
            int r0 = r3.readInt()
            r2.f31039h = r0
            android.os.Parcelable$Creator r0 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
            java.lang.Object r1 = r0.createFromParcel(r3)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2.f31040j = r1
            int r1 = r3.readInt()
            r2.f31041k = r1
            java.lang.Object r0 = r0.createFromParcel(r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2.l = r0
            java.util.ArrayList r0 = r3.createStringArrayList()
            r2.f31042x = r0
            java.util.ArrayList r0 = r3.createStringArrayList()
            r2.f31043y = r0
            int r3 = r3.readInt()
            if (r3 == 0) goto L5f
            r3 = 1
            goto L60
        L5f:
            r3 = 0
        L60:
            r2.f31031H = r3
            return
    }

    public C2854b(androidx.fragment.app.C2853a r9) {
            r8 = this;
            r8.<init>()
            java.util.ArrayList<androidx.fragment.app.S$a> r0 = r9.f30979a
            int r0 = r0.size()
            int r1 = r0 * 6
            int[] r1 = new int[r1]
            r8.f31032a = r1
            boolean r1 = r9.f30985g
            if (r1 == 0) goto La3
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r8.f31033b = r1
            int[] r1 = new int[r0]
            r8.f31034c = r1
            int[] r1 = new int[r0]
            r8.f31035d = r1
            r1 = 0
            r2 = r1
        L24:
            if (r1 >= r0) goto L7a
            java.util.ArrayList<androidx.fragment.app.S$a> r3 = r9.f30979a
            java.lang.Object r3 = r3.get(r1)
            androidx.fragment.app.S$a r3 = (androidx.fragment.app.S.a) r3
            int[] r4 = r8.f31032a
            int r5 = r2 + 1
            int r6 = r3.f30995a
            r4[r2] = r6
            java.util.ArrayList<java.lang.String> r4 = r8.f31033b
            androidx.fragment.app.o r6 = r3.f30996b
            if (r6 == 0) goto L3f
            java.lang.String r6 = r6.mWho
            goto L40
        L3f:
            r6 = 0
        L40:
            r4.add(r6)
            int[] r4 = r8.f31032a
            int r6 = r2 + 2
            boolean r7 = r3.f30997c
            r4[r5] = r7
            int r5 = r2 + 3
            int r7 = r3.f30998d
            r4[r6] = r7
            int r6 = r2 + 4
            int r7 = r3.f30999e
            r4[r5] = r7
            int r5 = r2 + 5
            int r7 = r3.f31000f
            r4[r6] = r7
            int r2 = r2 + 6
            int r6 = r3.f31001g
            r4[r5] = r6
            int[] r4 = r8.f31034c
            androidx.lifecycle.u$b r5 = r3.f31002h
            int r5 = r5.ordinal()
            r4[r1] = r5
            int[] r4 = r8.f31035d
            androidx.lifecycle.u$b r3 = r3.f31003i
            int r3 = r3.ordinal()
            r4[r1] = r3
            int r1 = r1 + 1
            goto L24
        L7a:
            int r0 = r9.f30984f
            r8.f31036e = r0
            java.lang.String r0 = r9.f30987i
            r8.f31037f = r0
            int r0 = r9.f31029t
            r8.f31038g = r0
            int r0 = r9.f30988j
            r8.f31039h = r0
            java.lang.CharSequence r0 = r9.f30989k
            r8.f31040j = r0
            int r0 = r9.l
            r8.f31041k = r0
            java.lang.CharSequence r0 = r9.f30990m
            r8.l = r0
            java.util.ArrayList<java.lang.String> r0 = r9.f30991n
            r8.f31042x = r0
            java.util.ArrayList<java.lang.String> r0 = r9.f30992o
            r8.f31043y = r0
            boolean r9 = r9.f30993p
            r8.f31031H = r9
            return
        La3:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Not on back stack"
            r8.<init>(r9)
            throw r8
    }

    public final void a(androidx.fragment.app.C2853a r10) {
            r9 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int[] r3 = r9.f31032a
            int r4 = r3.length
            r5 = 1
            if (r1 >= r4) goto L68
            androidx.fragment.app.S$a r4 = new androidx.fragment.app.S$a
            r4.<init>()
            int r6 = r1 + 1
            r7 = r3[r1]
            r4.f30995a = r7
            r7 = 2
            boolean r7 = androidx.fragment.app.G.M(r7)
            if (r7 == 0) goto L20
            java.util.Objects.toString(r10)
            r7 = r3[r6]
        L20:
            androidx.lifecycle.u$b[] r7 = androidx.lifecycle.AbstractC2922u.b.values()
            int[] r8 = r9.f31034c
            r8 = r8[r2]
            r7 = r7[r8]
            r4.f31002h = r7
            androidx.lifecycle.u$b[] r7 = androidx.lifecycle.AbstractC2922u.b.values()
            int[] r8 = r9.f31035d
            r8 = r8[r2]
            r7 = r7[r8]
            r4.f31003i = r7
            int r7 = r1 + 2
            r6 = r3[r6]
            if (r6 == 0) goto L3f
            goto L40
        L3f:
            r5 = r0
        L40:
            r4.f30997c = r5
            int r5 = r1 + 3
            r6 = r3[r7]
            r4.f30998d = r6
            int r7 = r1 + 4
            r5 = r3[r5]
            r4.f30999e = r5
            int r8 = r1 + 5
            r7 = r3[r7]
            r4.f31000f = r7
            int r1 = r1 + 6
            r3 = r3[r8]
            r4.f31001g = r3
            r10.f30980b = r6
            r10.f30981c = r5
            r10.f30982d = r7
            r10.f30983e = r3
            r10.b(r4)
            int r2 = r2 + 1
            goto L3
        L68:
            int r0 = r9.f31036e
            r10.f30984f = r0
            java.lang.String r0 = r9.f31037f
            r10.f30987i = r0
            r10.f30985g = r5
            int r0 = r9.f31039h
            r10.f30988j = r0
            java.lang.CharSequence r0 = r9.f31040j
            r10.f30989k = r0
            int r0 = r9.f31041k
            r10.l = r0
            java.lang.CharSequence r0 = r9.l
            r10.f30990m = r0
            java.util.ArrayList<java.lang.String> r0 = r9.f31042x
            r10.f30991n = r0
            java.util.ArrayList<java.lang.String> r0 = r9.f31043y
            r10.f30992o = r0
            boolean r9 = r9.f31031H
            r10.f30993p = r9
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            int[] r3 = r1.f31032a
            r2.writeIntArray(r3)
            java.util.ArrayList<java.lang.String> r3 = r1.f31033b
            r2.writeStringList(r3)
            int[] r3 = r1.f31034c
            r2.writeIntArray(r3)
            int[] r3 = r1.f31035d
            r2.writeIntArray(r3)
            int r3 = r1.f31036e
            r2.writeInt(r3)
            java.lang.String r3 = r1.f31037f
            r2.writeString(r3)
            int r3 = r1.f31038g
            r2.writeInt(r3)
            int r3 = r1.f31039h
            r2.writeInt(r3)
            java.lang.CharSequence r3 = r1.f31040j
            r0 = 0
            android.text.TextUtils.writeToParcel(r3, r2, r0)
            int r3 = r1.f31041k
            r2.writeInt(r3)
            java.lang.CharSequence r3 = r1.l
            android.text.TextUtils.writeToParcel(r3, r2, r0)
            java.util.ArrayList<java.lang.String> r3 = r1.f31042x
            r2.writeStringList(r3)
            java.util.ArrayList<java.lang.String> r3 = r1.f31043y
            r2.writeStringList(r3)
            boolean r1 = r1.f31031H
            r2.writeInt(r1)
            return
    }
}
