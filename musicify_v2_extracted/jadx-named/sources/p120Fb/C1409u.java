package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Fb.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.likeState, C13449BR.loading}, m24906m = "verifyCVV")
public final class C1409u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4351a;

    /* JADX INFO: renamed from: b */
    public String f4352b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap f4353c;

    /* JADX INFO: renamed from: d */
    public VerifyCVVResponse.Companion f4354d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4355e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4356f;

    /* JADX INFO: renamed from: g */
    public int f4357g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1409u(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4356f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4355e = obj;
        this.f4357g |= Integer.MIN_VALUE;
        return this.f4356f.m2410v(null, null, null, null, null, null, null, null, this);
    }
}
