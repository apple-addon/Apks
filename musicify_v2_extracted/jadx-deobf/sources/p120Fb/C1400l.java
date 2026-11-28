package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {128, 132}, m24906m = "getFamilyMemberDetails")
public final class C1400l extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4294a;

    /* JADX INFO: renamed from: b */
    public FamilyMemberDetailsResponse.Companion f4295b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4296c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1410v f4297d;

    /* JADX INFO: renamed from: e */
    public int f4298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1400l(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4297d = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4296c = obj;
        this.f4298e |= Integer.MIN_VALUE;
        return this.f4297d.m2401l(null, this);
    }
}
