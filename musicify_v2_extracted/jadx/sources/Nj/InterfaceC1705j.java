package Nj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: Nj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1705j<T> extends Continuation<T> {
    <R extends T> void E(R r10, p308oi.q<? super Throwable, ? super R, ? super p108ei.e, Unit> qVar);

    void N(Object obj);

    @InterfaceC2824d
    void d(p308oi.l lVar, Object obj);

    Uj.y f(Object obj, p308oi.q qVar);

    Uj.y g(Object obj);

    boolean isActive();

    boolean q(Throwable th2);
}
