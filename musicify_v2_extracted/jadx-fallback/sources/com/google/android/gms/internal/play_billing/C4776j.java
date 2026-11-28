package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4776j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f54114a = 0;

    static {
            java.lang.Class<com.google.android.gms.internal.play_billing.j> r0 = com.google.android.gms.internal.play_billing.C4776j.class
            r0.getClassLoader()
            return
    }

    public C4776j() {
            r0 = this;
            r0.<init>()
            return
    }

    public static android.os.Parcelable a(android.os.Parcel r2) {
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            int r1 = r2.readInt()
            if (r1 != 0) goto La
            r2 = 0
            return r2
        La:
            java.lang.Object r2 = r0.createFromParcel(r2)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            return r2
    }
}
