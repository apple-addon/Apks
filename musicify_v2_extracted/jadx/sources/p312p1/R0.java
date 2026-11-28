package p312p1;

import kotlin.jvm.internal.n;
import p020ai.h;
import p020ai.r;
import p150gi.c;
import p291o1.C5571k;
import p291o1.q0;
import p308oi.p;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f67833a = new E1(a.f67834a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<C5663i0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f67834a = new a(0);

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ C5663i0 invoke() {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final p129fi.a a(Q0 q2, p pVar, c cVar) {
        S0 s10;
        if (cVar instanceof S0) {
            s10 = (S0) cVar;
            int i10 = s10.f67836b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s10.f67836b = i10 - Integer.MIN_VALUE;
            } else {
                s10 = new S0(cVar);
            }
        } else {
            s10 = new S0(cVar);
        }
        Object obj = s10.f67835a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = s10.f67836b;
        if (i11 == 0) {
            r.b(obj);
            if (!q2.g().f14366H) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            q0 q0VarH = C5571k.h(q2);
            C5663i0 c5663i0 = (C5663i0) C5571k.g(q2).f66487e0.a(f67833a);
            s10.f67836b = 1;
            if (b(q0VarH, c5663i0, pVar, s10) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r5.b(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r6.a(r5, r7, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p129fi.a b(p291o1.q0 r5, p312p1.C5663i0 r6, p308oi.p r7, p150gi.c r8) {
        /*
            boolean r0 = r8 instanceof p312p1.T0
            if (r0 == 0) goto L13
            r0 = r8
            p1.T0 r0 = (p312p1.T0) r0
            int r1 = r0.f67851b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67851b = r1
            goto L18
        L13:
            p1.T0 r0 = new p1.T0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f67850a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67851b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            p020ai.r.b(r8)
            goto L53
        L32:
            p020ai.r.b(r8)
            goto L44
        L36:
            p020ai.r.b(r8)
            if (r6 != 0) goto L4a
            r0.f67851b = r4
            fi.a r5 = r5.b(r7, r0)
            if (r5 != r1) goto L44
            goto L52
        L44:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
        L4a:
            r0.f67851b = r3
            fi.a r5 = r6.a(r5, r7, r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p312p1.R0.b(o1.q0, p1.i0, oi.p, gi.c):fi.a");
    }
}
