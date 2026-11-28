package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.EnumC5059p;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", l = {386, BR.sourceData}, m = "invokeSuspend", v = 1)
public final class t1 extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EnumC5059p f14258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<AbstractC1761l0> f14259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(EnumC5059p enumC5059p, kotlin.jvm.internal.F<AbstractC1761l0> f10, Continuation<? super t1> continuation) {
        super(2, continuation);
        this.f14258c = enumC5059p;
        this.f14259d = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        t1 t1Var = new t1(this.f14258c, this.f14259d, continuation);
        t1Var.f14257b = obj;
        return t1Var;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((t1) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
