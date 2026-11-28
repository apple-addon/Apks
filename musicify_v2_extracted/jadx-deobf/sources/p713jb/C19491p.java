package p713jb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.TokenProvider", m24904f = "TokenProvider.kt", m24905l = {43, 44}, m24906m = "fetchTvMut")
public final class C19491p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19494s f62667a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f62668b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19494s f62669c;

    /* JADX INFO: renamed from: d */
    public int f62670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19491p(C19494s c19494s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62669c = c19494s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62668b = obj;
        this.f62670d |= Integer.MIN_VALUE;
        return this.f62669c.m25849b(this);
    }
}
