package p293O;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19964F;
import p170I.C2131n;
import p170I.C2134o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.navBarHeight, C13449BR.offline, C13449BR.pointerHeight}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4252t0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4145B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19960B f14425a;

    /* JADX INFO: renamed from: b */
    public C19960B f14426b;

    /* JADX INFO: renamed from: c */
    public int f14427c;

    /* JADX INFO: renamed from: d */
    public int f14428d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f14429e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19961C f14430f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C19964F<C2131n<Float, C2134o>> f14431g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C19964F<C4237o0.a> f14432h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f14433j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C4237o0 f14434k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f14435l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C4232m1 f14436x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4252t0(C19961C c19961c, C19964F<C2131n<Float, C2134o>> c19964f, C19964F<C4237o0.a> c19964f2, float f10, C4237o0 c4237o0, float f11, C4232m1 c4232m1, Continuation<? super C4252t0> continuation) {
        super(2, continuation);
        this.f14430f = c19961c;
        this.f14431g = c19964f;
        this.f14432h = c19964f2;
        this.f14433j = f10;
        this.f14434k = c4237o0;
        this.f14435l = f11;
        this.f14436x = c4232m1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4252t0 c4252t0 = new C4252t0(this.f14430f, this.f14431g, this.f14432h, this.f14433j, this.f14434k, this.f14435l, this.f14436x, continuation);
        c4252t0.f14429e = obj;
        return c4252t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4145B0 interfaceC4145B0, Continuation<? super Unit> continuation) {
        return ((C4252t0) create(interfaceC4145B0, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4252t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
