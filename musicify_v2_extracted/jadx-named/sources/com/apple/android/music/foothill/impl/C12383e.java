package com.apple.android.music.foothill.impl;

import bi.C10085x;
import com.apple.android.music.foothill.javanative.FPDeleteContentInfo;
import com.apple.android.music.foothill.javanative.FPSAPContextRef;
import com.apple.android.music.foothill.javanative.FPSubscriptionInfo;
import com.apple.android.music.foothill.javanative.FairPlayHWInfo;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import p152H1.C1865a;
import p326Pb.C4603e;
import p365R8.C5043b;
import p365R8.EnumC5042a;
import p386S8.C5757f;
import p655g7.C18686d;

/* JADX INFO: renamed from: com.apple.android.music.foothill.impl.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12383e {

    /* JADX INFO: renamed from: a */
    public final C18686d f44322a;

    /* JADX INFO: renamed from: b */
    public FPSAPContextRef f44323b;

    /* JADX INFO: renamed from: c */
    public FairPlayHWInfo f44324c;

    /* JADX INFO: renamed from: d */
    public boolean f44325d;

    /* JADX INFO: renamed from: e */
    public Integer f44326e;

    public C12383e(String str, C18686d connector) {
        C19981l.m26525g(connector, "connector");
        this.f44322a = connector;
        m16351f();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m16346a() {
        int iM16353h = m16353h();
        FPSubscriptionInfo fPSubscriptionInfo = new FPSubscriptionInfo();
        IntPointer intPointer = new IntPointer(0);
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayGetSubscriptionStatus(iM16353h, fPSubscriptionInfo, intPointer));
        if (fPSubscriptionInfo.isNull()) {
            C1865a.m3097m(EnumC5042a.Failed, "FairPlayGetSubscriptionStatus returned null (" + iM16353h + ")");
            throw null;
        }
        int i10 = intPointer.get();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            Pointer pointerPosition = fPSubscriptionInfo.position(i11);
            C19981l.m26523e(pointerPosition, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
            FPSubscriptionInfo fPSubscriptionInfo2 = (FPSubscriptionInfo) pointerPosition;
            arrayList.add(new C5757f(fPSubscriptionInfo2.getAccountID(), fPSubscriptionInfo2.getState()));
        }
        Pointer pointerPosition2 = fPSubscriptionInfo.position(0L);
        C19981l.m26523e(pointerPosition2, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayDisposeStorage(fPSubscriptionInfo));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m16347b() {
        Integer num = this.f44326e;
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
        m16348c();
        return this.f44326e;
    }

    /* JADX INFO: renamed from: c */
    public final void m16348c() {
        FairPlayHWInfo fairPlayHWInfo = new FairPlayHWInfo();
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlayGetGUID(fairPlayHWInfo));
        String absolutePath = this.f44322a.m24819b().getAbsolutePath();
        IntPointer intPointer = new IntPointer(1);
        C19981l.m26522d(absolutePath);
        C1865a.m3098n(companion.FairPlayInitContext(null, fairPlayHWInfo, absolutePath, intPointer));
        fairPlayHWInfo.deallocate();
        this.f44326e = Integer.valueOf(intPointer.get());
    }

    /* JADX INFO: renamed from: d */
    public final void m16349d(byte[] bytes) {
        C19981l.m26525g(bytes, "bytes");
        FPDeleteContentInfo fPDeleteContentInfo = new FPDeleteContentInfo();
        IntPointer intPointer = new IntPointer(1);
        int iM16353h = m16353h();
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlayImportKeybagWithContentDeletion(iM16353h, bytes, bytes.length, fPDeleteContentInfo, intPointer));
        if (!fPDeleteContentInfo.isNull()) {
            C1865a.m3098n(companion.FairPlayDisposeStorage(fPDeleteContentInfo));
        }
        companion.FairPlayDisposeStorage(fPDeleteContentInfo);
    }

    /* JADX INFO: renamed from: e */
    public final List<C5757f> m16350e(byte[] bArr) {
        int iM16353h = m16353h();
        FPSubscriptionInfo fPSubscriptionInfo = new FPSubscriptionInfo();
        IntPointer intPointer = new IntPointer(0);
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayImportSubscriptionBag(iM16353h, bArr, bArr.length, fPSubscriptionInfo, intPointer));
        if (fPSubscriptionInfo.isNull()) {
            return C10085x.f36819a;
        }
        int i10 = intPointer.get();
        ArrayList<C5757f> arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            Pointer pointerPosition = fPSubscriptionInfo.position(i11);
            C19981l.m26523e(pointerPosition, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
            FPSubscriptionInfo fPSubscriptionInfo2 = (FPSubscriptionInfo) pointerPosition;
            arrayList.add(new C5757f(fPSubscriptionInfo2.getAccountID(), fPSubscriptionInfo2.getState()));
        }
        Pointer pointerPosition2 = fPSubscriptionInfo.position(0L);
        C19981l.m26523e(pointerPosition2, "null cannot be cast to non-null type com.apple.android.music.foothill.javanative.FPSubscriptionInfo");
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayDisposeStorage(fPSubscriptionInfo));
        arrayList.size();
        for (C5757f c5757f : arrayList) {
            long j10 = c5757f.f19431a;
            int i12 = c5757f.f19432b;
            if (i12 != 0 && i12 == 1) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final void m16351f() {
        FairPlayHWInfo fairPlayHWInfo = new FairPlayHWInfo();
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlayGetGUID(fairPlayHWInfo));
        FPSAPContextRef fPSAPContextRef = new FPSAPContextRef();
        C1865a.m3098n(companion.FairPlaySAPInit(fPSAPContextRef, fairPlayHWInfo));
        this.f44324c = fairPlayHWInfo;
        this.f44323b = fPSAPContextRef;
        m16348c();
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m16352g(int i10, long j10) {
        int iM16353h = m16353h();
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlayGenerateKeybagRequestWithTransactionType(iM16353h, j10, 0, i10, bytePointer, intPointer));
        byte[] bArr = (byte[]) C4603e.m6905f(bytePointer, intPointer.get()).clone();
        companion.FairPlayDisposeStorage(bytePointer);
        return bArr;
    }

    /* JADX INFO: renamed from: h */
    public final int m16353h() {
        Integer numM16347b = m16347b();
        if (numM16347b != null) {
            return numM16347b.intValue();
        }
        throw new C5043b(EnumC5042a.Failed, "Can not create a context identifier.", null, null, 12);
    }

    /* JADX INFO: renamed from: i */
    public final byte[] m16354i(byte[] dataToSign) {
        C19981l.m26525g(dataToSign, "dataToSign");
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(1);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlaySAPSign(this.f44323b, dataToSign, dataToSign.length, bytePointer, intPointer));
        byte[] bArrM6905f = C4603e.m6905f(bytePointer, intPointer.get());
        companion.FairPlayDisposeStorage(bytePointer);
        return bArrM6905f;
    }

    /* JADX INFO: renamed from: j */
    public final byte[] m16355j(long j10, byte[] bArr, int i10) {
        int iM16353h = m16353h();
        BytePointer bytePointer = new BytePointer();
        IntPointer intPointer = new IntPointer(0);
        FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
        C1865a.m3098n(companion.FairPlayGenerateSubscriptionBagRequest(iM16353h, j10, i10, bArr, bArr.length, bytePointer, intPointer));
        bytePointer.capacity();
        byte[] bArr2 = (byte[]) C4603e.m6905f(bytePointer, intPointer.get()).clone();
        companion.FairPlayDisposeStorage(bytePointer);
        return bArr2;
    }
}
