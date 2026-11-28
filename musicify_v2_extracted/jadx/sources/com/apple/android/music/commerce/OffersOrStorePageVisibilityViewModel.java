package com.apple.android.music.commerce;

import Qj.InterfaceC1832g;
import Qj.f0;
import Qj.j0;
import Qj.y0;
import Qj.z0;
import androidx.lifecycle.b0;
import com.apple.android.music.library3.Q0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0003R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"¨\u0006%"}, d2 = {"Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "LQj/j0;", "", "", "increment", "(LQj/j0;)V", "decrement", "onPrivacyPageStarted", "onPrivacyPageStopped", "onPrivacyPagePending", "onPrivacyPageSettled", "awaitPrivacyPageStarted", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isOffersOrStorePagesVisible", "()Z", "isAnyOffersPageVisible", "isAnyStorePageVisible", "onOffersPageStarted", "onOffersPageStopped", "onStorePageStarted", "onStorePageStopped", "startedOffersPages", "LQj/j0;", "startedStorePages", "startedPrivacyPages", "pendingPrivacyPages", "LQj/g;", "offersOrStorePagesVisible", "LQj/g;", "getOffersOrStorePagesVisible", "()LQj/g;", "privacyPageVisible", "getPrivacyPageVisible", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersOrStorePageVisibilityViewModel extends b0 {
    public static final int $stable = 8;
    private final InterfaceC1832g<Boolean> offersOrStorePagesVisible;
    private final j0<Integer> pendingPrivacyPages;
    private final InterfaceC1832g<Boolean> privacyPageVisible;
    private final j0<Integer> startedOffersPages;
    private final j0<Integer> startedPrivacyPages;
    private final j0<Integer> startedStorePages;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$awaitPrivacyPageStarted$2", f = "OffersOrStorePageVisibilityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f39897a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f39897a = ((Number) obj).intValue();
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return ((a) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Boolean.valueOf(this.f39897a > 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$offersOrStorePagesVisible$1", f = "OffersOrStorePageVisibilityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements q<Integer, Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f39898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ int f39899b;

        @Override // p308oi.q
        public final Object invoke(Integer num, Integer num2, Continuation<? super Boolean> continuation) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            b bVar = new b(3, continuation);
            bVar.f39898a = iIntValue;
            bVar.f39899b = iIntValue2;
            return bVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Boolean.valueOf(this.f39898a > 0 || this.f39899b > 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel$privacyPageVisible$1", f = "OffersOrStorePageVisibilityViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements q<Integer, Integer, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f39900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ int f39901b;

        @Override // p308oi.q
        public final Object invoke(Integer num, Integer num2, Continuation<? super Boolean> continuation) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            c cVar = new c(3, continuation);
            cVar.f39900a = iIntValue;
            cVar.f39901b = iIntValue2;
            return cVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Boolean.valueOf(this.f39900a > 0 || this.f39901b > 0);
        }
    }

    public OffersOrStorePageVisibilityViewModel() {
        y0 y0VarA = z0.a(0);
        this.startedOffersPages = y0VarA;
        y0 y0VarA2 = z0.a(0);
        this.startedStorePages = y0VarA2;
        y0 y0VarA3 = z0.a(0);
        this.startedPrivacyPages = y0VarA3;
        y0 y0VarA4 = z0.a(0);
        this.pendingPrivacyPages = y0VarA4;
        this.offersOrStorePagesVisible = Q0.o(new f0(y0VarA, y0VarA2, new b(3, null)));
        this.privacyPageVisible = Q0.o(new f0(y0VarA3, y0VarA4, new c(3, null)));
    }

    private final void decrement(j0<Integer> j0Var) {
        Integer value;
        int iIntValue;
        do {
            value = j0Var.getValue();
            iIntValue = value.intValue() - 1;
            if (iIntValue < 0) {
                iIntValue = 0;
            }
        } while (!j0Var.compareAndSet(value, Integer.valueOf(iIntValue)));
    }

    private final void increment(j0<Integer> j0Var) {
        Integer value;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
    }

    public final Object awaitPrivacyPageStarted(Continuation<? super Unit> continuation) {
        Object objW = Q0.w(this.startedPrivacyPages, new a(2, null), continuation);
        return objW == p129fi.a.COROUTINE_SUSPENDED ? objW : Unit.f62964a;
    }

    public final InterfaceC1832g<Boolean> getOffersOrStorePagesVisible() {
        return this.offersOrStorePagesVisible;
    }

    public final InterfaceC1832g<Boolean> getPrivacyPageVisible() {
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
