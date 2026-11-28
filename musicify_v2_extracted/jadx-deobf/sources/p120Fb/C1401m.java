package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {320, 326}, m24906m = "getParentalDisclosure")
public final class C1401m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4299a;

    /* JADX INFO: renamed from: b */
    public String f4300b;

    /* JADX INFO: renamed from: c */
    public ParentConsentTermsConditionsResponse.Companion f4301c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4302d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1410v f4303e;

    /* JADX INFO: renamed from: f */
    public int f4304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1401m(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4303e = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4302d = obj;
        this.f4304f |= Integer.MIN_VALUE;
        return this.f4303e.m2402m(null, null, this);
    }
}
