package p436Uj;

import com.apple.android.music.library3.C12957W;
import gi.InterfaceC18776d;
import kotlin.coroutines.Continuation;
import p104Eg.C1097b;
import p292Nj.AbstractC4089a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6894u<T> extends AbstractC4089a<T> implements InterfaceC18776d {

    /* JADX INFO: renamed from: d */
    public final Continuation<T> f23252d;

    public C6894u(Continuation continuation, InterfaceC18310e interfaceC18310e) {
        super(interfaceC18310e, true);
        this.f23252d = continuation;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: K */
    public void mo6192K(Object obj) {
        C6881h.m9249a(C1097b.m1806f(obj), C12957W.m16698c(this.f23252d));
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: M */
    public void mo6191M(Object obj) {
        this.f23252d.resumeWith(C1097b.m1806f(obj));
    }

    @Override // gi.InterfaceC18776d
    public final InterfaceC18776d getCallerFrame() {
        Continuation<T> continuation = this.f23252d;
        if (continuation instanceof InterfaceC18776d) {
            return (InterfaceC18776d) continuation;
        }
        return null;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: l0 */
    public final boolean mo6291l0() {
        return true;
    }

    /* JADX INFO: renamed from: C0 */
    public void mo6187C0() {
    }
}
