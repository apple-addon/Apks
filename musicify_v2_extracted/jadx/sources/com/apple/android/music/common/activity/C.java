package com.apple.android.music.common.activity;

import Qj.InterfaceC1833h;
import Qj.k0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.P;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.Loader;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1", f = "ConsumptionOnlyActivity.kt", l = {63}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConsumptionOnlyActivity f41183b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1$1", f = "ConsumptionOnlyActivity.kt", l = {69}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ConsumptionOnlyActivity f41185b;

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0496a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ConsumptionOnlyActivity f41186a;

            /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0497a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f41187a;

                static {
                    int[] iArr = new int[com.apple.android.music.viewmodel.e.values().length];
                    try {
                        iArr[com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f41187a = iArr;
                }
            }

            public C0496a(ConsumptionOnlyActivity consumptionOnlyActivity) {
                this.f41186a = consumptionOnlyActivity;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                P9.a aVar = (P9.a) obj;
                ConsumptionOnlyActivity consumptionOnlyActivity = this.f41186a;
                Objects.toString(aVar.f15327a);
                int i10 = C0497a.f41187a[aVar.f15327a.ordinal()];
                if (i10 == 1) {
                    Loader f49113t0 = consumptionOnlyActivity.getF49113T0();
                    if (f49113t0 != null) {
                        f49113t0.b();
                    }
                    ((CustomTextButton) consumptionOnlyActivity.findViewById(R.id.offer_btn)).setText(A.b.g() ? R.string.account_sign_out : R.string.sign_in);
                } else if (i10 == 2) {
                    Object obj2 = aVar.f15328b;
                    P9.i iVar = obj2 instanceof P9.i ? (P9.i) obj2 : null;
                    Boolean boolValueOf = iVar != null ? Boolean.valueOf(iVar.f15356a) : null;
                    if (boolValueOf != null) {
                        ConsumptionOnlyActivity.Z0(consumptionOnlyActivity, boolValueOf.booleanValue());
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConsumptionOnlyActivity consumptionOnlyActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41185b = consumptionOnlyActivity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f41185b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41184a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15342j;
                C0496a c0496a = new C0496a(this.f41185b);
                this.f41184a = 1;
                Object objCollect = k0Var.f16132a.collect(new D(c0496a), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(ConsumptionOnlyActivity consumptionOnlyActivity, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f41183b = consumptionOnlyActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f41183b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f41182a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            ConsumptionOnlyActivity consumptionOnlyActivity = this.f41183b;
            a aVar2 = new a(consumptionOnlyActivity, null);
            this.f41182a = 1;
            if (P.b(consumptionOnlyActivity, bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
