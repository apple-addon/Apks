package p293O;

import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p128Fj.AbstractC1462k;
import p170I.C2162x0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1", m24904f = "MouseWheelScrollable.kt", m24905l = {207}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4264x0 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Object f14490a;

    /* JADX INFO: renamed from: b */
    public int f14491b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f14492c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2162x0 f14493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4264x0(C2162x0 c2162x0, Continuation continuation) {
        super(2, continuation);
        this.f14493d = c2162x0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4264x0 c4264x0 = new C4264x0(this.f14493d, continuation);
        c4264x0.f14492c = obj;
        return c4264x0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC1462k<Object> abstractC1462k, Continuation<? super Unit> continuation) {
        return ((C4264x0) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:15:0x0039). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0038 -> B:15:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x003b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r4.f14491b
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r4.f14490a
            java.lang.Object r3 = r4.f14492c
            Fj.k r3 = (p128Fj.AbstractC1462k) r3
            ai.C8541r.m11034b(r5)
            goto L39
        L13:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1b:
            ai.C8541r.m11034b(r5)
            java.lang.Object r5 = r4.f14492c
            Fj.k r5 = (p128Fj.AbstractC1462k) r5
            r3 = r5
        L23:
            I.x0 r5 = r4.f14493d
            java.lang.Object r1 = r5.invoke()
            if (r1 == 0) goto L38
            r4.f14492c = r3
            r4.f14490a = r1
            r4.f14491b = r2
            fi.a r5 = r3.mo2501a(r1, r4)
            if (r5 != r0) goto L39
            return r0
        L38:
            r1 = 0
        L39:
            if (r1 != 0) goto L23
            kotlin.Unit r4 = kotlin.Unit.f64582a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4264x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
