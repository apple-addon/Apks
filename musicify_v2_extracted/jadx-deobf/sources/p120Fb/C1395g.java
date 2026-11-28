package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.subImageUrl, C13449BR.subtitleVisibility}, m24906m = "createChildAccount")
public final class C1395g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4264a;

    /* JADX INFO: renamed from: b */
    public String f4265b;

    /* JADX INFO: renamed from: c */
    public CreateChildAccountResponse.Companion f4266c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4267d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1410v f4268e;

    /* JADX INFO: renamed from: f */
    public int f4269f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1395g(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4268e = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4267d = obj;
        this.f4269f |= Integer.MIN_VALUE;
        return this.f4268e.m2396g(null, null, this);
    }
}
