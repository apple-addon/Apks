package p436Uj;

import p292Nj.InterfaceC4052G;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6877d implements InterfaceC4052G {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f23215a;

    public C6877d(InterfaceC18310e interfaceC18310e) {
        this.f23215a = interfaceC18310e;
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f23215a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f23215a + ')';
    }
}
