package O;

import I.C1273x0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$untilNull$1", f = "MouseWheelScrollable.kt", l = {207}, m = "invokeSuspend", v = 1)
public final class C1784x0 extends p150gi.h implements p308oi.p<Fj.k<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f14309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f14311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1273x0 f14312d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1784x0(C1273x0 c1273x0, Continuation continuation) {
        super(2, continuation);
        this.f14312d = c1273x0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1784x0 c1784x0 = new C1784x0(this.f14312d, continuation);
        c1784x0.f14311c = obj;
        return c1784x0;
    }

    @Override // p308oi.p
    public final Object invoke(Fj.k<Object> kVar, Continuation<? super Unit> continuation) {
        return ((C1784x0) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f14310b
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r4.f14309a
            java.lang.Object r3 = r4.f14311c
            Fj.k r3 = (Fj.k) r3
            p020ai.r.b(r5)
            goto L39
        L13:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1b:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f14311c
            Fj.k r5 = (Fj.k) r5
            r3 = r5
        L23:
            I.x0 r5 = r4.f14312d
            java.lang.Object r1 = r5.invoke()
            if (r1 == 0) goto L38
            r4.f14311c = r3
            r4.f14309a = r1
            r4.f14310b = r2
            fi.a r5 = r3.a(r1, r4)
            if (r5 != r0) goto L39
            return r0
        L38:
            r1 = 0
        L39:
            if (r1 != 0) goto L23
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: O.C1784x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
