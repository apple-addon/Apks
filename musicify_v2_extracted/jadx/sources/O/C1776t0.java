package O;

import I.C1253n;
import I.C1255o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", f = "MouseWheelScrollable.kt", l = {BR.navBarHeight, BR.offline, BR.pointerHeight}, m = "invokeSuspend", v = 1)
public final class C1776t0 extends p150gi.i implements p308oi.p<B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.B f14245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.B f14246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f14249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f14250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<C1253n<Float, C1255o>> f14251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<C1767o0.a> f14252h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f14253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1767o0 f14254k;
    public final /* synthetic */ float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ m1 f14255x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1776t0(kotlin.jvm.internal.C c10, kotlin.jvm.internal.F<C1253n<Float, C1255o>> f10, kotlin.jvm.internal.F<C1767o0.a> f11, float f12, C1767o0 c1767o0, float f13, m1 m1Var, Continuation<? super C1776t0> continuation) {
        super(2, continuation);
        this.f14250f = c10;
        this.f14251g = f10;
        this.f14252h = f11;
        this.f14253j = f12;
        this.f14254k = c1767o0;
        this.l = f13;
        this.f14255x = m1Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1776t0 c1776t0 = new C1776t0(this.f14250f, this.f14251g, this.f14252h, this.f14253j, this.f14254k, this.l, this.f14255x, continuation);
        c1776t0.f14249e = obj;
        return c1776t0;
    }

    @Override // p308oi.p
    public final Object invoke(B0 b10, Continuation<? super Unit> continuation) {
        return ((C1776t0) create(b10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:26:0x014d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0153  */
    /* JADX WARN: Code duplicated, block: B:32:0x0159  */
    /* JADX WARN: Code duplicated, block: B:35:0x0176  */
    /* JADX WARN: Code duplicated, block: B:42:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [I.n, T] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0176 -> B:36:0x0177). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0189 -> B:37:0x0184). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.C1776t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
