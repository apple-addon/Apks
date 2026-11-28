package p950x9;

import com.google.android.gms.internal.cast.C16744f0;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchImpl", m24904f = "MediaApiSearchImpl.kt", m24905l = {93, 108, 111, 111}, m24906m = "getSearchStationsResults")
public final class C25054s1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85444a;

    /* JADX INFO: renamed from: b */
    public String f85445b;

    /* JADX INFO: renamed from: c */
    public Object f85446c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85447d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16744f0 f85448e;

    /* JADX INFO: renamed from: f */
    public int f85449f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25054s1(C16744f0 c16744f0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85448e = c16744f0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85447d = obj;
        this.f85449f |= Integer.MIN_VALUE;
        return this.f85448e.m20532c(null, null, null, null, null, null, this);
    }
}
