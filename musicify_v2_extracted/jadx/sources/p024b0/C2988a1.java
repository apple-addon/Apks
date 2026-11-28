package p024b0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p173i1.InterfaceC5046c;
import p173i1.x;
import p308oi.p;

/* JADX INFO: renamed from: b0.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {77, 81}, m = "invokeSuspend", v = 1)
public final class C2988a1 extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f34463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3024m1 f34466d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2988a1(InterfaceC3024m1 interfaceC3024m1, Continuation<? super C2988a1> continuation) {
        super(2, continuation);
        this.f34466d = interfaceC3024m1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2988a1 c2988a1 = new C2988a1(this.f34466d, continuation);
        c2988a1.f34465c = obj;
        return c2988a1;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((C2988a1) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        return r0;
     */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:17:0x0054). Please report as a decompilation issue!!! */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f34464b
            r2 = 1
            r3 = 2
            b0.m1 r4 = r12.f34466d
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            i1.x r1 = r12.f34463a
            java.lang.Object r2 = r12.f34465c
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            p020ai.r.b(r13)
            goto L54
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L20:
            java.lang.Object r1 = r12.f34465c
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r13)
            goto L3c
        L28:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f34465c
            r1 = r13
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            r12.f34465c = r1
            r12.f34464b = r2
            r13 = 0
            java.lang.Object r13 = O.n1.c(r1, r13, r12, r3)
            if (r13 != r0) goto L3c
            goto L53
        L3c:
            i1.x r13 = (p173i1.x) r13
            long r5 = r13.f59533c
            r4.b()
            r2 = r1
            r1 = r13
        L45:
            r12.f34465c = r2
            r12.f34463a = r1
            r12.f34464b = r3
            i1.p r13 = p173i1.EnumC5059p.Main
            java.lang.Object r13 = r2.H1(r13, r12)
            if (r13 != r0) goto L54
        L53:
            return r0
        L54:
            i1.o r13 = (p173i1.C5058o) r13
            java.lang.Object r13 = r13.f59518a
            r5 = r13
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 0
        L60:
            if (r6 >= r5) goto L7a
            java.lang.Object r7 = r13.get(r6)
            i1.x r7 = (p173i1.x) r7
            long r8 = r7.f59531a
            long r10 = r1.f59531a
            boolean r8 = p173i1.w.a(r8, r10)
            if (r8 == 0) goto L77
            boolean r7 = r7.f59534d
            if (r7 == 0) goto L77
            goto L45
        L77:
            int r6 = r6 + 1
            goto L60
        L7a:
            r4.d()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p024b0.C2988a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
