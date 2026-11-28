package com.apple.android.music.commerce;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.C4863f0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4871j0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "LQj/j0;", "", "", "increment", "(LQj/j0;)V", "decrement", "onPrivacyPageStarted", "onPrivacyPageStopped", "onPrivacyPagePending", "onPrivacyPageSettled", "awaitPrivacyPageStarted", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isOffersOrStorePagesVisible", "()Z", "isAnyOffersPageVisible", "isAnyStorePageVisible", "onOffersPageStarted", "onOffersPageStopped", "onStorePageStarted", "onStorePageStopped", "startedOffersPages", "LQj/j0;", "startedStorePages", "startedPrivacyPages", "pendingPrivacyPages", "LQj/g;", "offersOrStorePagesVisible", "LQj/g;", "getOffersOrStorePagesVisible", "()LQj/g;", "privacyPageVisible", "getPrivacyPageVisible", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OffersOrStorePageVisibilityViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final InterfaceC4864g<Boolean> offersOrStorePagesVisible;
    private final InterfaceC4871j0<Integer> pendingPrivacyPages;
    private final InterfaceC4864g<Boolean> privacyPageVisible;
    private final InterfaceC4871j0<Integer> startedOffersPages;
    private final InterfaceC4871j0<Integer> startedPrivacyPages;
    private final InterfaceC4871j0<Integer> startedStorePages;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$awaitPrivacyPageStarted$2", m24904f = "OffersOrStorePageVisibilityViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11237a extends AbstractC18781i implements InterfaceC21237p<Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ int f41077a;

        public C11237a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11237a c11237a = new C11237a(2, continuation);
            c11237a.f41077a = ((Number) obj).intValue();
            return c11237a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return ((C11237a) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(this.f41077a > 0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$offersOrStorePagesVisible$1", m24904f = "OffersOrStorePageVisibilityViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11238b extends AbstractC18781i implements InterfaceC21238q<Integer, Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ int f41078a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ int f41079b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Integer num, Integer num2, Continuation<? super Boolean> continuation) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            C11238b c11238b = new C11238b(3, continuation);
            c11238b.f41078a = iIntValue;
            c11238b.f41079b = iIntValue2;
            return c11238b.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(this.f41078a > 0 || this.f41079b > 0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$privacyPageVisible$1", m24904f = "OffersOrStorePageVisibilityViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C11239c extends AbstractC18781i implements InterfaceC21238q<Integer, Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ int f41080a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ int f41081b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Integer num, Integer num2, Continuation<? super Boolean> continuation) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            C11239c c11239c = new C11239c(3, continuation);
            c11239c.f41080a = iIntValue;
            c11239c.f41081b = iIntValue2;
            return c11239c.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(this.f41080a > 0 || this.f41081b > 0);
        }
    }

    public OffersOrStorePageVisibilityViewModel() {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(0);
        this.startedOffersPages = c4901y0M7132a;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(0);
        this.startedStorePages = c4901y0M7132a2;
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(0);
        this.startedPrivacyPages = c4901y0M7132a3;
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(0);
        this.pendingPrivacyPages = c4901y0M7132a4;
        this.offersOrStorePagesVisible = C12947Q0.m16685o(new C4863f0(c4901y0M7132a, c4901y0M7132a2, new C11238b(3, null)));
        this.privacyPageVisible = C12947Q0.m16685o(new C4863f0(c4901y0M7132a3, c4901y0M7132a4, new C11239c(3, null)));
    }

    private final void decrement(InterfaceC4871j0<Integer> interfaceC4871j0) {
        Integer value;
        int iIntValue;
        do {
            value = interfaceC4871j0.getValue();
            iIntValue = value.intValue() - 1;
            if (iIntValue < 0) {
                iIntValue = 0;
            }
        } while (!interfaceC4871j0.compareAndSet(value, Integer.valueOf(iIntValue)));
    }

    private final void increment(InterfaceC4871j0<Integer> interfaceC4871j0) {
        Integer value;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }

    public final Object awaitPrivacyPageStarted(Continuation<? super Unit> continuation) {
        Object objM16693w = C12947Q0.m16693w(this.startedPrivacyPages, new C11237a(2, null), continuation);
        return objM16693w == EnumC18475a.COROUTINE_SUSPENDED ? objM16693w : Unit.f64582a;
    }

    public final InterfaceC4864g<Boolean> getOffersOrStorePagesVisible() {
        return this.offersOrStorePagesVisible;
    }

    public final InterfaceC4864g<Boolean> getPrivacyPageVisible() {
        return this.privacyPageVisible;
    }

    public final boolean isAnyOffersPageVisible() {
        return this.startedOffersPages.getValue().intValue() > 0;
    }

    public final boolean isAnyStorePageVisible() {
        return this.startedStorePages.getValue().intValue() > 0;
    }

    public final boolean isOffersOrStorePagesVisible() {
        return isAnyOffersPageVisible() || isAnyStorePageVisible();
    }

    public final void onOffersPageStarted() {
        increment(this.startedOffersPages);
    }

    public final void onOffersPageStopped() {
        decrement(this.startedOffersPages);
    }

    public final void onPrivacyPagePending() {
        increment(this.pendingPrivacyPages);
    }

    public final void onPrivacyPageSettled() {
        decrement(this.pendingPrivacyPages);
    }

    public final void onPrivacyPageStarted() {
        increment(this.startedPrivacyPages);
    }

    public final void onPrivacyPageStopped() {
        decrement(this.startedPrivacyPages);
    }

    public final void onStorePageStarted() {
        increment(this.startedStorePages);
    }

    public final void onStorePageStopped() {
        decrement(this.startedStorePages);
    }
}
