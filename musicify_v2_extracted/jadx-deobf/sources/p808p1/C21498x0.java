package p808p1;

import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.InterfaceC4684j;
import p334Pj.InterfaceC4696v;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", m24904f = "GlobalSnapshotManager.android.kt", m24905l = {64}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21498x0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC4696v f69739a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4684j f69740b;

    /* JADX INFO: renamed from: c */
    public int f69741c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4677c f69742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21498x0(C4677c c4677c, Continuation continuation) {
        super(2, continuation);
        this.f69742d = c4677c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21498x0(this.f69742d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21498x0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003b A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:6:0x000d, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x005a, B:14:0x0026, B:30:0x005d, B:31:0x0061, B:32:0x0062, B:33:0x0063, B:13:0x0020, B:21:0x004a, B:23:0x0050), top: B:40:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0050 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #1 {, blocks: (B:21:0x004a, B:23:0x0050), top: B:41:0x004a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:6:0x000d, B:17:0x0033, B:19:0x003b, B:20:0x0049, B:28:0x005a, B:14:0x0026, B:30:0x005d, B:31:0x0061, B:32:0x0062, B:33:0x0063, B:13:0x0020, B:21:0x004a, B:23:0x0050), top: B:40:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:17:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r6.f69741c
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            Pj.j r1 = r6.f69740b
            Pj.v r3 = r6.f69739a
            ai.C8541r.m11034b(r7)     // Catch: java.lang.Throwable -> L11
            goto L33
        L11:
            r6 = move-exception
            goto L6c
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            ai.C8541r.m11034b(r7)
            Pj.c r3 = r6.f69742d
            Pj.c$a r7 = new Pj.c$a     // Catch: java.lang.Throwable -> L11
            r7.<init>()     // Catch: java.lang.Throwable -> L11
            r1 = r7
        L26:
            r6.f69739a = r3     // Catch: java.lang.Throwable -> L11
            r6.f69740b = r1     // Catch: java.lang.Throwable -> L11
            r6.f69741c = r2     // Catch: java.lang.Throwable -> L11
            java.lang.Object r7 = r1.mo6969a(r6)     // Catch: java.lang.Throwable -> L11
            if (r7 != r0) goto L33
            return r0
        L33:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L11
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L11
            if (r7 == 0) goto L63
            java.lang.Object r7 = r1.next()     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r7 = (kotlin.Unit) r7     // Catch: java.lang.Throwable -> L11
            java.util.concurrent.atomic.AtomicBoolean r7 = p808p1.C21501y0.f69746b     // Catch: java.lang.Throwable -> L11
            r4 = 0
            r7.set(r4)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r7 = p253M0.C3581n.f12048c     // Catch: java.lang.Throwable -> L11
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L11
            M0.a r5 = p253M0.C3581n.f12055j     // Catch: java.lang.Throwable -> L58
            F.L<M0.w> r5 = r5.f12008h     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            boolean r5 = r5.m2082c()     // Catch: java.lang.Throwable -> L58
            if (r5 != r2) goto L5a
            r4 = r2
            goto L5a
        L58:
            r6 = move-exception
            goto L61
        L5a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
            if (r4 == 0) goto L26
            p253M0.C3581n.m5528a()     // Catch: java.lang.Throwable -> L11
            goto L26
        L61:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L11
            throw r6     // Catch: java.lang.Throwable -> L11
        L63:
            kotlin.Unit r6 = kotlin.Unit.f64582a     // Catch: java.lang.Throwable -> L11
            r6 = 0
            r3.mo6949a(r6)
            kotlin.Unit r6 = kotlin.Unit.f64582a
            return r6
        L6c:
            throw r6     // Catch: java.lang.Throwable -> L6d
        L6d:
            r7 = move-exception
            p190Ij.C2430b.m3829c(r3, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p808p1.C21498x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
