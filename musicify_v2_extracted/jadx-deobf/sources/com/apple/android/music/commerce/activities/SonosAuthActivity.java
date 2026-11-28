package com.apple.android.music.commerce.activities;

import ai.C8541r;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p087E.C0911a;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/commerce/activities/SonosAuthActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SonosAuthActivity extends ActivityC18198i {

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1", m24904f = "SonosAuthActivity.kt", m24905l = {51}, m24906m = "invokeSuspend")
    public static final class C11259a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41147a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1$event$1", m24904f = "SonosAuthActivity.kt", m24905l = {53}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C4589a>, Object> {

            /* JADX INFO: renamed from: a */
            public int f41149a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1$event$1$1", m24904f = "SonosAuthActivity.kt", m24905l = {}, m24906m = "invokeSuspend")
            public static final class C26147a extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f41150a;

                public C26147a() {
                    throw null;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C26147a c26147a = new C26147a(2, continuation);
                    c26147a.f41150a = obj;
                    return c26147a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(C4589a c4589a, Continuation<? super Boolean> continuation) {
                    return ((C26147a) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    return Boolean.valueOf(((C4589a) this.f41150a).f15516a == EnumC15618e.SONOS_AUTH_RESULT);
                }
            }

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C4589a> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f41149a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15531j;
                C26147a c26147a = new C26147a(2, null);
                this.f41149a = 1;
                Object objM16693w = C12947Q0.m16693w(c4873k0, c26147a, this);
                return objM16693w == enumC18475a ? enumC18475a : objM16693w;
            }
        }

        public C11259a(Continuation<? super C11259a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SonosAuthActivity.this.new C11259a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11259a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41147a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                a aVar = new a(2, null);
                this.f41147a = 1;
                obj = C4076S0.m6185d(30000L, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C4589a c4589a = (C4589a) obj;
            Object obj2 = c4589a != null ? c4589a.f15517b : null;
            C11266d c11266d = obj2 instanceof C11266d ? (C11266d) obj2 : null;
            int i11 = c11266d != null ? c11266d.f41168a : 0;
            Intent intent = c11266d != null ? c11266d.f41169b : null;
            SonosAuthActivity sonosAuthActivity = SonosAuthActivity.this;
            sonosAuthActivity.setResult(i11, intent);
            sonosAuthActivity.finish();
            return Unit.f64582a;
        }
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data == null) {
            setResult(0);
            finish();
            return;
        }
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11259a(null), 3);
        if (bundle == null) {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setData(data);
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }
}
