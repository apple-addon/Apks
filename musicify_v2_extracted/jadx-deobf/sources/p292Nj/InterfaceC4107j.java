package p292Nj;

import ai.InterfaceC8527d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Nj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4107j<T> extends Continuation<T> {
    /* JADX INFO: renamed from: E */
    <R extends T> void mo6226E(R r10, InterfaceC21238q<? super Throwable, ? super R, ? super InterfaceC18310e, Unit> interfaceC21238q);

    /* JADX INFO: renamed from: N */
    void mo6227N(Object obj);

    @InterfaceC8527d
    /* JADX INFO: renamed from: d */
    void mo6228d(InterfaceC21233l interfaceC21233l, Object obj);

    /* JADX INFO: renamed from: f */
    C6898y mo6229f(Object obj, InterfaceC21238q interfaceC21238q);

    /* JADX INFO: renamed from: g */
    C6898y mo6230g(Object obj);

    boolean isActive();

    /* JADX INFO: renamed from: q */
    boolean mo6231q(Throwable th2);
}
