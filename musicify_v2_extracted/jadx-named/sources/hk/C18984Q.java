package hk;

import ai.C8524a;
import ai.C8526c;
import ai.C8541r;
import fi.C18478d;
import fi.C18479e;
import fi.EnumC18475a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p371Re.C5266e;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18809d;
import p660gk.C18814i;
import p660gk.C18825t;
import p660gk.C18828w;
import p660gk.C18830y;

/* JADX INFO: renamed from: hk.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18984Q {

    /* JADX INFO: renamed from: a */
    public final AbstractC18993a f60860a;

    /* JADX INFO: renamed from: b */
    public final boolean f60861b;

    /* JADX INFO: renamed from: c */
    public int f60862c;

    public C18984Q(C18814i c18814i, AbstractC18993a abstractC18993a) {
        this.f60860a = abstractC18993a;
        this.f60861b = c18814i.f60483c;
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
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m25180a(hk.C18984Q r12, ai.AbstractC8525b r13, gi.AbstractC18773a r14) {
        /*
            boolean r0 = r14 instanceof hk.C18983P
            if (r0 == 0) goto L13
            r0 = r14
            hk.P r0 = (hk.C18983P) r0
            int r1 = r0.f60859g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60859g = r1
            goto L18
        L13:
            hk.P r0 = new hk.P
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f60857e
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f60859g
            r3 = 0
            r4 = 6
            r5 = 0
            r6 = 7
            r7 = 4
            r8 = 1
            if (r2 == 0) goto L40
            if (r2 != r8) goto L38
            java.lang.String r12 = r0.f60856d
            java.util.LinkedHashMap r13 = r0.f60855c
            hk.Q r2 = r0.f60854b
            ai.b r9 = r0.f60853a
            ai.C8541r.m11034b(r14)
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
            ai.C8541r.m11034b(r14)
            hk.a r14 = r12.f60860a
            byte r2 = r14.m25212g(r4)
            byte r9 = r14.m25222w()
            if (r9 == r7) goto Lbf
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
        L54:
            hk.a r9 = r12.f60860a
            boolean r10 = r9.mo25192c()
            if (r10 == 0) goto La9
            boolean r2 = r12.f60861b
            if (r2 == 0) goto L65
            java.lang.String r2 = r9.m25216l()
            goto L69
        L65:
            java.lang.String r2 = r9.m25214j()
        L69:
            r10 = 5
            r9.m25212g(r10)
            kotlin.Unit r9 = kotlin.Unit.f64582a
            r0.f60853a = r13
            r0.f60854b = r12
            r0.f60855c = r14
            r0.f60856d = r2
            r0.f60859g = r8
            fi.a r9 = r13.mo11029a(r9, r0)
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
            gk.l r14 = (p660gk.AbstractC18817l) r14
            r0.put(r12, r14)
            hk.a r12 = r2.f60860a
            byte r12 = r12.mo25194f()
            if (r12 == r7) goto La3
            if (r12 != r6) goto L9b
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            goto La9
        L9b:
            hk.a r12 = r2.f60860a
            java.lang.String r13 = "Expected end of the object or comma"
            hk.AbstractC18993a.m25205r(r12, r13, r3, r5, r4)
            throw r5
        La3:
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            r0 = r9
            goto L54
        La9:
            hk.a r12 = r12.f60860a
            if (r2 != r4) goto Lb1
            r12.m25212g(r6)
            goto Lb3
        Lb1:
            if (r2 == r7) goto Lb9
        Lb3:
            gk.y r12 = new gk.y
            r12.<init>(r14)
            return r12
        Lb9:
            java.lang.String r13 = "object"
            p295O1.C4303q.m6513l(r12, r13)
            throw r5
        Lbf:
            java.lang.String r12 = "Unexpected leading comma"
            hk.AbstractC18993a.m25205r(r14, r12, r3, r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hk.C18984Q.m25180a(hk.Q, ai.b, gi.a):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC18817l m25181b() {
        AbstractC18817l c18830y;
        Object obj;
        Object objInvoke;
        AbstractC18993a abstractC18993a = this.f60860a;
        byte bM25222w = abstractC18993a.m25222w();
        if (bM25222w == 1) {
            return m25183d(true);
        }
        if (bM25222w == 0) {
            return m25183d(false);
        }
        if (bM25222w != 6) {
            if (bM25222w == 8) {
                return m25182c();
            }
            AbstractC18993a.m25205r(abstractC18993a, "Cannot read Json element because of unexpected ".concat(C5266e.m7720e(bM25222w)), 0, null, 6);
            throw null;
        }
        int i10 = this.f60862c + 1;
        this.f60862c = i10;
        if (i10 == 200) {
            C18982O c18982o = new C18982O(this, null);
            Unit unit = Unit.f64582a;
            EnumC18475a enumC18475a = C8524a.f29513a;
            C8526c c8526c = new C8526c();
            c8526c.f29514a = c18982o;
            c8526c.f29515b = unit;
            c8526c.f29516c = c8526c;
            EnumC18475a enumC18475a2 = C8524a.f29513a;
            c8526c.f29517d = enumC18475a2;
            while (true) {
                obj = c8526c.f29517d;
                Continuation<? super AbstractC18817l> continuation = c8526c.f29516c;
                if (continuation == null) {
                    break;
                }
                if (C19981l.m26521c(enumC18475a2, obj)) {
                    try {
                        C18982O c18982o2 = c8526c.f29514a;
                        Unit unit2 = c8526c.f29515b;
                        if (c18982o2 == null) {
                            C19981l.m26525g(c18982o2, "<this>");
                            InterfaceC18310e context = continuation.getContext();
                            Continuation<? super AbstractC18817l> c18478d = context == C18311f.f58862a ? new C18478d(continuation) : new C18479e(continuation, context);
                            C19968J.m26506d(3, c18982o2);
                            objInvoke = c18982o2.invoke(c8526c, unit2, c18478d);
                        } else {
                            C19968J.m26506d(3, c18982o2);
                            objInvoke = c18982o2.invoke(c8526c, unit2, continuation);
                        }
                        if (objInvoke != EnumC18475a.COROUTINE_SUSPENDED) {
                            continuation.resumeWith(objInvoke);
                        }
                    } catch (Throwable th2) {
                        continuation.resumeWith(C8541r.m11033a(th2));
                    }
                } else {
                    c8526c.f29517d = enumC18475a2;
                    continuation.resumeWith(obj);
                }
            }
            C8541r.m11034b(obj);
            c18830y = (AbstractC18817l) obj;
        } else {
            byte bM25212g = abstractC18993a.m25212g((byte) 6);
            if (abstractC18993a.m25222w() == 4) {
                AbstractC18993a.m25205r(abstractC18993a, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (abstractC18993a.mo25192c()) {
                String strM25216l = this.f60861b ? abstractC18993a.m25216l() : abstractC18993a.m25214j();
                abstractC18993a.m25212g((byte) 5);
                linkedHashMap.put(strM25216l, m25181b());
                bM25212g = abstractC18993a.mo25194f();
                if (bM25212g != 4) {
                    if (bM25212g == 7) {
                        break;
                    }
                    AbstractC18993a.m25205r(abstractC18993a, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bM25212g == 6) {
                abstractC18993a.m25212g((byte) 7);
            } else if (bM25212g == 4) {
                C4303q.m6513l(abstractC18993a, "object");
                throw null;
            }
            c18830y = new C18830y(linkedHashMap);
        }
        this.f60862c--;
        return c18830y;
    }

    /* JADX INFO: renamed from: c */
    public final C18809d m25182c() {
        AbstractC18993a abstractC18993a = this.f60860a;
        byte bMo25194f = abstractC18993a.mo25194f();
        if (abstractC18993a.m25222w() == 4) {
            AbstractC18993a.m25205r(abstractC18993a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC18993a.mo25192c()) {
            arrayList.add(m25181b());
            bMo25194f = abstractC18993a.mo25194f();
            if (bMo25194f != 4) {
                boolean z10 = bMo25194f == 9;
                int i10 = abstractC18993a.f60892a;
                if (!z10) {
                    AbstractC18993a.m25205r(abstractC18993a, "Expected end of the array or comma", i10, null, 4);
                    throw null;
                }
            }
        }
        if (bMo25194f == 8) {
            abstractC18993a.m25212g((byte) 9);
        } else if (bMo25194f == 4) {
            C4303q.m6513l(abstractC18993a, "array");
            throw null;
        }
        return new C18809d(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC18803B m25183d(boolean z10) {
        AbstractC18993a abstractC18993a = this.f60860a;
        String strM25216l = (this.f60861b || !z10) ? abstractC18993a.m25216l() : abstractC18993a.m25214j();
        return (z10 || !C19981l.m26521c(strM25216l, "null")) ? new C18825t(strM25216l, z10, null) : C18828w.INSTANCE;
    }
}
