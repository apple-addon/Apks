package ai;

import fi.EnumC18475a;
import hk.C18982O;
import hk.C18983P;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: ai.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8526c<T, R> extends AbstractC8525b<T, R> implements Continuation<R> {

    /* JADX INFO: renamed from: a */
    public C18982O f29514a;

    /* JADX INFO: renamed from: b */
    public Unit f29515b;

    /* JADX INFO: renamed from: c */
    public Continuation<Object> f29516c;

    /* JADX INFO: renamed from: d */
    public Object f29517d;

    @Override // ai.AbstractC8525b
    /* JADX INFO: renamed from: a */
    public final EnumC18475a mo11029a(Unit unit, C18983P c18983p) {
        this.f29516c = c18983p;
        this.f29515b = unit;
        return EnumC18475a.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return C18311f.f58862a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f29516c = null;
        this.f29517d = obj;
    }
}
