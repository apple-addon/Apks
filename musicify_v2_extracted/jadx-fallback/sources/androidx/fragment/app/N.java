package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"BanParcelableUsage"})
public final class N implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.N> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f30949H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f30950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f30951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f30955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30957h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f30958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f30959k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f30960x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f30961y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Parcelable.Creator<androidx.fragment.app.N> {
        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.N createFromParcel(android.os.Parcel r1) {
                r0 = this;
                androidx.fragment.app.N r0 = new androidx.fragment.app.N
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public final androidx.fragment.app.N[] newArray(int r1) {
                r0 = this;
                androidx.fragment.app.N[] r0 = new androidx.fragment.app.N[r1]
                return r0
        }
    }

    static {
            androidx.fragment.app.N$a r0 = new androidx.fragment.app.N$a
            r0.<init>()
            androidx.fragment.app.N.CREATOR = r0
            return
    }

    public N(android.os.Parcel r4) {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = r4.readString()
            r3.f30950a = r0
            java.lang.String r0 = r4.readString()
            r3.f30951b = r0
            int r0 = r4.readInt()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            r3.f30952c = r0
            int r0 = r4.readInt()
            r3.f30953d = r0
            int r0 = r4.readInt()
            r3.f30954e = r0
            java.lang.String r0 = r4.readString()
            r3.f30955f = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L36
            r0 = r2
            goto L37
        L36:
            r0 = r1
        L37:
            r3.f30956g = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L41
            r0 = r2
            goto L42
        L41:
            r0 = r1
        L42:
            r3.f30957h = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L4c
            r0 = r2
            goto L4d
        L4c:
            r0 = r1
        L4d:
            r3.f30958j = r0
            int r0 = r4.readInt()
            if (r0 == 0) goto L57
            r0 = r2
            goto L58
        L57:
            r0 = r1
        L58:
            r3.f30959k = r0
            int r0 = r4.readInt()
            r3.l = r0
            java.lang.String r0 = r4.readString()
            r3.f30960x = r0
            int r0 = r4.readInt()
            r3.f30961y = r0
            int r4 = r4.readInt()
            if (r4 == 0) goto L73
            r1 = r2
        L73:
            r3.f30949H = r1
            return
    }

    public N(androidx.fragment.app.ComponentCallbacksC2867o r2) {
            r1 = this;
            r1.<init>()
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getName()
            r1.f30950a = r0
            java.lang.String r0 = r2.mWho
            r1.f30951b = r0
            boolean r0 = r2.mFromLayout
            r1.f30952c = r0
            int r0 = r2.mFragmentId
            r1.f30953d = r0
            int r0 = r2.mContainerId
            r1.f30954e = r0
            java.lang.String r0 = r2.mTag
            r1.f30955f = r0
            boolean r0 = r2.mRetainInstance
            r1.f30956g = r0
            boolean r0 = r2.mRemoving
            r1.f30957h = r0
            boolean r0 = r2.mDetached
            r1.f30958j = r0
            boolean r0 = r2.mHidden
            r1.f30959k = r0
            androidx.lifecycle.u$b r0 = r2.mMaxState
            int r0 = r0.ordinal()
            r1.l = r0
            java.lang.String r0 = r2.mTargetWho
            r1.f30960x = r0
            int r0 = r2.mTargetRequestCode
            r1.f30961y = r0
            boolean r2 = r2.mUserVisibleHint
            r1.f30949H = r2
            return
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o a(androidx.fragment.app.C2875x r2, java.lang.ClassLoader r3) {
            r1 = this;
            java.lang.String r3 = r1.f30950a
            androidx.fragment.app.o r2 = r2.a(r3)
            java.lang.String r3 = r1.f30951b
            r2.mWho = r3
            boolean r3 = r1.f30952c
            r2.mFromLayout = r3
            r3 = 1
            r2.mRestored = r3
            int r3 = r1.f30953d
            r2.mFragmentId = r3
            int r3 = r1.f30954e
            r2.mContainerId = r3
            java.lang.String r3 = r1.f30955f
            r2.mTag = r3
            boolean r3 = r1.f30956g
            r2.mRetainInstance = r3
            boolean r3 = r1.f30957h
            r2.mRemoving = r3
            boolean r3 = r1.f30958j
            r2.mDetached = r3
            boolean r3 = r1.f30959k
            r2.mHidden = r3
            androidx.lifecycle.u$b[] r3 = androidx.lifecycle.AbstractC2922u.b.values()
            int r0 = r1.l
            r3 = r3[r0]
            r2.mMaxState = r3
            java.lang.String r3 = r1.f30960x
            r2.mTargetWho = r3
            int r3 = r1.f30961y
            r2.mTargetRequestCode = r3
            boolean r1 = r1.f30949H
            r2.mUserVisibleHint = r1
            return r2
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            java.lang.String r1 = "FragmentState{"
            r0.append(r1)
            java.lang.String r1 = r3.f30950a
            r0.append(r1)
            java.lang.String r1 = " ("
            r0.append(r1)
            java.lang.String r1 = r3.f30951b
            r0.append(r1)
            java.lang.String r1 = ")}:"
            r0.append(r1)
            boolean r1 = r3.f30952c
            if (r1 == 0) goto L29
            java.lang.String r1 = " fromLayout"
            r0.append(r1)
        L29:
            int r1 = r3.f30954e
            if (r1 == 0) goto L39
            java.lang.String r2 = " id=0x"
            r0.append(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
        L39:
            java.lang.String r1 = r3.f30955f
            if (r1 == 0) goto L4b
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L4b
            java.lang.String r2 = " tag="
            r0.append(r2)
            r0.append(r1)
        L4b:
            boolean r1 = r3.f30956g
            if (r1 == 0) goto L54
            java.lang.String r1 = " retainInstance"
            r0.append(r1)
        L54:
            boolean r1 = r3.f30957h
            if (r1 == 0) goto L5d
            java.lang.String r1 = " removing"
            r0.append(r1)
        L5d:
            boolean r1 = r3.f30958j
            if (r1 == 0) goto L66
            java.lang.String r1 = " detached"
            r0.append(r1)
        L66:
            boolean r1 = r3.f30959k
            if (r1 == 0) goto L6f
            java.lang.String r1 = " hidden"
            r0.append(r1)
        L6f:
            java.lang.String r1 = r3.f30960x
            if (r1 == 0) goto L85
            java.lang.String r2 = " targetWho="
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = " targetRequestCode="
            r0.append(r1)
            int r1 = r3.f30961y
            r0.append(r1)
        L85:
            boolean r3 = r3.f30949H
            if (r3 == 0) goto L8e
            java.lang.String r3 = " userVisibleHint"
            r0.append(r3)
        L8e:
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.f30950a
            r1.writeString(r2)
            java.lang.String r2 = r0.f30951b
            r1.writeString(r2)
            boolean r2 = r0.f30952c
            r1.writeInt(r2)
            int r2 = r0.f30953d
            r1.writeInt(r2)
            int r2 = r0.f30954e
            r1.writeInt(r2)
            java.lang.String r2 = r0.f30955f
            r1.writeString(r2)
            boolean r2 = r0.f30956g
            r1.writeInt(r2)
            boolean r2 = r0.f30957h
            r1.writeInt(r2)
            boolean r2 = r0.f30958j
            r1.writeInt(r2)
            boolean r2 = r0.f30959k
            r1.writeInt(r2)
            int r2 = r0.l
            r1.writeInt(r2)
            java.lang.String r2 = r0.f30960x
            r1.writeString(r2)
            int r2 = r0.f30961y
            r1.writeInt(r2)
            boolean r0 = r0.f30949H
            r1.writeInt(r0)
            return
    }
}
