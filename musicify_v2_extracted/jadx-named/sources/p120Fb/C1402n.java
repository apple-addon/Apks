package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Fb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.gradientColorOverride, C13449BR.hasProfile}, m24906m = "getSharedPaymentDetails")
public final class C1402n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4305a;

    /* JADX INFO: renamed from: b */
    public String f4306b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap f4307c;

    /* JADX INFO: renamed from: d */
    public ITunesAccountPaymentInfoResponse.Companion f4308d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4309e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4310f;

    /* JADX INFO: renamed from: g */
    public int f4311g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1402n(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4310f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4309e = obj;
        this.f4311g |= Integer.MIN_VALUE;
        return this.f4310f.m2403n(null, 0L, false, null, this);
    }
}
