package Nj;

import Uj.C2509h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z0<T> extends O<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Continuation<Unit> f13687d;

    public z0(p108ei.e eVar, p308oi.p<? super G, ? super Continuation<? super T>, ? extends Object> pVar) {
        super(eVar, false);
        this.f13687d = com.apple.android.music.library3.W.b(this, this, pVar);
    }

    @Override // Nj.C1733x0
    public final void s0() throws Throwable {
        try {
            C2509h.a(Unit.f62964a, com.apple.android.music.library3.W.c(this.f13687d));
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof U) {
                th = ((U) th).f13588a;
            }
            resumeWith(p020ai.r.a(th));
            throw th;
        }
    }
}
