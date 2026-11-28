package com.apple.android.music.p586ui.modal;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p253M0.C3584q;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.modal.AnthemBottomSheetKt$AnthemBottomSheetContent$3$1", m24904f = "AnthemBottomSheet.kt", m24905l = {C13449BR.includedLayoutMargins}, m24906m = "invokeSuspend")
public final class C15433h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public long f52283a;

    /* JADX INFO: renamed from: b */
    public int f52284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3584q<Long> f52285c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<Integer, Unit> f52286d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0 f52287e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15433h(C3584q c3584q, InterfaceC21233l interfaceC21233l, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f52285c = c3584q;
        this.f52286d = interfaceC21233l;
        this.f52287e = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15433h(this.f52285c, this.f52286d, this.f52287e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15433h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r1 = r9.f52284b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            long r3 = r9.f52283a
            ai.C8541r.m11034b(r10)
            goto L33
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L17:
            ai.C8541r.m11034b(r10)
        L1a:
            z0.t0 r10 = r9.f52287e
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r10 = (com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j) r10
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j.INPUT
            if (r10 != r1) goto L5e
            r3 = 500(0x1f4, double:2.47E-321)
            r9.f52283a = r3
            r9.f52284b = r2
            java.lang.Object r10 = p292Nj.C4075S.m6178b(r3, r9)
            if (r10 != r0) goto L33
            return r0
        L33:
            long r5 = java.lang.System.currentTimeMillis()
            r10 = 2000(0x7d0, float:2.803E-42)
            long r7 = (long) r10
            long r5 = r5 - r7
            com.apple.android.music.ui.modal.g r10 = new com.apple.android.music.ui.modal.g
            r10.<init>()
            M0.q<java.lang.Long> r1 = r9.f52285c
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.C19981l.m26525g(r1, r5)
            r5 = 0
            bi.C10080s.m14405I(r1, r10, r5)
            int r10 = r1.size()
            long r5 = (long) r10
            long r7 = r7 / r3
            long r5 = r5 / r7
            int r10 = (int) r5
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r10)
            oi.l<java.lang.Integer, kotlin.Unit> r10 = r9.f52286d
            r10.invoke(r1)
            goto L1a
        L5e:
            kotlin.Unit r9 = kotlin.Unit.f64582a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.p586ui.modal.C15433h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
