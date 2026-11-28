package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", m24904f = "MediaApiDefaultImpl.kt", m24905l = {640, 655, 658, 658}, m24906m = "canJoinCollaboration")
public final class C24935F extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f84939a;

    /* JADX INFO: renamed from: b */
    public String f84940b;

    /* JADX INFO: renamed from: c */
    public Object f84941c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84942d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24966P0 f84943e;

    /* JADX INFO: renamed from: f */
    public int f84944f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24935F(C24966P0 c24966p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84943e = c24966p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84942d = obj;
        this.f84944f |= Integer.MIN_VALUE;
        return this.f84943e.mo31132p(null, null, null, null, null, null, this);
    }
}
