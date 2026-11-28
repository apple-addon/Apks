package p950x9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p237L3.C3457p;

/* JADX INFO: renamed from: x9.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchQueryImpl", m24904f = "MediaApiSearchQueryImpl.kt", m24905l = {53, 68, 71, 71}, m24906m = "searchByQuery")
public final class C25066w1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85498a;

    /* JADX INFO: renamed from: b */
    public String f85499b;

    /* JADX INFO: renamed from: c */
    public Object f85500c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85501d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C3457p f85502e;

    /* JADX INFO: renamed from: f */
    public int f85503f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25066w1(C3457p c3457p, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85502e = c3457p;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85501d = obj;
        this.f85503f |= Integer.MIN_VALUE;
        return this.f85502e.m5388b(null, null, null, null, null, this);
    }
}
