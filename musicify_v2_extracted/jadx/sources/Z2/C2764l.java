package Z2;

import M0.C1640b;
import Nj.C1725t0;
import Nj.C1727u0;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p195j3.AbstractC5090j;
import p195j3.C5089i;
import p506z0.C7004v0;

/* JADX INFO: renamed from: Z2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2764l extends AbstractC5090j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC2753f0 f27796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2758i f27797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p216k3.a f27798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k1 f27799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f27800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p506z0.C0 f27801j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f27802k;
    public Object l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1725t0 f27803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Qj.y0 f27804n;

    /* JADX INFO: renamed from: Z2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f27805a;

        public a(String str) {
            this.f27805a = str;
        }

        public final boolean equals(Object obj) {
            if (super.equals(obj)) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.l.c(((a) obj).f27805a, this.f27805a);
        }
    }

    /* JADX INFO: renamed from: Z2.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f27806a;

        public b(Bundle bundle) {
            this.f27806a = bundle;
        }
    }

    /* JADX INFO: renamed from: Z2.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f27807a = new c();
    }

    /* JADX INFO: renamed from: Z2.l$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1725t0 f27808a;

        public d(C1725t0 c1725t0) {
            this.f27808a = c1725t0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2764l(AbstractC2753f0 abstractC2753f0, C2758i c2758i, Bundle bundle) {
        super(C2781u.a(c2758i.f27770a));
        p216k3.f fVar = p216k3.f.f61860a;
        k1 k1VarC = abstractC2753f0.c();
        this.f27796e = abstractC2753f0;
        this.f27797f = c2758i;
        this.f27798g = fVar;
        this.f27799h = k1VarC;
        this.f27800i = true;
        int i10 = c2758i.f27770a;
        if (Integer.MIN_VALUE <= i10 && i10 < -1) {
            throw new IllegalArgumentException("If the AppWidgetSession is not created for a bound widget, you must provide a lambda action receiver");
        }
        C7004v0 c7004v0 = C7004v0.f86196a;
        this.f27801j = new p506z0.C0(null, c7004v0);
        this.f27802k = new p506z0.C0(bundle, c7004v0);
        this.l = p042bi.y.f36259a;
        this.f27803m = C1727u0.c();
        this.f27804n = Qj.z0.a(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0111, code lost:
    
        if (r3.b(r5) == r6) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0152, code lost:
    
        if (r3.b(r5) == r6) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0165, code lost:
    
        if (r3.b(r5) == r6) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0179, code lost:
    
        if (r3.b(r5) == r6) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object j(Z2.C2764l r20, android.content.Context r21, X2.p r22, p150gi.c r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z2.C2764l.j(Z2.l, android.content.Context, X2.p, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.Map] */
    public static Object k(C2764l c2764l, Context context, Object obj, p150gi.c cVar) {
        C2768n c2768n;
        C1640b c1640bC;
        C1640b c1640bC2;
        C1640b c1640bC3;
        if (cVar instanceof C2768n) {
            c2768n = (C2768n) cVar;
            int i10 = c2768n.f27827d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2768n.f27827d = i10 - Integer.MIN_VALUE;
            } else {
                c2768n = new C2768n(c2764l, cVar);
            }
        } else {
            c2768n = new C2768n(c2764l, cVar);
        }
        Object objA = c2768n.f27825b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2768n.f27827d;
        Unit unit = null;
        if (i11 == 0) {
            p020ai.r.b(objA);
            if (obj instanceof c) {
                p216k3.h hVar = c2764l.f27796e.f27754b;
                if (hVar != null) {
                    c2768n.f27824a = c2764l;
                    c2768n.f27827d = 1;
                    objA = c2764l.f27798g.a(context, hVar, c2764l.f60082a, c2768n);
                    if (objA == aVar) {
                        return aVar;
                    }
                } else {
                    objA = null;
                }
            } else if (obj instanceof b) {
                M0.g gVarJ = M0.n.j();
                C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                if (c1640b == null || (c1640bC2 = c1640b.C(null, null)) == null) {
                    throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                }
                try {
                    M0.g gVarJ2 = c1640bC2.j();
                    try {
                        c2764l.f27802k.setValue(((b) obj).f27806a);
                        Unit unit2 = Unit.f62964a;
                        M0.g.q(gVarJ2);
                        c1640bC2.w().a();
                        c1640bC2.c();
                    } catch (Throwable th2) {
                        M0.g.q(gVarJ2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    c1640bC2.c();
                    throw th3;
                }
            } else if (obj instanceof a) {
                M0.g gVarJ3 = M0.n.j();
                C1640b c1640b2 = gVarJ3 instanceof C1640b ? (C1640b) gVarJ3 : null;
                if (c1640b2 == null || (c1640bC = c1640b2.C(null, null)) == null) {
                    throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                }
                try {
                    M0.g gVarJ4 = c1640bC.j();
                    try {
                        List list = (List) c2764l.l.get(((a) obj).f27805a);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((Y2.e) it.next()).f26605b.invoke();
                            }
                            unit = Unit.f62964a;
                        }
                        M0.g.q(gVarJ4);
                        c1640bC.w().a();
                        c1640bC.c();
                        if (unit == null) {
                            Nj.K.c(Log.w("AppWidgetSession", "Triggering Action(" + ((a) obj).f27805a + ") for session(" + c2764l.f60082a + ") failed"));
                        }
                    } catch (Throwable th4) {
                        M0.g.q(gVarJ4);
                        throw th4;
                    }
                } catch (Throwable th5) {
                    c1640bC.c();
                    throw th5;
                }
            } else {
                if (!(obj instanceof d)) {
                    throw new IllegalArgumentException("Sent unrecognized event type " + obj.getClass() + " to AppWidgetSession");
                }
                C1725t0 c1725t0 = ((d) obj).f27808a;
                if (c1725t0.isActive()) {
                    c1725t0.z0();
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c2764l = c2768n.f27824a;
        p020ai.r.b(objA);
        M0.g gVarJ5 = M0.n.j();
        C1640b c1640b3 = gVarJ5 instanceof C1640b ? (C1640b) gVarJ5 : null;
        if (c1640b3 == null || (c1640bC3 = c1640b3.C(null, null)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            M0.g gVarJ6 = c1640bC3.j();
            try {
                c2764l.f27801j.setValue(objA);
                Unit unit3 = Unit.f62964a;
                M0.g.q(gVarJ6);
                c1640bC3.w().a();
                c1640bC3.c();
                return Unit.f62964a;
            } catch (Throwable th6) {
                M0.g.q(gVarJ6);
                throw th6;
            }
        } catch (Throwable th7) {
            c1640bC3.c();
            throw th7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ad -> B:35:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object l(Z2.C2764l r7, java.util.ArrayList r8, p150gi.c r9) {
        /*
            boolean r0 = r9 instanceof Z2.C2772p
            if (r0 == 0) goto L13
            r0 = r9
            Z2.p r0 = (Z2.C2772p) r0
            int r1 = r0.f27862h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27862h = r1
            goto L18
        L13:
            Z2.p r0 = new Z2.p
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f27860f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27862h
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r7 = r0.f27859e
            int r8 = r0.f27858d
            java.util.List r2 = r0.f27857c
            java.util.List r2 = (java.util.List) r2
            Z2.l r4 = r0.f27856b
            Z2.l r5 = r0.f27855a
            p020ai.r.b(r9)
            goto Lb0
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            p020ai.r.b(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r2 = r8.iterator()
        L48:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r2.next()
            boolean r5 = r4 instanceof Z2.C2764l.a
            if (r5 == 0) goto L48
            r9.add(r4)
            goto L48
        L5a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
        L63:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r8.next()
            boolean r5 = r4 instanceof Z2.C2764l.b
            if (r5 == 0) goto L63
            r2.add(r4)
            goto L63
        L75:
            java.lang.Object r8 = p042bi.v.m0(r2)
            Z2.l$b r8 = (Z2.C2764l.b) r8
            if (r8 == 0) goto L80
            android.os.Bundle r8 = r8.f27806a
            goto L81
        L80:
            r8 = 0
        L81:
            Z2.l r2 = new Z2.l
            Z2.f0 r4 = r7.f27796e
            Z2.i r7 = r7.f27797f
            r2.<init>(r4, r7, r8)
            int r7 = r9.size()
            r8 = 0
            r4 = r2
            r5 = r4
            r2 = r9
        L92:
            if (r8 >= r7) goto Lb2
            java.lang.Object r9 = r2.get(r8)
            Z2.l$a r9 = (Z2.C2764l.a) r9
            r0.f27855a = r5
            r0.f27856b = r4
            r6 = r2
            java.util.List r6 = (java.util.List) r6
            r0.f27857c = r6
            r0.f27858d = r8
            r0.f27859e = r7
            r0.f27862h = r3
            java.lang.Object r9 = r4.i(r9, r0)
            if (r9 != r1) goto Lb0
            return r1
        Lb0:
            int r8 = r8 + r3
            goto L92
        Lb2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Z2.C2764l.l(Z2.l, java.util.ArrayList, gi.c):java.lang.Object");
    }

    @Override // p195j3.AbstractC5090j
    public final a1 a() {
        return new a1(50);
    }

    @Override // p195j3.AbstractC5090j
    public final void b() {
        this.f27803m.a(null);
    }

    @Override // p195j3.AbstractC5090j
    public final Unit c(Context context, Throwable th2) throws Throwable {
        if (!this.f27800i) {
            throw th2;
        }
        C2758i c2758i = this.f27797f;
        this.f27796e.d(context, c2758i, c2758i.f27770a, th2);
        return Unit.f62964a;
    }

    @Override // p195j3.AbstractC5090j
    public final Object d(Context context, X2.p pVar, j3.x.a aVar) {
        return j(this, context, pVar, aVar);
    }

    @Override // p195j3.AbstractC5090j
    public final Object e(Context context, Object obj, C5089i c5089i) {
        return k(this, context, obj, c5089i);
    }

    @Override // p195j3.AbstractC5090j
    public final H0.h f(Context context) {
        return new H0.h(-650544734, new C2760j(context, 0, this), true);
    }

    @Override // p195j3.AbstractC5090j
    public final Object h(ArrayList arrayList, p195j3.o oVar) {
        return l(this, arrayList, oVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(p150gi.c cVar) {
        C2774q c2774q;
        d dVar;
        if (cVar instanceof C2774q) {
            c2774q = (C2774q) cVar;
            int i10 = c2774q.f27869d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2774q.f27869d = i10 - Integer.MIN_VALUE;
            } else {
                c2774q = new C2774q(this, cVar);
            }
        } else {
            c2774q = new C2774q(this, cVar);
        }
        Object obj = c2774q.f27867b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2774q.f27869d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            d dVar2 = new d(new C1725t0(this.f27803m));
            c2774q.f27866a = dVar2;
            c2774q.f27869d = 1;
            if (i(dVar2, c2774q) == obj2) {
                return obj2;
            }
            dVar = dVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = c2774q.f27866a;
            p020ai.r.b(obj);
        }
        return dVar.f27808a;
    }
}
