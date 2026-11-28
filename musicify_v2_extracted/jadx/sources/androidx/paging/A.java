package androidx.paging;

import Qj.y0;
import Qj.z0;
import T4.C2364n;
import com.apple.android.music.library3.Q0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<p308oi.l<C2364n, Unit>> f32443a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0 f32444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qj.l0 f32445c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<C2364n, C2364n> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C2951y f32447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C2951y f32448c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2951y c2951y, C2951y c2951y2) {
            super(1);
            this.f32447b = c2951y;
            this.f32448c = c2951y2;
        }

        @Override // p308oi.l
        public final C2364n invoke(C2364n c2364n) {
            C2951y c2951y = this.f32448c;
            return A.a(A.this, c2364n, this.f32447b, c2951y);
        }
    }

    public A() {
        y0 y0VarA = z0.a(null);
        this.f32444b = y0VarA;
        this.f32445c = Q0.f(y0VarA);
    }

    public static final C2364n a(A a10, C2364n c2364n, C2951y c2951y, C2951y c2951y2) {
        AbstractC2950x abstractC2950x;
        AbstractC2950x abstractC2950x2;
        AbstractC2950x abstractC2950x3;
        a10.getClass();
        AbstractC2950x abstractC2950x4 = AbstractC2950x.c.f32877c;
        if (c2364n == null || (abstractC2950x = c2364n.f21023a) == null) {
            abstractC2950x = abstractC2950x4;
        }
        AbstractC2950x abstractC2950x5 = c2951y.f32879a;
        AbstractC2950x abstractC2950xB = b(abstractC2950x, abstractC2950x5, abstractC2950x5, c2951y2 != null ? c2951y2.f32879a : null);
        if (c2364n == null || (abstractC2950x2 = c2364n.f21024b) == null) {
            abstractC2950x2 = abstractC2950x4;
        }
        AbstractC2950x abstractC2950x6 = c2951y2 != null ? c2951y2.f32880b : null;
        AbstractC2950x abstractC2950x7 = c2951y.f32879a;
        AbstractC2950x abstractC2950xB2 = b(abstractC2950x2, abstractC2950x7, c2951y.f32880b, abstractC2950x6);
        if (c2364n != null && (abstractC2950x3 = c2364n.f21025c) != null) {
            abstractC2950x4 = abstractC2950x3;
        }
        return new C2364n(abstractC2950xB, abstractC2950xB2, b(abstractC2950x4, abstractC2950x7, c2951y.f32881c, c2951y2 != null ? c2951y2.f32881c : null), c2951y, c2951y2);
    }

    public static AbstractC2950x b(AbstractC2950x abstractC2950x, AbstractC2950x abstractC2950x2, AbstractC2950x abstractC2950x3, AbstractC2950x abstractC2950x4) {
        if (abstractC2950x4 == null) {
            return abstractC2950x3;
        }
        if (abstractC2950x instanceof AbstractC2950x.b) {
            return (((abstractC2950x2 instanceof AbstractC2950x.c) && (abstractC2950x4 instanceof AbstractC2950x.c)) || (abstractC2950x4 instanceof AbstractC2950x.a)) ? abstractC2950x4 : abstractC2950x;
        }
        return abstractC2950x4;
    }

    public final void c(p308oi.l<? super C2364n, C2364n> lVar) {
        y0 y0Var;
        Object value;
        C2364n c2364nInvoke;
        do {
            y0Var = this.f32444b;
            value = y0Var.getValue();
            C2364n c2364n = (C2364n) value;
            c2364nInvoke = lVar.invoke(c2364n);
            if (kotlin.jvm.internal.l.c(c2364n, c2364nInvoke)) {
                return;
            }
        } while (!y0Var.compareAndSet(value, c2364nInvoke));
        if (c2364nInvoke != null) {
            Iterator<p308oi.l<C2364n, Unit>> it = this.f32443a.iterator();
            while (it.hasNext()) {
                it.next().invoke(c2364nInvoke);
            }
        }
    }

    public final void d(C2951y sourceLoadStates, C2951y c2951y) {
        kotlin.jvm.internal.l.g(sourceLoadStates, "sourceLoadStates");
        c(new a(sourceLoadStates, c2951y));
    }
}
