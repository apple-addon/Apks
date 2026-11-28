package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$3$1", f = "AnthemBottomSheet.kt", l = {BR.includedLayoutMargins}, m = "invokeSuspend")
public final class C4100h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f50907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f50908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M0.q<Long> f50909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Unit> f50910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4100h(M0.q qVar, p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50909c = qVar;
        this.f50910d = lVar;
        this.f50911e = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4100h(this.f50909c, this.f50910d, this.f50911e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4100h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0030 -> B:14:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f50908b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            long r3 = r9.f50907a
            p020ai.r.b(r10)
            goto L33
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L17:
            p020ai.r.b(r10)
        L1a:
            z0.t0 r10 = r9.f50911e
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r10 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r10
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT
            if (r10 != r1) goto L5e
            r3 = 500(0x1f4, double:2.47E-321)
            r9.f50907a = r3
            r9.f50908b = r2
            java.lang.Object r10 = Nj.S.b(r3, r9)
            if (r10 != r0) goto L33
            return r0
        L33:
            long r5 = java.lang.System.currentTimeMillis()
            r10 = 2000(0x7d0, float:2.803E-42)
            long r7 = (long) r10
            long r5 = r5 - r7
            com.apple.android.music.ui.modal.g r10 = new com.apple.android.music.ui.modal.g
            r10.<init>()
            M0.q<java.lang.Long> r1 = r9.f50909c
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r1, r5)
            r5 = 0
            p042bi.s.I(r1, r10, r5)
            int r10 = r1.size()
            long r5 = (long) r10
            long r7 = r7 / r3
            long r5 = r5 / r7
            int r10 = (int) r5
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r10)
            oi.l<java.lang.Integer, kotlin.Unit> r10 = r9.f50910d
            r10.invoke(r1)
            goto L1a
        L5e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.ui.modal.C4100h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
