package androidx.paging;

import com.apple.android.music.library3.C12947Q0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p402T4.C6333n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.paging.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9279A {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<InterfaceC21233l<C6333n, Unit>> f32936a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b */
    public final C4901y0 f32937b;

    /* JADX INFO: renamed from: c */
    public final C4875l0 f32938c;

    /* JADX INFO: renamed from: androidx.paging.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C6333n, C6333n> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9346y f32940b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C9346y f32941c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C9346y c9346y, C9346y c9346y2) {
            super(1);
            this.f32940b = c9346y;
            this.f32941c = c9346y2;
        }

        @Override // p803oi.InterfaceC21233l
        public final C6333n invoke(C6333n c6333n) {
            C9346y c9346y = this.f32941c;
            return C9279A.m13116a(C9279A.this, c6333n, this.f32940b, c9346y);
        }
    }

    public C9279A() {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this.f32937b = c4901y0M7132a;
        this.f32938c = C12947Q0.m16676f(c4901y0M7132a);
    }

    /* JADX INFO: renamed from: a */
    public static final C6333n m13116a(C9279A c9279a, C6333n c6333n, C9346y c9346y, C9346y c9346y2) {
        AbstractC9345x abstractC9345x;
        AbstractC9345x abstractC9345x2;
        AbstractC9345x abstractC9345x3;
        c9279a.getClass();
        AbstractC9345x abstractC9345x4 = AbstractC9345x.c.f33377c;
        if (c6333n == null || (abstractC9345x = c6333n.f21288a) == null) {
            abstractC9345x = abstractC9345x4;
        }
        AbstractC9345x abstractC9345x5 = c9346y.f33379a;
        AbstractC9345x abstractC9345xM13117b = m13117b(abstractC9345x, abstractC9345x5, abstractC9345x5, c9346y2 != null ? c9346y2.f33379a : null);
        if (c6333n == null || (abstractC9345x2 = c6333n.f21289b) == null) {
            abstractC9345x2 = abstractC9345x4;
        }
        AbstractC9345x abstractC9345x6 = c9346y2 != null ? c9346y2.f33380b : null;
        AbstractC9345x abstractC9345x7 = c9346y.f33379a;
        AbstractC9345x abstractC9345xM13117b2 = m13117b(abstractC9345x2, abstractC9345x7, c9346y.f33380b, abstractC9345x6);
        if (c6333n != null && (abstractC9345x3 = c6333n.f21290c) != null) {
            abstractC9345x4 = abstractC9345x3;
        }
        return new C6333n(abstractC9345xM13117b, abstractC9345xM13117b2, m13117b(abstractC9345x4, abstractC9345x7, c9346y.f33381c, c9346y2 != null ? c9346y2.f33381c : null), c9346y, c9346y2);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC9345x m13117b(AbstractC9345x abstractC9345x, AbstractC9345x abstractC9345x2, AbstractC9345x abstractC9345x3, AbstractC9345x abstractC9345x4) {
        if (abstractC9345x4 == null) {
            return abstractC9345x3;
        }
        if (abstractC9345x instanceof AbstractC9345x.b) {
            return (((abstractC9345x2 instanceof AbstractC9345x.c) && (abstractC9345x4 instanceof AbstractC9345x.c)) || (abstractC9345x4 instanceof AbstractC9345x.a)) ? abstractC9345x4 : abstractC9345x;
        }
        return abstractC9345x4;
    }

    /* JADX INFO: renamed from: c */
    public final void m13118c(InterfaceC21233l<? super C6333n, C6333n> interfaceC21233l) {
        C4901y0 c4901y0;
        Object value;
        C6333n c6333nInvoke;
        do {
            c4901y0 = this.f32937b;
            value = c4901y0.getValue();
            C6333n c6333n = (C6333n) value;
            c6333nInvoke = interfaceC21233l.invoke(c6333n);
            if (C19981l.m26521c(c6333n, c6333nInvoke)) {
                return;
            }
        } while (!c4901y0.compareAndSet(value, c6333nInvoke));
        if (c6333nInvoke != null) {
            Iterator<InterfaceC21233l<C6333n, Unit>> it = this.f32936a.iterator();
            while (it.hasNext()) {
                it.next().invoke(c6333nInvoke);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13119d(C9346y sourceLoadStates, C9346y c9346y) {
        C19981l.m26525g(sourceLoadStates, "sourceLoadStates");
        m13118c(new a(sourceLoadStates, c9346y));
    }
}
