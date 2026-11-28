package p292Nj;

import gi.AbstractC18775c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p436Uj.C6880g;
import p436Uj.C6881h;
import p436Uj.C6883j;
import p625ei.AbstractC18306a;
import p625ei.AbstractC18307b;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4044C extends AbstractC18306a implements InterfaceC18309d {

    /* JADX INFO: renamed from: a */
    public static final a f13733a = new a(InterfaceC18309d.a.f58861a, new C4042B(0));

    /* JADX INFO: renamed from: Nj.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18307b<InterfaceC18309d, AbstractC4044C> {
    }

    public AbstractC4044C() {
        super(InterfaceC18309d.a.f58861a);
    }

    @Override // p625ei.InterfaceC18309d
    /* JADX INFO: renamed from: b */
    public final void mo6123b(Continuation<?> continuation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C19981l.m26523e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        C6880g c6880g = (C6880g) continuation;
        do {
            atomicReferenceFieldUpdater = C6880g.f23218h;
        } while (atomicReferenceFieldUpdater.get(c6880g) == C6881h.f23224b);
        Object obj = atomicReferenceFieldUpdater.get(c6880g);
        C4111l c4111l = obj instanceof C4111l ? (C4111l) obj : null;
        if (c4111l != null) {
            c4111l.m6241n();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public abstract void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable);

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Nj.C for r2v4 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p625ei.AbstractC18306a, p625ei.InterfaceC18310e
    public final <E extends p625ei.InterfaceC18310e.a> E get(p625ei.InterfaceC18310e.b<E> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.C19981l.m26525g(r3, r0)
            boolean r1 = r3 instanceof p625ei.AbstractC18307b
            if (r1 == 0) goto L23
            ei.b r3 = (p625ei.AbstractC18307b) r3
            ei.e$b r1 = r2.getKey()
            kotlin.jvm.internal.C19981l.m26525g(r1, r0)
            if (r1 == r3) goto L18
            ei.e$b<?> r0 = r3.f58857b
            if (r0 != r1) goto L28
        L18:
            oi.l<ei.e$a, E extends B> r3 = r3.f58856a
            java.lang.Object r2 = r3.invoke(r2)
            ei.e$a r2 = (p625ei.InterfaceC18310e.a) r2
            if (r2 == 0) goto L28
            return r2
        L23:
            ei.d$a r0 = p625ei.InterfaceC18309d.a.f58861a
            if (r0 != r3) goto L28
            return r2
        L28:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p292Nj.AbstractC4044C.get(ei.e$b):ei.e$a");
    }

    /* JADX INFO: renamed from: l0 */
    public void mo6125l0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        C6881h.m9250b(this, interfaceC18310e, runnable);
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
    @Override // p625ei.AbstractC18306a, p625ei.InterfaceC18310e
    public final p625ei.InterfaceC18310e minusKey(p625ei.InterfaceC18310e.b<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.C19981l.m26525g(r4, r0)
            boolean r1 = r4 instanceof p625ei.AbstractC18307b
            ei.f r2 = p625ei.C18311f.f58862a
            if (r1 == 0) goto L27
            ei.b r4 = (p625ei.AbstractC18307b) r4
            ei.e$b r1 = r3.getKey()
            kotlin.jvm.internal.C19981l.m26525g(r1, r0)
            if (r1 == r4) goto L1c
            ei.e$b<?> r0 = r4.f58857b
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            return r3
        L1c:
            oi.l<ei.e$a, E extends B> r4 = r4.f58856a
            java.lang.Object r4 = r4.invoke(r3)
            ei.e$a r4 = (p625ei.InterfaceC18310e.a) r4
            if (r4 == 0) goto L2c
            goto L2b
        L27:
            ei.d$a r0 = p625ei.InterfaceC18309d.a.f58861a
            if (r0 != r4) goto L2c
        L2b:
            return r2
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p292Nj.AbstractC4044C.minusKey(ei.e$b):ei.e");
    }

    /* JADX INFO: renamed from: o0 */
    public boolean mo6126o0(InterfaceC18310e interfaceC18310e) {
        return !(this instanceof C4078T0);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + C4060K.m6153e(this);
    }

    /* JADX INFO: renamed from: v0 */
    public AbstractC4044C mo6127v0(int i10, String str) {
        C1477b.m2532f(i10);
        return new C6883j(this, i10, str);
    }

    @Override // p625ei.InterfaceC18309d
    /* JADX INFO: renamed from: x */
    public final C6880g mo6128x(AbstractC18775c abstractC18775c) {
        return new C6880g(this, abstractC18775c);
    }
}
