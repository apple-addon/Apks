package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.hideEllipse, C13449BR.hideSeparatorItemAtPosition}, m24906m = "checkIfICloudMember")
public final class C1394f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4258a;

    /* JADX INFO: renamed from: b */
    public String f4259b;

    /* JADX INFO: renamed from: c */
    public CheckICloudMemberResponse.Companion f4260c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4261d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1410v f4262e;

    /* JADX INFO: renamed from: f */
    public int f4263f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1394f(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4262e = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4261d = obj;
        this.f4263f |= Integer.MIN_VALUE;
        return this.f4262e.m2395f(null, null, this);
    }
}
