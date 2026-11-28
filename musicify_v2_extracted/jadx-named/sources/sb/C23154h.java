package sb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.Request;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;
import p721jk.C19572A;

/* JADX INFO: renamed from: sb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.networking.client.NetClientImpl_OkHttp", m24904f = "NetClientImpl_OkHttp.kt", m24905l = {C13449BR.rootPaddingTop}, m24906m = "sendRequest")
public final class C23154h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C23153g f77314a;

    /* JADX INFO: renamed from: b */
    public Request f77315b;

    /* JADX INFO: renamed from: c */
    public C19572A f77316c;

    /* JADX INFO: renamed from: d */
    public C19964F f77317d;

    /* JADX INFO: renamed from: e */
    public C19964F f77318e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f77319f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C23153g f77320g;

    /* JADX INFO: renamed from: h */
    public int f77321h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23154h(C23153g c23153g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77320g = c23153g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77319f = obj;
        this.f77321h |= Integer.MIN_VALUE;
        return this.f77320g.mo29469a(null, this);
    }
}
