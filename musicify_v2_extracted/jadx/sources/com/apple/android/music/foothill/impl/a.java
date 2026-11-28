package com.apple.android.music.foothill.impl;

import com.apple.android.music.foothill.javanative.ADIInterface;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f43102a;

    public final S8.a a(long j10) {
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        BytePointer bytePointer2 = new BytePointer();
        IntPointer intPointer2 = new IntPointer(1);
        ADIInterface.Companion companion = ADIInterface.f43113a;
        H1.a.n(companion.ADIOTPRequest(j10, bytePointer, intPointer, bytePointer2, intPointer2));
        S8.a aVar = new S8.a(Pb.e.f(bytePointer, intPointer.get()), Pb.e.f(bytePointer2, intPointer2.get()));
        companion.ADIStorageDispose(bytePointer);
        companion.ADIStorageDispose(bytePointer2);
        return aVar;
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        Integer num = this.f43102a;
        if (num == null) {
            H1.a.m(R8.a.SessionInvalid, null);
            throw null;
        }
        H1.a.n(ADIInterface.f43113a.ADIProvisioningEnd(num.intValue(), bArr, bArr.length, bArr2, bArr2.length));
    }

    public final void c(long j10) {
        H1.a.n(ADIInterface.f43113a.ADIProvisioningErase(j10));
    }

    public final void d() {
        Integer num = this.f43102a;
        if (num != null) {
            H1.a.n(ADIInterface.f43113a.ADIProvisioningSessionDestroy(num.intValue()));
            this.f43102a = null;
        }
    }

    public final byte[] e(long j10, byte[] bArr) {
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        IntPointer intPointer2 = new IntPointer(1);
        ADIInterface.Companion companion = ADIInterface.f43113a;
        H1.a.n(companion.ADIProvisioningStart(j10, bArr, bArr.length, bytePointer, intPointer, intPointer2));
        this.f43102a = Integer.valueOf(intPointer2.get());
        byte[] bArrF = Pb.e.f(bytePointer, intPointer.get());
        companion.ADIStorageDispose(bytePointer);
        return bArrF;
    }
}
