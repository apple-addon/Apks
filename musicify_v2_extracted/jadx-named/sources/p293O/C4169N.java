package p293O;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import p419U0.C6543c;
import p683i1.C19081x;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: O.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", m24904f = "DragGestureDetector.kt", m24905l = {C13449BR.isProfileEditMode, C13449BR.isShowOffYourPlaylistMode, 1116, 1158, C13449BR.lyricsButtonOnClickListener, 1197, 1240, 1252}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4169N extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC21238q<C19081x, C19081x, C6543c, Unit> f13980H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC21237p<C19081x, C6543c, Unit> f13981L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC21222a<Unit> f13982M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ InterfaceC21233l<C19081x, Unit> f13983Q;

    /* JADX INFO: renamed from: a */
    public Object f13984a;

    /* JADX INFO: renamed from: b */
    public Object f13985b;

    /* JADX INFO: renamed from: c */
    public C19963E f13986c;

    /* JADX INFO: renamed from: d */
    public C19963E f13987d;

    /* JADX INFO: renamed from: e */
    public C4265x1 f13988e;

    /* JADX INFO: renamed from: f */
    public C19081x f13989f;

    /* JADX INFO: renamed from: g */
    public boolean f13990g;

    /* JADX INFO: renamed from: h */
    public float f13991h;

    /* JADX INFO: renamed from: j */
    public int f13992j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ Object f13993k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC21222a<Boolean> f13994l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C19963E f13995x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ EnumC4150D0 f13996y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4169N(InterfaceC21222a<Boolean> interfaceC21222a, C19963E c19963e, EnumC4150D0 enumC4150D0, InterfaceC21238q<? super C19081x, ? super C19081x, ? super C6543c, Unit> interfaceC21238q, InterfaceC21237p<? super C19081x, ? super C6543c, Unit> interfaceC21237p, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC21233l<? super C19081x, Unit> interfaceC21233l, Continuation<? super C4169N> continuation) {
        super(2, continuation);
        this.f13994l = interfaceC21222a;
        this.f13995x = c19963e;
        this.f13996y = enumC4150D0;
        this.f13980H = interfaceC21238q;
        this.f13981L = interfaceC21237p;
        this.f13982M = interfaceC21222a2;
        this.f13983Q = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4169N c4169n = new C4169N(this.f13994l, this.f13995x, this.f13996y, this.f13980H, this.f13981L, this.f13982M, this.f13983Q, continuation);
        c4169n.f13993k = obj;
        return c4169n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C4169N) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x015f  */
    /* JADX WARN: Code duplicated, block: B:237:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ed A[LOOP:8: B:37:0x01d3->B:41:0x01ed, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v53, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v66, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r7v34, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v43, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x031a -> B:91:0x02d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x0356 -> B:164:0x046a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x035d -> B:118:0x0375). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x045f -> B:161:0x0461). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0475 -> B:85:0x02b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x04cd -> B:176:0x04d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0187 -> B:78:0x029e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x028f -> B:75:0x0295). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4169N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
