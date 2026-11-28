package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {497, 503}, m24906m = "acceptInvitation")
public final class C1389a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4226a;

    /* JADX INFO: renamed from: b */
    public String f4227b;

    /* JADX INFO: renamed from: c */
    public Object f4228c;

    /* JADX INFO: renamed from: d */
    public AcceptFamilyInvitationResponse.Companion f4229d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4230e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4231f;

    /* JADX INFO: renamed from: g */
    public int f4232g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1389a(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4231f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4230e = obj;
        this.f4232g |= Integer.MIN_VALUE;
        return this.f4231f.m2390a(null, null, null, null, this);
    }
}
