package p195j3;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.LinkedHashMap;
import kotlin.Unit;
import p020ai.r;
import p129fi.a;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f60104a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f60105b;

    public q(r rVar) {
        this.f60105b = rVar;
    }

    @Override // p195j3.t
    public final Unit a(String str) {
        AbstractC5090j abstractC5090j = (AbstractC5090j) this.f60104a.remove(str);
        if (abstractC5090j != null) {
            abstractC5090j.f60085d.H(null);
            abstractC5090j.f60083b.set(false);
            abstractC5090j.b();
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        if (r10 == r1) goto L38;
     */
    @Override // p195j3.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(p195j3.AbstractC5090j r9, p150gi.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p195j3.o
            if (r0 == 0) goto L13
            r0 = r10
            j3.o r0 = (p195j3.o) r0
            int r1 = r0.f60099c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60099c = r1
            goto L18
        L13:
            j3.o r0 = new j3.o
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f60097a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60099c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r10)
            goto L72
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            p020ai.r.b(r10)
            goto La4
        L37:
            p020ai.r.b(r10)
            Pj.c r10 = r9.f60085d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L41:
            java.lang.Object r6 = r10.B()
            java.lang.Object r7 = Pj.l.b(r6)
            if (r7 == 0) goto L4e
            r2.add(r7)
        L4e:
            boolean r6 = r6 instanceof Pj.l.b
            if (r6 == 0) goto L41
            java.util.concurrent.atomic.AtomicBoolean r10 = r9.f60083b
            boolean r6 = r10.get()
            java.util.concurrent.atomic.AtomicBoolean r7 = r9.f60084c
            if (r6 == 0) goto L90
            boolean r6 = r7.get()
            if (r6 != 0) goto L90
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L69
            goto L90
        L69:
            r0.f60099c = r4
            java.lang.Object r10 = r9.h(r2, r0)
            if (r10 != r1) goto L72
            goto La3
        L72:
            r9 = r10
            j3.j r9 = (p195j3.AbstractC5090j) r9
            java.util.LinkedHashMap r8 = r8.f60104a
            java.lang.String r0 = r9.f60082a
            java.lang.Object r8 = r8.put(r0, r9)
            j3.j r8 = (p195j3.AbstractC5090j) r8
            if (r8 == 0) goto L8f
            Pj.c r9 = r8.f60085d
            r9.H(r3)
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.f60083b
            r0 = 0
            r9.set(r0)
            r8.b()
        L8f:
            return r10
        L90:
            r10.get()
            r7.get()
            r2.toString()
            r0.f60099c = r5
            java.lang.String r9 = r9.f60082a
            kotlin.Unit r8 = r8.a(r9)
            if (r8 != r1) goto La4
        La3:
            return r1
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p195j3.q.b(j3.j, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p195j3.t
    @SuppressLint({"ListIterator"})
    public final Object c(Context context, String str, c cVar) throws Throwable {
        n nVar;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f60096d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f60096d = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object objB = nVar.f60094b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = nVar.f60096d;
        if (i11 == 0) {
            r.b(objB);
            K.a aVar2 = this.f60105b.f60108c;
            nVar.f60093a = str;
            nVar.f60096d = 1;
            objB = aVar2.b(context, str, nVar);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = nVar.f60093a;
            r.b(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        AbstractC5090j abstractC5090j = (AbstractC5090j) this.f60104a.get(str);
        return Boolean.valueOf((abstractC5090j != null ? abstractC5090j.f60083b.get() : false) && zBooleanValue);
    }

    @Override // p195j3.t
    public final AbstractC5090j d(String str) {
        return (AbstractC5090j) this.f60104a.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e5, code lost:
    
        if (r0 == r3) goto L29;
     */
    @Override // p195j3.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(android.content.Context r26, Z2.C2764l r27, p150gi.c r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p195j3.q.e(android.content.Context, Z2.l, gi.c):java.lang.Object");
    }
}
