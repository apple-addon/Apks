package com.apple.android.music.common;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$setupListeners$3", f = "MainActivity.kt", l = {539}, m = "invokeSuspend")
public final class X extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f40709b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MainActivity f40710a;

        /* JADX INFO: renamed from: com.apple.android.music.common.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0492a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f40711a;

            static {
                int[] iArr = new int[com.apple.android.music.viewmodel.e.values().length];
                try {
                    iArr[com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.APP_FOREGROUND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f40711a = iArr;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.MainActivity$setupListeners$3$1", f = "MainActivity.kt", l = {567, 588}, m = "emit")
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f40712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public P9.a f40713b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f40714c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a<T> f40715d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f40716e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f40715d = aVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f40714c = obj;
                this.f40716e |= Integer.MIN_VALUE;
                return this.f40715d.emit(null, this);
            }
        }

        public a(MainActivity mainActivity) {
            this.f40710a = mainActivity;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x00ec A[Catch: CancellationException -> 0x0163, Exception -> 0x0166, TryCatch #2 {CancellationException -> 0x0163, Exception -> 0x0166, blocks: (B:13:0x002b, B:18:0x003e, B:50:0x00de, B:52:0x00ec, B:53:0x00f9, B:21:0x0046, B:31:0x0060, B:35:0x006e, B:38:0x0079, B:36:0x0072, B:37:0x0076, B:39:0x007e, B:42:0x00a0, B:44:0x00af, B:45:0x00c1, B:47:0x00cf, B:54:0x0103, B:56:0x0111, B:58:0x0115, B:60:0x011f, B:67:0x0142, B:69:0x014b, B:72:0x0152, B:71:0x014f, B:61:0x0125, B:63:0x012b, B:66:0x0132), top: B:80:0x0020 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00db, code lost:
        
            if (Qb.a.d(r9, false, r0, 3) == r1) goto L49;
         */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(P9.a r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                Method dump skipped, instruction units count: 369
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.X.a.emit(P9.a, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(MainActivity mainActivity, Continuation<? super X> continuation) {
        super(2, continuation);
        this.f40709b = mainActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new X(this.f40709b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((X) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f40708a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            P9.f.f15333a.getClass();
            Qj.k0 k0Var = P9.f.f15342j;
            a aVar2 = new a(this.f40709b);
            this.f40708a = 1;
            if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        throw new p020ai.h();
    }
}
