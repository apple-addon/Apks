package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.softKeyboardHeight, 410}, m24906m = "getChildSecurityQuestions")
public final class C1398j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4282a;

    /* JADX INFO: renamed from: b */
    public SecurityQuestionsResponse.Companion f4283b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4284c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1410v f4285d;

    /* JADX INFO: renamed from: e */
    public int f4286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1398j(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4285d = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4284c = obj;
        this.f4286e |= Integer.MIN_VALUE;
        return this.f4285d.m2399j(null, this);
    }
}
