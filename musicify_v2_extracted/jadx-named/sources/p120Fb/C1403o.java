package p120Fb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Fb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests", m24904f = "ICloudRequests.kt", m24905l = {C13449BR.notes, C13449BR.numberSongs}, m24906m = "leaveFamily")
public final class C1403o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f4312a;

    /* JADX INFO: renamed from: b */
    public LeaveFamilyResponse.Companion f4313b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f4314c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1410v f4315d;

    /* JADX INFO: renamed from: e */
    public int f4316e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403o(C1410v c1410v, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f4315d = c1410v;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f4314c = obj;
        this.f4316e |= Integer.MIN_VALUE;
        return this.f4315d.m2404o(null, this);
    }
}
