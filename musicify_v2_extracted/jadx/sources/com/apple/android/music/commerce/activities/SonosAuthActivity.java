package com.apple.android.music.commerce.activities;

import Nj.C1699g;
import Nj.G;
import Nj.S0;
import Qj.k0;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.library3.Q0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/commerce/activities/SonosAuthActivity;", "Le/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SonosAuthActivity extends p089e.i {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1", f = "SonosAuthActivity.kt", l = {51}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39967a;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1$event$1", f = "SonosAuthActivity.kt", l = {53}, m = "invokeSuspend")
        public static final class C0478a extends p150gi.i implements p308oi.p<G, Continuation<? super P9.a>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f39969a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.SonosAuthActivity$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.commerce.activities.SonosAuthActivity$onCreate$1$event$1$1", f = "SonosAuthActivity.kt", l = {}, m = "invokeSuspend")
            public static final class C0479a extends p150gi.i implements p308oi.p<P9.a, Continuation<? super Boolean>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f39970a;

                public C0479a() {
                    throw null;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0479a c0479a = new C0479a(2, continuation);
                    c0479a.f39970a = obj;
                    return c0479a;
                }

                @Override // p308oi.p
                public final Object invoke(P9.a aVar, Continuation<? super Boolean> continuation) {
                    return ((C0479a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    r.b(obj);
                    return Boolean.valueOf(((P9.a) this.f39970a).f15327a == com.apple.android.music.viewmodel.e.SONOS_AUTH_RESULT);
                }
            }

            public C0478a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0478a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super P9.a> continuation) {
                return ((C0478a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f39969a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15342j;
                C0479a c0479a = new C0479a(2, null);
                this.f39969a = 1;
                Object objW = Q0.w(k0Var, c0479a, this);
                return objW == aVar ? aVar : objW;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SonosAuthActivity.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39967a;
            if (i10 == 0) {
                r.b(obj);
                C0478a c0478a = new C0478a(2, null);
                this.f39967a = 1;
                obj = S0.d(30000L, c0478a, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            P9.a aVar2 = (P9.a) obj;
            Object obj2 = aVar2 != null ? aVar2.f15328b : null;
            d dVar = obj2 instanceof d ? (d) obj2 : null;
            int i11 = dVar != null ? dVar.f39988a : 0;
            Intent intent = dVar != null ? dVar.f39989b : null;
            SonosAuthActivity sonosAuthActivity = SonosAuthActivity.this;
            sonosAuthActivity.setResult(i11, intent);
            sonosAuthActivity.finish();
            return Unit.f62964a;
        }
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data == null) {
            setResult(0);
            finish();
            return;
        }
        C1699g.c(E.a.g(this), null, null, new a(null), 3);
        if (bundle == null) {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setData(data);
            intent.addFlags(268435456);
            startActivity(intent);
        }
    }
}
