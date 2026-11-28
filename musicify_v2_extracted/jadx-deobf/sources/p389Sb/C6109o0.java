package p389Sb;

import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p418U.C6509L;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Sb.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.ComposeDragAndDropKt$rememberDragDropState$1$1", m24904f = "ComposeDragAndDrop.kt", m24905l = {75, 76}, m24906m = "invokeSuspend")
public final class C6109o0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f20610a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5948S0 f20611b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6509L f20612c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6109o0(C5948S0 c5948s0, C6509L c6509l, Continuation<? super C6109o0> continuation) {
        super(2, continuation);
        this.f20611b = c5948s0;
        this.f20612c = c6509l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6109o0(this.f20611b, this.f20612c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6109o0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r4.f20610a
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
            ai.C8541r.m11034b(r5)
            goto L29
        L19:
            ai.C8541r.m11034b(r5)
        L1c:
            Sb.S0 r5 = r4.f20611b
            Pj.c r5 = r5.f20035g
            r4.f20610a = r3
            java.lang.Object r5 = r5.mo6939F(r4)
            if (r5 != r0) goto L29
            goto L39
        L29:
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r4.f20610a = r2
            U.L r1 = r4.f20612c
            java.lang.Object r5 = p067D1.C0748c.m1382w(r1, r5, r4)
            if (r5 != r0) goto L1c
        L39:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p389Sb.C6109o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
