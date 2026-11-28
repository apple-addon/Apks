package com.apple.android.music.utils;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.EnumC4675a;
import p355Qj.C4856c;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15532W {

    /* JADX INFO: renamed from: a */
    public static final C4677c f52575a;

    /* JADX INFO: renamed from: b */
    public static final C4856c f52576b;

    /* JADX INFO: renamed from: c */
    public static final C6877d f52577c;

    /* JADX INFO: renamed from: com.apple.android.music.utils.W$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.DialogEventDispatcher$sendUiEvent$1", m24904f = "DialogEventDispatcher.kt", m24905l = {62}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f52578a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC15530V f52579b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC15530V interfaceC15530V, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52579b = interfaceC15530V;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f52579b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f52578a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4677c c4677c = C15532W.f52575a;
                this.f52578a = 1;
                if (c4677c.mo6942I(this.f52579b, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    static {
        C4677c c4677cM6971a = C4685k.m6971a(5, 4, EnumC4675a.DROP_OLDEST);
        f52575a = c4677cM6971a;
        f52576b = C12947Q0.m16666D(c4677cM6971a);
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        f52577c = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, C6890q.f23247a.mo6852z0()));
    }

    /* JADX INFO: renamed from: a */
    public static void m19381a(InterfaceC15530V dialogEvent) {
        C19981l.m26525g(dialogEvent, "dialogEvent");
        if ((dialogEvent instanceof C15512O) || (dialogEvent instanceof C15508M) || (dialogEvent instanceof C15516Q) || (dialogEvent instanceof C15526T)) {
            C4594f.m6896a(new C4589a(EnumC15618e.MODAL_DISMISSED, null));
        }
        C4101g.m6221c(f52577c, null, null, new a(dialogEvent, null), 3);
    }
}
