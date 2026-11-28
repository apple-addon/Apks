package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {83, 87}, m24906m = "checkEligibilityToOrganizeFamily")
public final class C1393e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4253a;

    /* JADX INFO: renamed from: b */
    public FamilyEligibilityResponse.Companion f4254b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4255c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1410v f4256d;

    /* JADX INFO: renamed from: e */
    public int f4257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1393e(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4256d = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4255c = obj;
        this.f4257e |= Integer.MIN_VALUE;
        return this.f4256d.m2394e(null, this);
    }
}
