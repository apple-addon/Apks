package p984z0;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108F.C1185L;
import p253M0.InterfaceC3572e;
import p334Pj.InterfaceC4682h;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", m24904f = "SnapshotFlow.kt", m24905l = {143, C13449BR.forceLyricsButtonEnabled, C13449BR.hideEllipse}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25507A1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C1185L f87746a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21233l f87747b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4682h f87748c;

    /* JADX INFO: renamed from: d */
    public InterfaceC3572e f87749d;

    /* JADX INFO: renamed from: e */
    public Object f87750e;

    /* JADX INFO: renamed from: f */
    public int f87751f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f87752g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a<Object> f87753h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25507A1(InterfaceC21222a<Object> interfaceC21222a, Continuation<? super C25507A1> continuation) {
        super(2, continuation);
        this.f87753h = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25507A1 c25507a1 = new C25507A1(this.f87753h, continuation);
        c25507a1.f87752g = obj;
        return c25507a1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C25507A1) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x010e A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:8:0x0020, B:33:0x00c4, B:36:0x00d9, B:38:0x00de, B:41:0x00e9, B:43:0x0100, B:45:0x010e, B:47:0x0118, B:62:0x0151, B:65:0x0160, B:69:0x0178, B:71:0x0181, B:82:0x01ad, B:83:0x01b0, B:51:0x0129, B:57:0x0138, B:15:0x0042, B:18:0x0057, B:25:0x0094, B:29:0x00a9, B:89:0x01c0, B:90:0x01c3, B:66:0x016d, B:68:0x0175, B:79:0x01a8, B:80:0x01ab, B:26:0x009e, B:28:0x00a6, B:86:0x01bb, B:87:0x01be), top: B:100:0x000a, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0118 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:8:0x0020, B:33:0x00c4, B:36:0x00d9, B:38:0x00de, B:41:0x00e9, B:43:0x0100, B:45:0x010e, B:47:0x0118, B:62:0x0151, B:65:0x0160, B:69:0x0178, B:71:0x0181, B:82:0x01ad, B:83:0x01b0, B:51:0x0129, B:57:0x0138, B:15:0x0042, B:18:0x0057, B:25:0x0094, B:29:0x00a9, B:89:0x01c0, B:90:0x01c3, B:66:0x016d, B:68:0x0175, B:79:0x01a8, B:80:0x01ab, B:26:0x009e, B:28:0x00a6, B:86:0x01bb, B:87:0x01be), top: B:100:0x000a, inners: #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [M0.e] */
    /* JADX WARN: Type inference failed for: r6v12, types: [M0.e] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6, types: [J4.o3, M0.e] */
    /* JADX WARN: Type inference failed for: r6v7, types: [M0.e] */
    /* JADX WARN: Type inference failed for: r6v8, types: [M0.e] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x019a -> B:76:0x019b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:44:0x010c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p984z0.C25507A1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
