package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC9187u;

/* JADX INFO: renamed from: androidx.fragment.app.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C8996N implements Parcelable {
    public static final Parcelable.Creator<C8996N> CREATOR = new a();

    /* JADX INFO: renamed from: H */
    public final boolean f31408H;

    /* JADX INFO: renamed from: a */
    public final String f31409a;

    /* JADX INFO: renamed from: b */
    public final String f31410b;

    /* JADX INFO: renamed from: c */
    public final boolean f31411c;

    /* JADX INFO: renamed from: d */
    public final int f31412d;

    /* JADX INFO: renamed from: e */
    public final int f31413e;

    /* JADX INFO: renamed from: f */
    public final String f31414f;

    /* JADX INFO: renamed from: g */
    public final boolean f31415g;

    /* JADX INFO: renamed from: h */
    public final boolean f31416h;

    /* JADX INFO: renamed from: j */
    public final boolean f31417j;

    /* JADX INFO: renamed from: k */
    public final boolean f31418k;

    /* JADX INFO: renamed from: l */
    public final int f31419l;

    /* JADX INFO: renamed from: x */
    public final String f31420x;

    /* JADX INFO: renamed from: y */
    public final int f31421y;

    /* JADX INFO: renamed from: androidx.fragment.app.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Parcelable.Creator<C8996N> {
        @Override // android.os.Parcelable.Creator
        public final C8996N createFromParcel(Parcel parcel) {
            return new C8996N(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final C8996N[] newArray(int i10) {
            return new C8996N[i10];
        }
    }

    public C8996N(ComponentCallbacksC9028o componentCallbacksC9028o) {
        this.f31409a = componentCallbacksC9028o.getClass().getName();
        this.f31410b = componentCallbacksC9028o.mWho;
        this.f31411c = componentCallbacksC9028o.mFromLayout;
        this.f31412d = componentCallbacksC9028o.mFragmentId;
        this.f31413e = componentCallbacksC9028o.mContainerId;
        this.f31414f = componentCallbacksC9028o.mTag;
        this.f31415g = componentCallbacksC9028o.mRetainInstance;
        this.f31416h = componentCallbacksC9028o.mRemoving;
        this.f31417j = componentCallbacksC9028o.mDetached;
        this.f31418k = componentCallbacksC9028o.mHidden;
        this.f31419l = componentCallbacksC9028o.mMaxState.ordinal();
        this.f31420x = componentCallbacksC9028o.mTargetWho;
        this.f31421y = componentCallbacksC9028o.mTargetRequestCode;
        this.f31408H = componentCallbacksC9028o.mUserVisibleHint;
    }

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacksC9028o m12243a(C9037x c9037x, ClassLoader classLoader) {
        ComponentCallbacksC9028o componentCallbacksC9028oMo12219a = c9037x.mo12219a(this.f31409a);
        componentCallbacksC9028oMo12219a.mWho = this.f31410b;
        componentCallbacksC9028oMo12219a.mFromLayout = this.f31411c;
        componentCallbacksC9028oMo12219a.mRestored = true;
        componentCallbacksC9028oMo12219a.mFragmentId = this.f31412d;
        componentCallbacksC9028oMo12219a.mContainerId = this.f31413e;
        componentCallbacksC9028oMo12219a.mTag = this.f31414f;
        componentCallbacksC9028oMo12219a.mRetainInstance = this.f31415g;
        componentCallbacksC9028oMo12219a.mRemoving = this.f31416h;
        componentCallbacksC9028oMo12219a.mDetached = this.f31417j;
        componentCallbacksC9028oMo12219a.mHidden = this.f31418k;
        componentCallbacksC9028oMo12219a.mMaxState = AbstractC9187u.b.values()[this.f31419l];
        componentCallbacksC9028oMo12219a.mTargetWho = this.f31420x;
        componentCallbacksC9028oMo12219a.mTargetRequestCode = this.f31421y;
        componentCallbacksC9028oMo12219a.mUserVisibleHint = this.f31408H;
        return componentCallbacksC9028oMo12219a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f31409a);
        sb2.append(" (");
        sb2.append(this.f31410b);
        sb2.append(")}:");
        if (this.f31411c) {
            sb2.append(" fromLayout");
        }
        int i10 = this.f31413e;
        if (i10 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i10));
        }
        String str = this.f31414f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f31415g) {
            sb2.append(" retainInstance");
        }
        if (this.f31416h) {
            sb2.append(" removing");
        }
        if (this.f31417j) {
            sb2.append(" detached");
        }
        if (this.f31418k) {
            sb2.append(" hidden");
        }
        String str2 = this.f31420x;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f31421y);
        }
        if (this.f31408H) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f31409a);
        parcel.writeString(this.f31410b);
        parcel.writeInt(this.f31411c ? 1 : 0);
        parcel.writeInt(this.f31412d);
        parcel.writeInt(this.f31413e);
        parcel.writeString(this.f31414f);
        parcel.writeInt(this.f31415g ? 1 : 0);
        parcel.writeInt(this.f31416h ? 1 : 0);
        parcel.writeInt(this.f31417j ? 1 : 0);
        parcel.writeInt(this.f31418k ? 1 : 0);
        parcel.writeInt(this.f31419l);
        parcel.writeString(this.f31420x);
        parcel.writeInt(this.f31421y);
        parcel.writeInt(this.f31408H ? 1 : 0);
    }

    public C8996N(Parcel parcel) {
        this.f31409a = parcel.readString();
        this.f31410b = parcel.readString();
        this.f31411c = parcel.readInt() != 0;
        this.f31412d = parcel.readInt();
        this.f31413e = parcel.readInt();
        this.f31414f = parcel.readString();
        this.f31415g = parcel.readInt() != 0;
        this.f31416h = parcel.readInt() != 0;
        this.f31417j = parcel.readInt() != 0;
        this.f31418k = parcel.readInt() != 0;
        this.f31419l = parcel.readInt();
        this.f31420x = parcel.readString();
        this.f31421y = parcel.readInt();
        this.f31408H = parcel.readInt() != 0;
    }
}
