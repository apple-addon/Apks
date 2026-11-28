package p355Qj;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", m24904f = "Delay.kt", m24905l = {C13449BR.nrPlayShareParticipantsText, C13449BR.numberSongs, C13449BR.offline}, m24906m = "invokeSuspend")
public final class C4884q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f16384a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f16385b;

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4884q c4884q = new C4884q(2, continuation);
        c4884q.f16385b = obj;
        return c4884q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super Unit> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C4884q) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d A[PHI: r1
      0x003d: PHI (r1v3 Pj.t) = (r1v2 Pj.t), (r1v4 Pj.t), (r1v6 Pj.t) binds: [B:13:0x003a, B:19:0x0058, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0050 A[PHI: r1
      0x0050: PHI (r1v4 Pj.t) = (r1v3 Pj.t), (r1v8 Pj.t) binds: [B:16:0x004d, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r7.f16384a
            r2 = 50
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L22
            if (r1 == r5) goto L1a
            if (r1 != r4) goto L12
            goto L22
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            java.lang.Object r1 = r7.f16385b
            Pj.t r1 = (p334Pj.InterfaceC4694t) r1
            ai.C8541r.m11034b(r8)
            goto L50
        L22:
            java.lang.Object r1 = r7.f16385b
            Pj.t r1 = (p334Pj.InterfaceC4694t) r1
            ai.C8541r.m11034b(r8)
            goto L3d
        L2a:
            ai.C8541r.m11034b(r8)
            java.lang.Object r8 = r7.f16385b
            r1 = r8
            Pj.t r1 = (p334Pj.InterfaceC4694t) r1
            r7.f16385b = r1
            r7.f16384a = r6
            java.lang.Object r8 = p292Nj.C4075S.m6178b(r2, r7)
            if (r8 != r0) goto L3d
            goto L5a
        L3d:
            Pj.s r8 = r1.mo6984j()
            kotlin.Unit r6 = kotlin.Unit.f64582a
            r7.f16385b = r1
            r7.f16384a = r5
            Pj.c r8 = r8.f15737d
            java.lang.Object r8 = r8.mo6942I(r6, r7)
            if (r8 != r0) goto L50
            goto L5a
        L50:
            r7.f16385b = r1
            r7.f16384a = r4
            java.lang.Object r8 = p292Nj.C4075S.m6178b(r2, r7)
            if (r8 != r0) goto L3d
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p355Qj.C4884q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
