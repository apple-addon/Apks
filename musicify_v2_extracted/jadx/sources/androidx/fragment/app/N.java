package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC2922u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f30949H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30955f;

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
    public final String f30960x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f30961y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<N> {
        @Override // android.os.Parcelable.Creator
        public final N createFromParcel(Parcel parcel) {
            return new N(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final N[] newArray(int i10) {
            return new N[i10];
        }
    }

    public N(ComponentCallbacksC2867o componentCallbacksC2867o) {
        this.f30950a = componentCallbacksC2867o.getClass().getName();
        this.f30951b = componentCallbacksC2867o.mWho;
        this.f30952c = componentCallbacksC2867o.mFromLayout;
        this.f30953d = componentCallbacksC2867o.mFragmentId;
        this.f30954e = componentCallbacksC2867o.mContainerId;
        this.f30955f = componentCallbacksC2867o.mTag;
        this.f30956g = componentCallbacksC2867o.mRetainInstance;
        this.f30957h = componentCallbacksC2867o.mRemoving;
        this.f30958j = componentCallbacksC2867o.mDetached;
        this.f30959k = componentCallbacksC2867o.mHidden;
        this.l = componentCallbacksC2867o.mMaxState.ordinal();
        this.f30960x = componentCallbacksC2867o.mTargetWho;
        this.f30961y = componentCallbacksC2867o.mTargetRequestCode;
        this.f30949H = componentCallbacksC2867o.mUserVisibleHint;
    }

    public final ComponentCallbacksC2867o a(C2875x c2875x, ClassLoader classLoader) {
        ComponentCallbacksC2867o componentCallbacksC2867oA = c2875x.a(this.f30950a);
        componentCallbacksC2867oA.mWho = this.f30951b;
        componentCallbacksC2867oA.mFromLayout = this.f30952c;
        componentCallbacksC2867oA.mRestored = true;
        componentCallbacksC2867oA.mFragmentId = this.f30953d;
        componentCallbacksC2867oA.mContainerId = this.f30954e;
        componentCallbacksC2867oA.mTag = this.f30955f;
        componentCallbacksC2867oA.mRetainInstance = this.f30956g;
        componentCallbacksC2867oA.mRemoving = this.f30957h;
        componentCallbacksC2867oA.mDetached = this.f30958j;
        componentCallbacksC2867oA.mHidden = this.f30959k;
        componentCallbacksC2867oA.mMaxState = AbstractC2922u.b.values()[this.l];
        componentCallbacksC2867oA.mTargetWho = this.f30960x;
        componentCallbacksC2867oA.mTargetRequestCode = this.f30961y;
        componentCallbacksC2867oA.mUserVisibleHint = this.f30949H;
        return componentCallbacksC2867oA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f30950a);
        sb2.append(" (");
        sb2.append(this.f30951b);
        sb2.append(")}:");
        if (this.f30952c) {
            sb2.append(" fromLayout");
        }
        int i10 = this.f30954e;
        if (i10 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i10));
        }
        String str = this.f30955f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f30956g) {
            sb2.append(" retainInstance");
        }
        if (this.f30957h) {
            sb2.append(" removing");
        }
        if (this.f30958j) {
            sb2.append(" detached");
        }
        if (this.f30959k) {
            sb2.append(" hidden");
        }
        String str2 = this.f30960x;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f30961y);
        }
        if (this.f30949H) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f30950a);
        parcel.writeString(this.f30951b);
        parcel.writeInt(this.f30952c ? 1 : 0);
        parcel.writeInt(this.f30953d);
        parcel.writeInt(this.f30954e);
        parcel.writeString(this.f30955f);
        parcel.writeInt(this.f30956g ? 1 : 0);
        parcel.writeInt(this.f30957h ? 1 : 0);
        parcel.writeInt(this.f30958j ? 1 : 0);
        parcel.writeInt(this.f30959k ? 1 : 0);
        parcel.writeInt(this.l);
        parcel.writeString(this.f30960x);
        parcel.writeInt(this.f30961y);
        parcel.writeInt(this.f30949H ? 1 : 0);
    }

    public N(Parcel parcel) {
        this.f30950a = parcel.readString();
        this.f30951b = parcel.readString();
        this.f30952c = parcel.readInt() != 0;
        this.f30953d = parcel.readInt();
        this.f30954e = parcel.readInt();
        this.f30955f = parcel.readString();
        this.f30956g = parcel.readInt() != 0;
        this.f30957h = parcel.readInt() != 0;
        this.f30958j = parcel.readInt() != 0;
        this.f30959k = parcel.readInt() != 0;
        this.l = parcel.readInt();
        this.f30960x = parcel.readString();
        this.f30961y = parcel.readInt();
        this.f30949H = parcel.readInt() != 0;
    }
}
