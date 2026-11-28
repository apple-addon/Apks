package p293O;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", m24904f = "TapGestureDetector.kt", m24905l = {386, C13449BR.sourceData}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4253t1 extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14437a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14438b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ EnumC19073p f14439c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<AbstractC4228l0> f14440d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4253t1(EnumC19073p enumC19073p, C19964F<AbstractC4228l0> c19964f, Continuation<? super C4253t1> continuation) {
        super(2, continuation);
        this.f14439c = enumC19073p;
        this.f14440d = c19964f;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4253t1 c4253t1 = new C4253t1(this.f14439c, this.f14440d, continuation);
        c4253t1.f14438b = obj;
        return c4253t1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C4253t1) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4 A[LOOP:1: B:15:0x004e->B:40:0x00c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0090 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [O.l0$b, T] */
    /* JADX WARN: Type inference failed for: r0v2, types: [O.l0$a, T] */
    /* JADX WARN: Type inference failed for: r0v3, types: [O.l0$c, T] */
    /* JADX WARN: Type inference failed for: r0v5, types: [O.l0$a, T] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x009f -> B:34:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:26:0x007e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4253t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
