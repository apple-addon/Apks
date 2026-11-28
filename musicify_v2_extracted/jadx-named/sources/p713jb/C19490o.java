package p713jb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: jb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.TokenProvider", m24904f = "TokenProvider.kt", m24905l = {37, 38}, m24906m = "fetchMusicMut")
public final class C19490o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62664a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19494s f62665b;

    /* JADX INFO: renamed from: c */
    public int f62666c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19490o(C19494s c19494s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62665b = c19494s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62664a = obj;
        this.f62666c |= Integer.MIN_VALUE;
        return this.f62665b.m25848a(this);
    }
}
