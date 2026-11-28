package com.apple.android.music.p586ui.modal;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$3$1", m24904f = "PinDialog.kt", m24905l = {122, C13449BR.elapsedTimeFormatted, 125}, m24906m = "invokeSuspend")
public final class C15397S0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f52144a;

    /* JADX INFO: renamed from: b */
    public int f52145b;

    /* JADX INFO: renamed from: c */
    public C2098c f52146c;

    /* JADX INFO: renamed from: d */
    public float f52147d;

    /* JADX INFO: renamed from: e */
    public int f52148e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f52149f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2098c<Float, C2134o> f52150g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f52151h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15397S0(boolean z10, C2098c<Float, C2134o> c2098c, float f10, Continuation<? super C15397S0> continuation) {
        super(2, continuation);
        this.f52149f = z10;
        this.f52150g = c2098c;
        this.f52151h = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15397S0(this.f52149f, this.f52150g, this.f52151h, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15397S0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r4 = r16
            fi.a r6 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r0 = r4.f52148e
            r7 = 3
            r8 = 50
            r9 = 1
            r10 = 0
            r11 = 2
            if (r0 == 0) goto L40
            if (r0 == r9) goto L30
            if (r0 == r11) goto L21
            if (r0 != r7) goto L19
            ai.C8541r.m11034b(r17)
            goto Lb7
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            int r0 = r4.f52145b
            float r1 = r4.f52147d
            int r2 = r4.f52144a
            I.c r3 = r4.f52146c
            ai.C8541r.m11034b(r17)
            r13 = r1
            r12 = r2
            goto L96
        L30:
            int r0 = r4.f52145b
            float r1 = r4.f52147d
            int r2 = r4.f52144a
            I.c r3 = r4.f52146c
            ai.C8541r.m11034b(r17)
            r14 = r0
            r13 = r1
            r12 = r2
            r0 = r3
            goto L71
        L40:
            ai.C8541r.m11034b(r17)
            boolean r0 = r4.f52149f
            if (r0 == 0) goto Lb7
            r0 = 4
            I.c<java.lang.Float, I.o> r1 = r4.f52150g
            float r2 = r4.f52151h
            r12 = r0
            r0 = r1
            r13 = r2
            r14 = r10
        L50:
            if (r14 >= r12) goto L9a
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r13)
            I.C r2 = p170I.C2047D.f6662d
            I.R0 r2 = p170I.C2128m.m3509f(r8, r10, r2, r11)
            r4.f52146c = r0
            r4.f52144a = r12
            r4.f52147d = r13
            r4.f52145b = r14
            r4.f52148e = r9
            r3 = 0
            r5 = 12
            java.lang.Object r1 = p170I.C2098c.m3480c(r0, r1, r2, r3, r4, r5)
            if (r1 != r6) goto L71
            goto Lb6
        L71:
            float r1 = -r13
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            I.C r1 = p170I.C2047D.f6662d
            I.R0 r1 = p170I.C2128m.m3509f(r8, r10, r1, r11)
            r4.f52146c = r0
            r4.f52144a = r12
            r4.f52147d = r13
            r4.f52145b = r14
            r4.f52148e = r11
            r3 = 0
            r5 = 12
            r15 = r2
            r2 = r1
            r1 = r15
            java.lang.Object r1 = p170I.C2098c.m3480c(r0, r1, r2, r3, r4, r5)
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
            I.C r0 = p170I.C2047D.f6662d
            I.R0 r2 = p170I.C2128m.m3509f(r8, r10, r0, r11)
            r0 = 0
            r4.f52146c = r0
            r4.f52148e = r7
            r3 = 0
            r5 = 12
            I.c<java.lang.Float, I.o> r0 = r4.f52150g
            java.lang.Object r0 = p170I.C2098c.m3480c(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto Lb7
        Lb6:
            return r6
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.f64582a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.p586ui.modal.C15397S0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
