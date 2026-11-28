package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {537, 543}, m24906m = "sendTOS")
public final class C1406r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4331a;

    /* JADX INFO: renamed from: b */
    public String f4332b;

    /* JADX INFO: renamed from: c */
    public Object f4333c;

    /* JADX INFO: renamed from: d */
    public ICloudBaseResponse.Companion f4334d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4335e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4336f;

    /* JADX INFO: renamed from: g */
    public int f4337g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1406r(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4336f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4335e = obj;
        this.f4337g |= Integer.MIN_VALUE;
        return this.f4336f.m2407s(null, null, null, null, this);
    }
}
