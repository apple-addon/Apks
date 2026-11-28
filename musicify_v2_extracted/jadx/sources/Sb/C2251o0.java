package Sb;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sb.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.ComposeDragAndDropKt$rememberDragDropState$1$1", f = "ComposeDragAndDrop.kt", l = {75, 76}, m = "invokeSuspend")
public final class C2251o0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S0 f20350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U.L f20351c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2251o0(S0 s10, U.L l, Continuation<? super C2251o0> continuation) {
        super(2, continuation);
        this.f20350b = s10;
        this.f20351c = l;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2251o0(this.f20350b, this.f20351c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2251o0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0029 A[PHI: r5
      0x0029: PHI (r5v4 java.lang.Object) = (r5v3 java.lang.Object), (r5v0 java.lang.Object) binds: [B:12:0x0026, B:9:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0037 -> B:11:0x001c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f20349a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L19
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            goto L29
        L19:
            p020ai.r.b(r5)
        L1c:
            Sb.S0 r5 = r4.f20350b
            Pj.c r5 = r5.f19780g
            r4.f20349a = r3
            java.lang.Object r5 = r5.F(r4)
            if (r5 != r0) goto L29
            goto L39
        L29:
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r4.f20349a = r2
            U.L r1 = r4.f20351c
            java.lang.Object r5 = D1.c.w(r1, r5, r4)
            if (r5 != r0) goto L1c
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Sb.C2251o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
