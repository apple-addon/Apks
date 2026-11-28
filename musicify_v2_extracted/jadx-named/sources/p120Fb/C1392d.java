package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.translation, C13449BR.useWidePointer}, m24906m = "checkAppleIdAvailability")
public final class C1392d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4247a;

    /* JADX INFO: renamed from: b */
    public StringBuilder f4248b;

    /* JADX INFO: renamed from: c */
    public AppleIdAvailabilityResponse.Companion f4249c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4250d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1410v f4251e;

    /* JADX INFO: renamed from: f */
    public int f4252f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1392d(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4251e = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4250d = obj;
        this.f4252f |= Integer.MIN_VALUE;
        return this.f4251e.m2393d(null, null, null, null, null, this);
    }
}
