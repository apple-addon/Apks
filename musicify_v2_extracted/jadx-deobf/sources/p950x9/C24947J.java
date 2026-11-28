package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", m24904f = "MediaApiDefaultImpl.kt", m24905l = {640, 655, 658, 658}, m24906m = "deleteMliSessionId")
public final class C24947J extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f84993a;

    /* JADX INFO: renamed from: b */
    public String f84994b;

    /* JADX INFO: renamed from: c */
    public Object f84995c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84996d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24966P0 f84997e;

    /* JADX INFO: renamed from: f */
    public int f84998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24947J(C24966P0 c24966p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84997e = c24966p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84996d = obj;
        this.f84998f |= Integer.MIN_VALUE;
        return this.f84997e.mo31129m(null, null, null, null, this);
    }
}
