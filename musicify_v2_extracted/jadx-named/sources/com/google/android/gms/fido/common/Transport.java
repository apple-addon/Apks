package com.google.android.gms.fido.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p118F9.C1364j;
import p206Je.C2882Q;
import p206Je.InterfaceC2883S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum Transport implements ReflectedParcelable {
    BLUETOOTH_CLASSIC("bt"),
    BLUETOOTH_LOW_ENERGY("ble"),
    NFC("nfc"),
    USB("usb"),
    INTERNAL("internal"),
    HYBRID("cable"),
    HYBRID_V2("hybrid");

    public static final Parcelable.Creator<Transport> CREATOR = new C16490a();
    private final String zzc;

    /* JADX INFO: renamed from: com.google.android.gms.fido.common.Transport$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16489a extends Exception {
    }

    Transport(String str) {
        this.zzc = str;
    }

    /* JADX INFO: renamed from: a */
    public static Transport m20365a(String str) throws C16489a {
        if (str.equals("hybrid")) {
            ((InterfaceC2883S) C2882Q.f9458b.f9459a.f9468a).mo4728a();
            throw null;
        }
        for (Transport transport : values()) {
            if (str.equals(transport.zzc)) {
                return transport;
            }
        }
        throw new C16489a(C1364j.m2297c("Transport ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.zzc);
    }
}
