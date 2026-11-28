package p020ai;

import hk.O;
import hk.P;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108ei.e;
import p108ei.f;
import p129fi.a;

/* JADX INFO: renamed from: ai.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2823c<T, R> extends AbstractC2822b<T, R> implements Continuation<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O f29100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Unit f29101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Continuation<Object> f29102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f29103d;

    @Override // p020ai.AbstractC2822b
    public final a a(Unit unit, P p8) {
        this.f29102c = p8;
        this.f29101b = unit;
        return a.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.Continuation
    public final e getContext() {
        return f.f57341a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f29102c = null;
        this.f29103d = obj;
    }
}
