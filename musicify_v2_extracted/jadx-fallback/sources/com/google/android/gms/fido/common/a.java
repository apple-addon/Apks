package com.google.android.gms.fido.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel r1) {
            r0 = this;
            java.lang.String r0 = r1.readString()
            com.google.android.gms.fido.common.Transport r0 = com.google.android.gms.fido.common.Transport.a(r0)     // Catch: com.google.android.gms.fido.common.Transport.a -> L9
            return r0
        L9:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int r1) {
            r0 = this;
            com.google.android.gms.fido.common.Transport[] r0 = new com.google.android.gms.fido.common.Transport[r1]
            return r0
    }
}
