package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", l = {BR.isProfileEditMode, BR.isShowOffYourPlaylistMode, 1116, 1158, BR.lyricsButtonOnClickListener, 1197, 1240, 1252}, m = "invokeSuspend", v = 1)
public final class N extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<p173i1.x, p173i1.x, U0.c, Unit> f13805H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, Unit> f13806L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f13807M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p173i1.x, Unit> f13808Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f13809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.E f13811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.E f13812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x1 f13813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p173i1.x f13814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13816h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f13818k;
    public final /* synthetic */ p308oi.a<Boolean> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f13819x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ D0 f13820y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public N(p308oi.a<Boolean> aVar, kotlin.jvm.internal.E e10, D0 d10, p308oi.q<? super p173i1.x, ? super p173i1.x, ? super U0.c, Unit> qVar, p308oi.p<? super p173i1.x, ? super U0.c, Unit> pVar, p308oi.a<Unit> aVar2, p308oi.l<? super p173i1.x, Unit> lVar, Continuation<? super N> continuation) {
        super(2, continuation);
        this.l = aVar;
        this.f13819x = e10;
        this.f13820y = d10;
        this.f13805H = qVar;
        this.f13806L = pVar;
        this.f13807M = aVar2;
        this.f13808Q = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        N n10 = new N(this.l, this.f13819x, this.f13820y, this.f13805H, this.f13806L, this.f13807M, this.f13808Q, continuation);
        n10.f13818k = obj;
        return n10;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
        return ((N) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
