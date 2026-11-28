package com.apple.android.music.foothill.impl;

import S8.f;
import com.apple.android.music.foothill.javanative.FPDeleteContentInfo;
import com.apple.android.music.foothill.javanative.FPSAPContextRef;
import com.apple.android.music.foothill.javanative.FPSubscriptionInfo;
import com.apple.android.music.foothill.javanative.FairPlayHWInfo;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p139g7.d f43108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FPSAPContextRef f43109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FairPlayHWInfo f43110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f43112e;

    public e(String str, p139g7.d connector) {
        l.g(connector, "connector");
        this.f43108a = connector;
        f();
    }

    public final ArrayList a() {
        int iH = h();
        FPSubscriptionInfo fPSubscriptionInfo = new FPSubscriptionInfo();
        IntPointer intPointer = new IntPointer(0);
        H1.a.n(FootHillPublic.INSTANCE.FairPlayGetSubscriptionStatus(iH, fPSubscriptionInfo, intPointer));
        if (fPSubscriptionInfo.isNull()) {
            H1.a.m(R8.a.Failed, "FairPlayGetSubscriptionStatus returned null (" + iH + ")");
            throw null;
        }
        int i10 = intPointer.get();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            Pointer pointerPosition = fPSubscriptionInfo.position(i11);
            l.e(pointerPosition, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
            FPSubscriptionInfo fPSubscriptionInfo2 = (FPSubscriptionInfo) pointerPosition;
            arrayList.add(new f(fPSubscriptionInfo2.getAccountID(), fPSubscriptionInfo2.getState()));
        }
        Pointer pointerPosition2 = fPSubscriptionInfo.position(0L);
        l.e(pointerPosition2, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
        H1.a.n(FootHillPublic.INSTANCE.FairPlayDisposeStorage(fPSubscriptionInfo));
        return arrayList;
    }

    public final Integer b() {
        Integer num = this.f43112e;
        Integer numValueOf = null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (FootHillPublic.INSTANCE.FairPlayIsValidContext(iIntValue) == 0) {
                numValueOf = Integer.valueOf(iIntValue);
            }
        }
        if (numValueOf != null) {
            return Integer.valueOf(numValueOf.intValue());
        }
        c();
        return this.f43112e;
    }

    public final void c() {
        FairPlayHWInfo fairPlayHWInfo = new FairPlayHWInfo();
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlayGetGUID(fairPlayHWInfo));
        String absolutePath = this.f43108a.b().getAbsolutePath();
        IntPointer intPointer = new IntPointer(1);
        l.d(absolutePath);
        H1.a.n(companion.FairPlayInitContext(null, fairPlayHWInfo, absolutePath, intPointer));
        fairPlayHWInfo.deallocate();
        this.f43112e = Integer.valueOf(intPointer.get());
    }

    public final void d(byte[] bytes) {
        l.g(bytes, "bytes");
        FPDeleteContentInfo fPDeleteContentInfo = new FPDeleteContentInfo();
        IntPointer intPointer = new IntPointer(1);
        int iH = h();
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlayImportKeybagWithContentDeletion(iH, bytes, bytes.length, fPDeleteContentInfo, intPointer));
        if (!fPDeleteContentInfo.isNull()) {
            H1.a.n(companion.FairPlayDisposeStorage(fPDeleteContentInfo));
        }
        companion.FairPlayDisposeStorage(fPDeleteContentInfo);
    }

    public final List<f> e(byte[] bArr) {
        int iH = h();
        FPSubscriptionInfo fPSubscriptionInfo = new FPSubscriptionInfo();
        IntPointer intPointer = new IntPointer(0);
        H1.a.n(FootHillPublic.INSTANCE.FairPlayImportSubscriptionBag(iH, bArr, bArr.length, fPSubscriptionInfo, intPointer));
        if (fPSubscriptionInfo.isNull()) {
            return x.f36258a;
        }
        int i10 = intPointer.get();
        ArrayList<f> arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            Pointer pointerPosition = fPSubscriptionInfo.position(i11);
            l.e(pointerPosition, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
            FPSubscriptionInfo fPSubscriptionInfo2 = (FPSubscriptionInfo) pointerPosition;
            arrayList.add(new f(fPSubscriptionInfo2.getAccountID(), fPSubscriptionInfo2.getState()));
        }
        Pointer pointerPosition2 = fPSubscriptionInfo.position(0L);
        l.e(pointerPosition2, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
        H1.a.n(FootHillPublic.INSTANCE.FairPlayDisposeStorage(fPSubscriptionInfo));
        arrayList.size();
        for (f fVar : arrayList) {
            long j10 = fVar.f19184a;
            int i12 = fVar.f19185b;
            if (i12 != 0 && i12 == 1) {
            }
        }
        return arrayList;
    }

    public final void f() {
        FairPlayHWInfo fairPlayHWInfo = new FairPlayHWInfo();
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlayGetGUID(fairPlayHWInfo));
        FPSAPContextRef fPSAPContextRef = new FPSAPContextRef();
        H1.a.n(companion.FairPlaySAPInit(fPSAPContextRef, fairPlayHWInfo));
        this.f43110c = fairPlayHWInfo;
        this.f43109b = fPSAPContextRef;
        c();
    }

    public final byte[] g(int i10, long j10) {
        int iH = h();
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlayGenerateKeybagRequestWithTransactionType(iH, j10, 0, i10, bytePointer, intPointer));
        byte[] bArr = (byte[]) Pb.e.f(bytePointer, intPointer.get()).clone();
        companion.FairPlayDisposeStorage(bytePointer);
        return bArr;
    }

    public final int h() {
        Integer numB = b();
        if (numB != null) {
            return numB.intValue();
        }
        throw new R8.b(R8.a.Failed, "Can not create a context identifier.", null, null, 12);
    }

    public final byte[] i(byte[] dataToSign) {
        l.g(dataToSign, "dataToSign");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlaySAPSign(this.f43109b, dataToSign, dataToSign.length, bytePointer, intPointer));
        byte[] bArrF = Pb.e.f(bytePointer, intPointer.get());
        companion.FairPlayDisposeStorage(bytePointer);
        return bArrF;
    }

    public final byte[] j(long j10, byte[] bArr, int i10) {
        int iH = h();
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(0);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        H1.a.n(companion.FairPlayGenerateSubscriptionBagRequest(iH, j10, i10, bArr, bArr.length, bytePointer, intPointer));
        bytePointer.capacity();
        byte[] bArr2 = (byte[]) Pb.e.f(bytePointer, intPointer.get()).clone();
        companion.FairPlayDisposeStorage(bytePointer);
        return bArr2;
    }
}
