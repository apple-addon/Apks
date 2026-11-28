package com.google.android.gms.common.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.annotation.KeepName
public final class BinderWrapper implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.BinderWrapper> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.IBinder f52843a;

    static {
            ne.X r0 = new ne.X
            r0.<init>()
            com.google.android.gms.common.internal.BinderWrapper.CREATOR = r0
            return
    }

    public /* synthetic */ BinderWrapper(android.os.Parcel r1) {
            r0 = this;
            r0.<init>()
            android.os.IBinder r1 = r1.readStrongBinder()
            r0.f52843a = r1
            return
    }

    public BinderWrapper(p146ge.I r1) {
            r0 = this;
            r0.<init>()
            r0.f52843a = r1
            return
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            android.os.IBinder r0 = r0.f52843a
            r1.writeStrongBinder(r0)
            return
    }
}
