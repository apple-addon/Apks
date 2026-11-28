package p292Nj;

import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4079U extends Exception {

    /* JADX INFO: renamed from: a */
    public final Throwable f13762a;

    public C4079U(Throwable th2, AbstractC4044C abstractC4044C, InterfaceC18310e interfaceC18310e) {
        super("Coroutine dispatcher " + abstractC4044C + " threw an exception, context = " + interfaceC18310e, th2);
        this.f13762a = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f13762a;
    }
}
