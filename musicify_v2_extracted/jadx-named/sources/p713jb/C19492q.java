package p713jb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.TokenProvider", m24904f = "TokenProvider.kt", m24905l = {88}, m24906m = "jwt")
public final class C19492q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19494s f62671a;

    /* JADX INFO: renamed from: b */
    public String f62672b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f62673c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19494s f62674d;

    /* JADX INFO: renamed from: e */
    public int f62675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19492q(C19494s c19494s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62674d = c19494s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62673c = obj;
        this.f62675e |= Integer.MIN_VALUE;
        return this.f62674d.m25850c(this);
    }
}
