package Uj;

import Nj.AbstractC1687a;
import com.apple.android.music.library3.W;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class u<T> extends AbstractC1687a<T> implements p150gi.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Continuation<T> f22960d;

    public u(Continuation continuation, p108ei.e eVar) {
        super(eVar, true);
        this.f22960d = continuation;
    }

    @Override // Nj.C1733x0
    public void K(Object obj) {
        C2509h.a(Eg.b.f(obj), W.c(this.f22960d));
    }

    @Override // Nj.C1733x0
    public void M(Object obj) {
        this.f22960d.resumeWith(Eg.b.f(obj));
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
        Continuation<T> continuation = this.f22960d;
        if (continuation instanceof p150gi.d) {
            return (p150gi.d) continuation;
        }
        return null;
    }

    @Override // Nj.C1733x0
    public final boolean l0() {
        return true;
    }

    public void C0() {
    }
}
