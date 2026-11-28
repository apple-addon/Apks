package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Map;

/* JADX INFO: renamed from: Fb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {515, 521}, m24906m = "declineInvitation")
public final class C1397i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4275a;

    /* JADX INFO: renamed from: b */
    public String f4276b;

    /* JADX INFO: renamed from: c */
    public Map f4277c;

    /* JADX INFO: renamed from: d */
    public ICloudBaseResponse.Companion f4278d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4279e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4280f;

    /* JADX INFO: renamed from: g */
    public int f4281g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1397i(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4280f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4279e = obj;
        this.f4281g |= Integer.MIN_VALUE;
        return this.f4280f.m2398i(null, null, this);
    }
}
