package hk;

import Re.C1906e;
import gk.C5006d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.C2821a;
import p020ai.C2823c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC5019a f59298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f59299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59300c;

    public Q(gk.i iVar, AbstractC5019a abstractC5019a) {
        this.f59298a = abstractC5019a;
        this.f59299b = iVar.f58923c;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0080 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(hk.Q r12, p020ai.AbstractC2822b r13, p150gi.a r14) {
        /*
            boolean r0 = r14 instanceof hk.P
            if (r0 == 0) goto L13
            r0 = r14
            hk.P r0 = (hk.P) r0
            int r1 = r0.f59297g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59297g = r1
            goto L18
        L13:
            hk.P r0 = new hk.P
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f59295e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f59297g
            r3 = 0
            r4 = 6
            r5 = 0
            r6 = 7
            r7 = 4
            r8 = 1
            if (r2 == 0) goto L40
            if (r2 != r8) goto L38
            java.lang.String r12 = r0.f59294d
            java.util.LinkedHashMap r13 = r0.f59293c
            hk.Q r2 = r0.f59292b
            ai.b r9 = r0.f59291a
            p020ai.r.b(r14)
            r11 = r0
            r0 = r13
            r13 = r9
        L36:
            r9 = r11
            goto L87
        L38:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L40:
            p020ai.r.b(r14)
            hk.a r14 = r12.f59298a
            byte r2 = r14.g(r4)
            byte r9 = r14.w()
            if (r9 == r7) goto Lbf
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
        L54:
            hk.a r9 = r12.f59298a
            boolean r10 = r9.c()
            if (r10 == 0) goto La9
            boolean r2 = r12.f59299b
            if (r2 == 0) goto L65
            java.lang.String r2 = r9.l()
            goto L69
        L65:
            java.lang.String r2 = r9.j()
        L69:
            r10 = 5
            r9.g(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            r0.f59291a = r13
            r0.f59292b = r12
            r0.f59293c = r14
            r0.f59294d = r2
            r0.f59297g = r8
            fi.a r9 = r13.a(r9, r0)
            if (r9 != r1) goto L80
            return r1
        L80:
            r11 = r2
            r2 = r12
            r12 = r11
            r11 = r0
            r0 = r14
            r14 = r9
            goto L36
        L87:
            gk.l r14 = (gk.l) r14
            r0.put(r12, r14)
            hk.a r12 = r2.f59298a
            byte r12 = r12.f()
            if (r12 == r7) goto La3
            if (r12 != r6) goto L9b
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            goto La9
        L9b:
            hk.a r12 = r2.f59298a
            java.lang.String r13 = "Expected end of the object or comma"
            hk.AbstractC5019a.r(r12, r13, r3, r5, r4)
            throw r5
        La3:
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            r0 = r9
            goto L54
        La9:
            hk.a r12 = r12.f59298a
            if (r2 != r4) goto Lb1
            r12.g(r6)
            goto Lb3
        Lb1:
            if (r2 == r7) goto Lb9
        Lb3:
            gk.y r12 = new gk.y
            r12.<init>(r14)
            return r12
        Lb9:
            java.lang.String r13 = "object"
            O1.q.l(r12, r13)
            throw r5
        Lbf:
            java.lang.String r12 = "Unexpected leading comma"
            hk.AbstractC5019a.r(r14, r12, r3, r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hk.Q.a(hk.Q, ai.b, gi.a):java.lang.Object");
    }

    public final gk.l b() {
        gk.l yVar;
        Object obj;
        Object objInvoke;
        AbstractC5019a abstractC5019a = this.f59298a;
        byte bW = abstractC5019a.w();
        if (bW == 1) {
            return d(true);
        }
        if (bW == 0) {
            return d(false);
        }
        if (bW != 6) {
            if (bW == 8) {
                return c();
            }
            AbstractC5019a.r(abstractC5019a, "Cannot read Json element because of unexpected ".concat(C1906e.e(bW)), 0, null, 6);
            throw null;
        }
        int i10 = this.f59300c + 1;
        this.f59300c = i10;
        if (i10 == 200) {
            O o10 = new O(this, null);
            Unit unit = Unit.f62964a;
            p129fi.a aVar = C2821a.f29099a;
            C2823c c2823c = new C2823c();
            c2823c.f29100a = o10;
            c2823c.f29101b = unit;
            c2823c.f29102c = c2823c;
            p129fi.a aVar2 = C2821a.f29099a;
            c2823c.f29103d = aVar2;
            while (true) {
                obj = c2823c.f29103d;
                Continuation<? super gk.l> continuation = c2823c.f29102c;
                if (continuation == null) {
                    break;
                }
                if (kotlin.jvm.internal.l.c(aVar2, obj)) {
                    try {
                        O o11 = c2823c.f29100a;
                        Unit unit2 = c2823c.f29101b;
                        if (o11 == null) {
                            kotlin.jvm.internal.l.g(o11, "<this>");
                            p108ei.e context = continuation.getContext();
                            Continuation<? super gk.l> dVar = context == p108ei.f.f57341a ? new p129fi.d(continuation) : new p129fi.e(continuation, context);
                            kotlin.jvm.internal.J.d(3, o11);
                            objInvoke = o11.invoke(c2823c, unit2, dVar);
                        } else {
                            kotlin.jvm.internal.J.d(3, o11);
                            objInvoke = o11.invoke(c2823c, unit2, continuation);
                        }
                        if (objInvoke != p129fi.a.COROUTINE_SUSPENDED) {
                            continuation.resumeWith(objInvoke);
                        }
                    } catch (Throwable th2) {
                        continuation.resumeWith(p020ai.r.a(th2));
                    }
                } else {
                    c2823c.f29103d = aVar2;
                    continuation.resumeWith(obj);
                }
            }
            p020ai.r.b(obj);
            yVar = (gk.l) obj;
        } else {
            byte bG = abstractC5019a.g((byte) 6);
            if (abstractC5019a.w() == 4) {
                AbstractC5019a.r(abstractC5019a, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (abstractC5019a.c()) {
                String strL = this.f59299b ? abstractC5019a.l() : abstractC5019a.j();
                abstractC5019a.g((byte) 5);
                linkedHashMap.put(strL, b());
                bG = abstractC5019a.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    AbstractC5019a.r(abstractC5019a, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                abstractC5019a.g((byte) 7);
            } else if (bG == 4) {
                O1.q.l(abstractC5019a, "object");
                throw null;
            }
            yVar = new gk.y(linkedHashMap);
        }
        this.f59300c--;
        return yVar;
    }

    public final C5006d c() {
        AbstractC5019a abstractC5019a = this.f59298a;
        byte bF = abstractC5019a.f();
        if (abstractC5019a.w() == 4) {
            AbstractC5019a.r(abstractC5019a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC5019a.c()) {
            arrayList.add(b());
            bF = abstractC5019a.f();
            if (bF != 4) {
                boolean z10 = bF == 9;
                int i10 = abstractC5019a.f59330a;
                if (!z10) {
                    AbstractC5019a.r(abstractC5019a, "Expected end of the array or comma", i10, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            abstractC5019a.g((byte) 9);
        } else if (bF == 4) {
            O1.q.l(abstractC5019a, "array");
            throw null;
        }
        return new C5006d(arrayList);
    }

    public final gk.B d(boolean z10) {
        AbstractC5019a abstractC5019a = this.f59298a;
        String strL = (this.f59299b || !z10) ? abstractC5019a.l() : abstractC5019a.j();
        return (z10 || !kotlin.jvm.internal.l.c(strL, "null")) ? new gk.t(strL, z10, null) : gk.w.INSTANCE;
    }
}
