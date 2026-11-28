package p713jb;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: jb.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.TokenProvider", m24904f = "TokenProvider.kt", m24905l = {28, 29}, m24906m = "mut")
public final class C19493r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62676a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19494s f62677b;

    /* JADX INFO: renamed from: c */
    public int f62678c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19493r(C19494s c19494s, Continuation<? super C19493r> continuation) {
        super(continuation);
        this.f62677b = c19494s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62676a = obj;
        this.f62678c |= Integer.MIN_VALUE;
        return this.f62677b.m25851d(this);
    }
}
