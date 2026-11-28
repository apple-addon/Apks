package p120Fb;

import com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {470, 476}, m24906m = "validateAppleId")
public final class C1408t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4344a;

    /* JADX INFO: renamed from: b */
    public String f4345b;

    /* JADX INFO: renamed from: c */
    public Object f4346c;

    /* JADX INFO: renamed from: d */
    public AppleIdValidityResponse.Companion f4347d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4348e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4349f;

    /* JADX INFO: renamed from: g */
    public int f4350g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408t(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4349f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4348e = obj;
        this.f4350g |= Integer.MIN_VALUE;
        return this.f4349f.m2409u(null, null, null, this);
    }
}
