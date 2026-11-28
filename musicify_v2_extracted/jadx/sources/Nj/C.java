package Nj;

import Uj.C2508g;
import Uj.C2509h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C extends p108ei.a implements p108ei.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13559a = new a(ei.d.a.f57340a, new B(0));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.b<p108ei.d, C> {
    }

    public C() {
        super(ei.d.a.f57340a);
    }

    @Override // p108ei.d
    public final void b(Continuation<?> continuation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        kotlin.jvm.internal.l.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        C2508g c2508g = (C2508g) continuation;
        do {
            atomicReferenceFieldUpdater = C2508g.f22926h;
        } while (atomicReferenceFieldUpdater.get(c2508g) == C2509h.f22932b);
        Object obj = atomicReferenceFieldUpdater.get(c2508g);
        C1709l c1709l = obj instanceof C1709l ? (C1709l) obj : null;
        if (c1709l != null) {
            c1709l.n();
        }
    }

    public abstract void c0(p108ei.e eVar, Runnable runnable);

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Nj.C for r2v4 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p108ei.a, p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r1 = r3 instanceof p108ei.b
            if (r1 == 0) goto L23
            ei.b r3 = (p108ei.b) r3
            ei.e$b r1 = r2.getKey()
            kotlin.jvm.internal.l.g(r1, r0)
            if (r1 == r3) goto L18
            ei.e$b<?> r0 = r3.f57336b
            if (r0 != r1) goto L28
        L18:
            oi.l<ei.e$a, E extends B> r3 = r3.f57335a
            java.lang.Object r2 = r3.invoke(r2)
            ei.e$a r2 = (ei.e.a) r2
            if (r2 == 0) goto L28
            return r2
        L23:
            ei.d$a r0 = ei.d.a.f57340a
            if (r0 != r3) goto L28
            return r2
        L28:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Nj.C.get(ei.e$b):ei.e$a");
    }

    public void l0(p108ei.e eVar, Runnable runnable) {
        C2509h.b(this, eVar, runnable);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Nj.C for r3v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p108ei.a, p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r1 = r4 instanceof p108ei.b
            ei.f r2 = p108ei.f.f57341a
            if (r1 == 0) goto L27
            ei.b r4 = (p108ei.b) r4
            ei.e$b r1 = r3.getKey()
            kotlin.jvm.internal.l.g(r1, r0)
            if (r1 == r4) goto L1c
            ei.e$b<?> r0 = r4.f57336b
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            return r3
        L1c:
            oi.l<ei.e$a, E extends B> r4 = r4.f57335a
            java.lang.Object r4 = r4.invoke(r3)
            ei.e$a r4 = (ei.e.a) r4
            if (r4 == 0) goto L2c
            goto L2b
        L27:
            ei.d$a r0 = ei.d.a.f57340a
            if (r0 != r4) goto L2c
        L2b:
            return r2
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Nj.C.minusKey(ei.e$b):ei.e");
    }

    public boolean o0(p108ei.e eVar) {
        return !(this instanceof T0);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + K.e(this);
    }

    public C v0(int i10, String str) {
        G.b.f(i10);
        return new Uj.j(this, i10, str);
    }

    @Override // p108ei.d
    public final C2508g x(p150gi.c cVar) {
        return new C2508g(this, cVar);
    }
}
