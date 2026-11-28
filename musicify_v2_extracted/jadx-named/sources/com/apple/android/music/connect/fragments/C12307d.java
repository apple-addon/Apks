package com.apple.android.music.connect.fragments;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4899x0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.connect.fragments.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.connect.fragments.ReportConcernFragment$setupListeners$1$1", m24904f = "ReportConcernFragment.kt", m24905l = {115}, m24906m = "invokeSuspend")
public final class C12307d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f44166a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ReportConcernFragment f44167b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DialogHostFragment f44168c;

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ DialogHostFragment f44169a;

        public a(DialogHostFragment dialogHostFragment) {
            this.f44169a = dialogHostFragment;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            this.f44169a.m15256d1().notifyPositiveOptionEnabled(((String) obj) != null);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12307d(ReportConcernFragment reportConcernFragment, DialogHostFragment dialogHostFragment, Continuation<? super C12307d> continuation) {
        super(2, continuation);
        this.f44167b = reportConcernFragment;
        this.f44168c = dialogHostFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12307d(this.f44167b, this.f44168c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C12307d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f44166a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            int i11 = ReportConcernFragment.f44140c;
            InterfaceC4899x0<String> selectedConcernFlow = this.f44167b.m16234t1().getSelectedConcernFlow();
            a aVar = new a(this.f44168c);
            this.f44166a = 1;
            if (selectedConcernFlow.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
