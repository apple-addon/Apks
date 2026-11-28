package p890u3;

import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: u3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23408a implements AutoCloseable, InterfaceC4052G {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f78153a;

    public C23408a(InterfaceC18310e coroutineContext) {
        C19981l.m26525g(coroutineContext, "coroutineContext");
        this.f78153a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C4130u0.m6261e(this.f78153a, null);
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f78153a;
    }
}
