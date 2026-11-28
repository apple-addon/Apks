package p326Pb;

import ai.C8540q;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4078T0;
import p292Nj.C4087Y;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Pb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4600b implements Continuation<Object> {

    /* JADX INFO: renamed from: a */
    public final C4078T0 f15552a = C4087Y.f13771b;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Object, Unit> f15553b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<Throwable, Unit> f15554c;

    public C4600b(InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2) {
        this.f15553b = interfaceC21233l;
        this.f15554c = interfaceC21233l2;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return this.f15552a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object obj2 = obj instanceof C8540q.a ? null : obj;
        if (obj2 != null) {
            InterfaceC21233l<Throwable, Unit> interfaceC21233l = this.f15554c;
            try {
                this.f15553b.invoke(obj2);
            } catch (Exception e10) {
                e10.toString();
                interfaceC21233l.invoke(e10);
            }
        }
        Throwable thM11032a = C8540q.m11032a(obj);
        if (thM11032a != null) {
            this.f15554c.invoke(thM11032a);
        }
    }
}
