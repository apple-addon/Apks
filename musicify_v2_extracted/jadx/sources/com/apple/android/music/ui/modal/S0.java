package com.apple.android.music.ui.modal;

import I.C1231c;
import I.C1255o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$3$1", f = "PinDialog.kt", l = {122, BR.elapsedTimeFormatted, 125}, m = "invokeSuspend")
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f50770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1231c f50771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f50772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f50773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f50774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f50775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f50776h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(boolean z10, C1231c<Float, C1255o> c1231c, float f10, Continuation<? super S0> continuation) {
        super(2, continuation);
        this.f50774f = z10;
        this.f50775g = c1231c;
        this.f50776h = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S0(this.f50774f, this.f50775g, this.f50776h, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((S0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0071 A[PHI: r0 r12 r13 r14
      0x0071: PHI (r0v4 I.c<java.lang.Float, I.o>) = (r0v6 I.c<java.lang.Float, I.o>), (r0v16 I.c<java.lang.Float, I.o>) binds: [B:17:0x006e, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r12v1 int) = (r12v2 int), (r12v4 int) binds: [B:17:0x006e, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r13v1 float) = (r13v2 float), (r13v4 float) binds: [B:17:0x006e, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r14v1 int) = (r14v2 int), (r14v4 int) binds: [B:17:0x006e, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0094 -> B:23:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r4 = r16
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.f50773e
            r7 = 3
            r8 = 50
            r9 = 1
            r10 = 0
            r11 = 2
            if (r0 == 0) goto L40
            if (r0 == r9) goto L30
            if (r0 == r11) goto L21
            if (r0 != r7) goto L19
            p020ai.r.b(r17)
            goto Lb7
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            int r0 = r4.f50770b
            float r1 = r4.f50772d
            int r2 = r4.f50769a
            I.c r3 = r4.f50771c
            p020ai.r.b(r17)
            r13 = r1
            r12 = r2
            goto L96
        L30:
            int r0 = r4.f50770b
            float r1 = r4.f50772d
            int r2 = r4.f50769a
            I.c r3 = r4.f50771c
            p020ai.r.b(r17)
            r14 = r0
            r13 = r1
            r12 = r2
            r0 = r3
            goto L71
        L40:
            p020ai.r.b(r17)
            boolean r0 = r4.f50774f
            if (r0 == 0) goto Lb7
            r0 = 4
            I.c<java.lang.Float, I.o> r1 = r4.f50775g
            float r2 = r4.f50776h
            r12 = r0
            r0 = r1
            r13 = r2
            r14 = r10
        L50:
            if (r14 >= r12) goto L9a
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r13)
            I.C r2 = I.D.f6597d
            I.R0 r2 = I.C1251m.f(r8, r10, r2, r11)
            r4.f50771c = r0
            r4.f50769a = r12
            r4.f50772d = r13
            r4.f50770b = r14
            r4.f50773e = r9
            r3 = 0
            r5 = 12
            java.lang.Object r1 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r1 != r6) goto L71
            goto Lb6
        L71:
            float r1 = -r13
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            I.C r1 = I.D.f6597d
            I.R0 r1 = I.C1251m.f(r8, r10, r1, r11)
            r4.f50771c = r0
            r4.f50769a = r12
            r4.f50772d = r13
            r4.f50770b = r14
            r4.f50773e = r11
            r3 = 0
            r5 = 12
            r15 = r2
            r2 = r1
            r1 = r15
            java.lang.Object r1 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r1 != r6) goto L94
            goto Lb6
        L94:
            r3 = r0
            r0 = r14
        L96:
            int r14 = r0 + 1
            r0 = r3
            goto L50
        L9a:
            java.lang.Float r1 = new java.lang.Float
            r0 = 0
            r1.<init>(r0)
            I.C r0 = I.D.f6597d
            I.R0 r2 = I.C1251m.f(r8, r10, r0, r11)
            r0 = 0
            r4.f50771c = r0
            r4.f50773e = r7
            r3 = 0
            r5 = 12
            I.c<java.lang.Float, I.o> r0 = r4.f50775g
            java.lang.Object r0 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto Lb7
        Lb6:
            return r6
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.ui.modal.S0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
