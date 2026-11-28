package p167Hh;

import java.util.concurrent.CountDownLatch;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25922h;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: Hh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1972e<T> extends CountDownLatch implements InterfaceC25929o<T>, InterfaceC25922h<T> {

    /* JADX INFO: renamed from: a */
    public T f6369a;

    /* JADX INFO: renamed from: b */
    public Throwable f6370b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0136b f6371c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f6372d;

    @Override // p1000zh.InterfaceC25929o
    /* JADX INFO: renamed from: a */
    public final void mo1545a(InterfaceC0136b interfaceC0136b) {
        this.f6371c = interfaceC0136b;
        if (this.f6372d) {
            interfaceC0136b.dispose();
        }
    }

    @Override // p1000zh.InterfaceC25922h
    /* JADX INFO: renamed from: b */
    public final void mo3272b() {
        countDown();
    }

    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable th2) {
        this.f6370b = th2;
        countDown();
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(T t9) {
        this.f6369a = t9;
        countDown();
    }
}
