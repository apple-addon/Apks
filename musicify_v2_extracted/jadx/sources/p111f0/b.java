package p111f0;

import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.h;
import p173i1.InterfaceC5046c;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt$onRightClickDown$2", f = "RightClickGestures.kt", l = {32, 35}, m = "invokeSuspend", v = 1)
public final class b extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f57470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<c, Unit> f57471c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(l<? super c, Unit> lVar, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f57471c = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b bVar = new b(this.f57471c, continuation);
        bVar.f57470b = obj;
        return bVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((b) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f57469a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r7)
            goto L54
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            java.lang.Object r1 = r6.f57470b
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r7)
            goto L33
        L20:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f57470b
            r1 = r7
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            r6.f57470b = r1
            r6.f57469a = r3
            java.lang.Object r7 = E.a.b(r1, r6)
            if (r7 != r0) goto L33
            goto L53
        L33:
            i1.x r7 = (p173i1.x) r7
            r7.a()
            U0.c r3 = new U0.c
            long r4 = r7.f59533c
            r3.<init>(r4)
            oi.l<U0.c, kotlin.Unit> r7 = r6.f57471c
            r7.invoke(r3)
            r7 = 0
            r6.f57470b = r7
            r6.f57469a = r2
            O.n1$a r7 = O.n1.f14114a
            i1.p r7 = p173i1.EnumC5059p.Main
            java.lang.Object r7 = O.n1.i(r1, r7, r6)
            if (r7 != r0) goto L54
        L53:
            return r0
        L54:
            i1.x r7 = (p173i1.x) r7
            if (r7 == 0) goto L5b
            r7.a()
        L5b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p111f0.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
