package Qj;

import T4.C2355e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0<T> implements InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1833h<T> f15941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2355e f15942b;

    public C0(InterfaceC1833h interfaceC1833h, C2355e c2355e) {
        this.f15941a = interfaceC1833h;
        this.f15942b = c2355e;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if (((Qj.C0) r7).c(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(p150gi.c r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof Qj.B0
            if (r0 == 0) goto L13
            r0 = r8
            Qj.B0 r0 = (Qj.B0) r0
            int r1 = r0.f15931e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15931e = r1
            goto L18
        L13:
            Qj.B0 r0 = new Qj.B0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f15929c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15931e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L74
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            Rj.w r7 = r0.f15928b
            Qj.C0 r2 = r0.f15927a
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L3a
            goto L5b
        L3a:
            r8 = move-exception
            goto L7e
        L3c:
            p020ai.r.b(r8)
            Rj.w r8 = new Rj.w
            Qj.h<T> r2 = r7.f15941a
            ei.e r5 = r0.getContext()
            r8.<init>(r2, r5)
            T4.e r2 = r7.f15942b     // Catch: java.lang.Throwable -> L7a
            r0.f15927a = r7     // Catch: java.lang.Throwable -> L7a
            r0.f15928b = r8     // Catch: java.lang.Throwable -> L7a
            r0.f15931e = r4     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L7a
            if (r2 != r1) goto L59
            goto L73
        L59:
            r2 = r7
            r7 = r8
        L5b:
            r7.releaseIntercepted()
            Qj.h<T> r7 = r2.f15941a
            boolean r8 = r7 instanceof Qj.C0
            if (r8 == 0) goto L77
            Qj.C0 r7 = (Qj.C0) r7
            r8 = 0
            r0.f15927a = r8
            r0.f15928b = r8
            r0.f15931e = r3
            java.lang.Object r7 = r7.c(r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L77:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L7a:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L7e:
            r7.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.C0.c(gi.c):java.lang.Object");
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        return this.f15941a.emit(t9, continuation);
    }
}
