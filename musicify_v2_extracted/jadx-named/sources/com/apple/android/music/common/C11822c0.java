package com.apple.android.music.common;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9177k0;
import androidx.lifecycle.C9191y;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p355Qj.C4863f0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.common.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1", m24904f = "MainActivity.kt", m24905l = {C13449BR.textColor, 1142, C13449BR.tileDescription}, m24906m = "invokeSuspend")
public final class C11822c0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42544a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainActivity f42545b;

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1$1", m24904f = "MainActivity.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<Boolean, Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f42546a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ boolean f42547b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            a aVar = new a(3, continuation);
            aVar.f42546a = zBooleanValue;
            aVar.f42547b = zBooleanValue2;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf((this.f42546a || this.f42547b) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1$2", m24904f = "MainActivity.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f42548a;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f42548a = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((b) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(this.f42548a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11822c0(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.f42545b = mainActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11822c0(this.f42545b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11822c0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (com.apple.android.music.common.MainActivity.m15788e1(r2, r11) == r0) goto L35;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C11822c0 c11822c0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42544a;
        MainActivity mainActivity = this.f42545b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                int i11 = MainActivity.f41689n1;
                mainActivity.m15657V().onPrivacyPagePending();
                C4863f0 c4863f0 = new C4863f0(mainActivity.m15657V().getOffersOrStorePagesVisible(), mainActivity.m15656U().getAnyDialogVisible(), new a(3, null));
                b bVar = new b(2, null);
                this.f42544a = 1;
                if (C12947Q0.m16693w(c4863f0, bVar, this) == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
                c11822c0 = this;
                c11822c0.f42544a = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            int i12 = MainActivity.f41689n1;
            mainActivity.m15657V().onPrivacyPageSettled();
            return Unit.f64582a;
            C9134D c9134d = mainActivity.f63366a;
            AbstractC9187u.b bVar2 = AbstractC9187u.b.RESUMED;
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
            boolean zMo6126o0 = abstractC4538eMo6852z0.mo6126o0(getContext());
            if (!zMo6126o0) {
                AbstractC9187u.b bVar3 = c9134d.f31896d;
                if (bVar3 == AbstractC9187u.b.DESTROYED) {
                    throw new C9191y(null);
                }
                if (bVar3.compareTo(bVar2) >= 0) {
                    Unit unit = Unit.f64582a;
                    c11822c0 = this;
                    c11822c0.f42544a = 3;
                }
                return enumC18475a;
            }
            c cVar = new c();
            this.f42544a = 2;
            c11822c0 = this;
            if (C9177k0.m12817a(c9134d, bVar2, zMo6126o0, abstractC4538eMo6852z0, cVar, c11822c0) != enumC18475a) {
                c11822c0.f42544a = 3;
            }
            return enumC18475a;
        } catch (Throwable th2) {
            int i13 = MainActivity.f41689n1;
            mainActivity.m15657V().onPrivacyPageSettled();
            throw th2;
        }
    }
}
