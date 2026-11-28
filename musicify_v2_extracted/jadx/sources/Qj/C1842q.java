package Qj;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$1", f = "Delay.kt", l = {BR.nrPlayShareParticipantsText, BR.numberSongs, BR.offline}, m = "invokeSuspend")
public final class C1842q extends p150gi.i implements p308oi.p<Pj.t<? super Unit>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16185b;

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1842q c1842q = new C1842q(2, continuation);
        c1842q.f16185b = obj;
        return c1842q;
    }

    @Override // p308oi.p
    public final Object invoke(Pj.t<? super Unit> tVar, Continuation<? super Unit> continuation) {
        return ((C1842q) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f16184a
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
            java.lang.Object r1 = r7.f16185b
            Pj.t r1 = (Pj.t) r1
            p020ai.r.b(r8)
            goto L50
        L22:
            java.lang.Object r1 = r7.f16185b
            Pj.t r1 = (Pj.t) r1
            p020ai.r.b(r8)
            goto L3d
        L2a:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f16185b
            r1 = r8
            Pj.t r1 = (Pj.t) r1
            r7.f16185b = r1
            r7.f16184a = r6
            java.lang.Object r8 = Nj.S.b(r2, r7)
            if (r8 != r0) goto L3d
            goto L5a
        L3d:
            Pj.s r8 = r1.j()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r7.f16185b = r1
            r7.f16184a = r5
            Pj.c r8 = r8.f15544d
            java.lang.Object r8 = r8.I(r6, r7)
            if (r8 != r0) goto L50
            goto L5a
        L50:
            r7.f16185b = r1
            r7.f16184a = r4
            java.lang.Object r8 = Nj.S.b(r2, r7)
            if (r8 != r0) goto L3d
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Qj.C1842q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
