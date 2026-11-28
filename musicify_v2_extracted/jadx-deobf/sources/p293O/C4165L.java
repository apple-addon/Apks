package p293O;

import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import p683i1.C19072o;
import p683i1.C19081x;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", m24904f = "DragGestureDetector.kt", m24905l = {1026, 1048}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4165L extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19072o f13959a;

    /* JADX INFO: renamed from: b */
    public int f13960b;

    /* JADX INFO: renamed from: c */
    public int f13961c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f13962d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19960B f13963e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19964F<C19081x> f13964f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C19964F<C19081x> f13965g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4165L(C19960B c19960b, C19964F<C19081x> c19964f, C19964F<C19081x> c19964f2, Continuation<? super C4165L> continuation) {
        super(2, continuation);
        this.f13963e = c19960b;
        this.f13964f = c19964f;
        this.f13965g = c19964f2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4165L c4165l = new C4165L(this.f13963e, this.f13964f, this.f13965g, continuation);
        c4165l.f13962d = obj;
        return c4165l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C4165L) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a A[LOOP:2: B:16:0x005b->B:20:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x006e A[EDGE_INSN: B:75:0x006e->B:22:0x006e BREAK  A[LOOP:2: B:16:0x005b->B:20:0x006a], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [T, i1.x] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00be -> B:40:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4165L.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
