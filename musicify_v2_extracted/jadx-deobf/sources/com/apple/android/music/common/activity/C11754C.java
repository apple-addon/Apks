package com.apple.android.music.common.activity;

import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9146P;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000A.C0001b;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p324P9.C4597i;
import p355Qj.C4873k0;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1", m24904f = "ConsumptionOnlyActivity.kt", m24905l = {63}, m24906m = "invokeSuspend")
public final class C11754C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f42374a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ConsumptionOnlyActivity f42375b;

    /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$observeAppEvents$1$1", m24904f = "ConsumptionOnlyActivity.kt", m24905l = {69}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42376a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ConsumptionOnlyActivity f42377b;

        /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26159a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ConsumptionOnlyActivity f42378a;

            /* JADX INFO: renamed from: com.apple.android.music.common.activity.C$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C26160a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f42379a;

                static {
                    int[] iArr = new int[EnumC15618e.values().length];
                    try {
                        iArr[EnumC15618e.ACCOUNT_CHANGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC15618e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f42379a = iArr;
                }
            }

            public C26159a(ConsumptionOnlyActivity consumptionOnlyActivity) {
                this.f42378a = consumptionOnlyActivity;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C4589a c4589a = (C4589a) obj;
                ConsumptionOnlyActivity consumptionOnlyActivity = this.f42378a;
                Objects.toString(c4589a.f15516a);
                int i10 = C26160a.f42379a[c4589a.f15516a.ordinal()];
                if (i10 == 1) {
                    Loader f50480t0 = consumptionOnlyActivity.getF50480T0();
                    if (f50480t0 != null) {
                        f50480t0.m16160b();
                    }
                    ((CustomTextButton) consumptionOnlyActivity.findViewById(R.id.offer_btn)).setText(C0001b.m7g() ? R.string.account_sign_out : R.string.sign_in);
                } else if (i10 == 2) {
                    Object obj2 = c4589a.f15517b;
                    C4597i c4597i = obj2 instanceof C4597i ? (C4597i) obj2 : null;
                    Boolean boolValueOf = c4597i != null ? Boolean.valueOf(c4597i.f15546a) : null;
                    if (boolValueOf != null) {
                        ConsumptionOnlyActivity.m15984Z0(consumptionOnlyActivity, boolValueOf.booleanValue());
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConsumptionOnlyActivity consumptionOnlyActivity, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f42377b = consumptionOnlyActivity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f42377b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42376a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                C26159a c26159a = new C26159a(this.f42377b);
                this.f42376a = 1;
                Object objCollect = c4873k0.f16331a.collect(new C11758D(c26159a), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11754C(ConsumptionOnlyActivity consumptionOnlyActivity, Continuation<? super C11754C> continuation) {
        super(2, continuation);
        this.f42375b = consumptionOnlyActivity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C11754C(this.f42375b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C11754C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f42374a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC9187u.b bVar = AbstractC9187u.b.STARTED;
            ConsumptionOnlyActivity consumptionOnlyActivity = this.f42375b;
            a aVar = new a(consumptionOnlyActivity, null);
            this.f42374a = 1;
            if (C9146P.m12787b(consumptionOnlyActivity, bVar, aVar, this) == enumC18475a) {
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
