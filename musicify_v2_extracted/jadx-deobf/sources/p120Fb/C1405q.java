package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: Fb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.isLive, C13449BR.isPiP}, m24906m = "sendICloudInvitation")
public final class C1405q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4324a;

    /* JADX INFO: renamed from: b */
    public String f4325b;

    /* JADX INFO: renamed from: c */
    public LinkedHashMap f4326c;

    /* JADX INFO: renamed from: d */
    public FamilyMemberDetailsResponse.Companion f4327d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4328e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1410v f4329f;

    /* JADX INFO: renamed from: g */
    public int f4330g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1405q(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4329f = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4328e = obj;
        this.f4330g |= Integer.MIN_VALUE;
        return this.f4329f.m2406r(null, null, null, false, false, null, this);
    }
}
