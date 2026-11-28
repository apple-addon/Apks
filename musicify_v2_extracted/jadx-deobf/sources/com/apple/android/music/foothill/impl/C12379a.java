package com.apple.android.music.foothill.impl;

import com.apple.android.music.foothill.javanative.ADIInterface;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import p152H1.C1865a;
import p326Pb.C4603e;
import p365R8.EnumC5042a;
import p386S8.C5752a;

/* JADX INFO: renamed from: com.apple.android.music.foothill.impl.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12379a {

    /* JADX INFO: renamed from: a */
    public Integer f44316a;

    /* JADX INFO: renamed from: a */
    public final C5752a m16337a(long j10) {
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        BytePointer bytePointer2 = new BytePointer();
        IntPointer intPointer2 = new IntPointer(1);
        ADIInterface.Companion companion = ADIInterface.f44327a;
        C1865a.m3098n(companion.ADIOTPRequest(j10, bytePointer, intPointer, bytePointer2, intPointer2));
        C5752a c5752a = new C5752a(C4603e.m6905f(bytePointer, intPointer.get()), C4603e.m6905f(bytePointer2, intPointer2.get()));
        companion.ADIStorageDispose(bytePointer);
        companion.ADIStorageDispose(bytePointer2);
        return c5752a;
    }

    /* JADX INFO: renamed from: b */
    public final void m16338b(byte[] bArr, byte[] bArr2) {
        Integer num = this.f44316a;
        if (num == null) {
            C1865a.m3097m(EnumC5042a.SessionInvalid, null);
            throw null;
        }
        C1865a.m3098n(ADIInterface.f44327a.ADIProvisioningEnd(num.intValue(), bArr, bArr.length, bArr2, bArr2.length));
    }

    /* JADX INFO: renamed from: c */
    public final void m16339c(long j10) {
        C1865a.m3098n(ADIInterface.f44327a.ADIProvisioningErase(j10));
    }

    /* JADX INFO: renamed from: d */
    public final void m16340d() {
        Integer num = this.f44316a;
        if (num != null) {
            C1865a.m3098n(ADIInterface.f44327a.ADIProvisioningSessionDestroy(num.intValue()));
            this.f44316a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m16341e(long j10, byte[] bArr) {
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        IntPointer intPointer2 = new IntPointer(1);
        ADIInterface.Companion companion = ADIInterface.f44327a;
        C1865a.m3098n(companion.ADIProvisioningStart(j10, bArr, bArr.length, bytePointer, intPointer, intPointer2));
        this.f44316a = Integer.valueOf(intPointer2.get());
        byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
        companion.ADIStorageDispose(bytePointer);
        return bArrM6905f;
    }
}
