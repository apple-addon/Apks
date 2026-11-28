package p233l0;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Qj.InterfaceC1833h;
import V0.T;
import android.os.Build;
import android.view.View;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p192j0.d;
import p252m1.A;
import p308oi.l;
import p308oi.p;
import p312p1.U0;

/* JADX INFO: renamed from: l0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {125}, m = "invokeSuspend", v = 1)
public final class C5270b extends i implements p<U0, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f63138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5268a f63139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5272c f63140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C5312w0 f63141e;

    /* JADX INFO: renamed from: l0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {BR.frequencyTxt}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f63143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U0 f63144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C5268a f63145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C5272c f63146e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C5312w0 f63147f;

        /* JADX INFO: renamed from: l0.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", l = {140, 141}, m = "invokeSuspend", v = 1)
        public static final class C0747a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C5272c f63149b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C5306t0 f63150c;

            /* JADX INFO: renamed from: l0.b$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0748a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ C5306t0 f63151a;

                public C0748a(C5306t0 c5306t0) {
                    this.f63151a = c5306t0;
                }

                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C5306t0 c5306t0 = this.f63151a;
                    if (Build.VERSION.SDK_INT >= 34) {
                        c5306t0.a().startStylusHandwriting(c5306t0.f63377a);
                    }
                    return Unit.f62964a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0747a(C5272c c5272c, C5306t0 c5306t0, Continuation continuation) {
                super(2, continuation);
                this.f63149b = c5272c;
                this.f63150c = c5306t0;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0747a(this.f63149b, this.f63150c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0747a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
            
                if (Qj.o0.l((Qj.o0) r5, r1, r4) == r0) goto L17;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f63148a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 == r2) goto L14
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L14:
                    p020ai.r.b(r5)
                    goto L48
                L18:
                    p020ai.r.b(r5)
                    goto L2e
                L1c:
                    p020ai.r.b(r5)
                    com.apple.android.music.collection.mediaapi.fragment.h0 r5 = new com.apple.android.music.collection.mediaapi.fragment.h0
                    r1 = 2
                    r5.<init>(r1)
                    r4.f63148a = r3
                    java.lang.Object r5 = p506z0.C6987m0.b(r5, r4)
                    if (r5 != r0) goto L2e
                    goto L47
                L2e:
                    l0.c r5 = r4.f63149b
                    Qj.i0 r5 = r5.k()
                    if (r5 == 0) goto L4e
                    l0.b$a$a$a r1 = new l0.b$a$a$a
                    l0.t0 r3 = r4.f63150c
                    r1.<init>(r3)
                    r4.f63148a = r2
                    Qj.o0 r5 = (Qj.o0) r5
                    fi.a r4 = Qj.o0.l(r5, r1, r4)
                    if (r4 != r0) goto L48
                L47:
                    return r0
                L48:
                    ai.h r4 = new ai.h
                    r4.<init>()
                    throw r4
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: p233l0.C5270b.a.C0747a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: l0.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0749b extends C5267k implements l<T, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C5312w0 f63152a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0749b(C5312w0 c5312w0) {
                super(1, kotlin.jvm.internal.l.a.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                this.f63152a = c5312w0;
            }

            @Override // p308oi.l
            public final Unit invoke(T t9) {
                float[] fArr = t9.f23204a;
                A a10 = (A) this.f63152a.f63388T.getValue();
                if (a10 != null) {
                    if (!a10.b()) {
                        a10 = null;
                    }
                    if (a10 != null) {
                        a10.u(fArr);
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U0 u9, C5268a c5268a, C5272c c5272c, C5312w0 c5312w0, Continuation continuation) {
            super(2, continuation);
            this.f63144c = u9;
            this.f63145d = c5268a;
            this.f63146e = c5272c;
            this.f63147f = c5312w0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f63144c, this.f63145d, this.f63146e, this.f63147f, continuation);
            aVar.f63143b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<?> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63142a;
            C5272c c5272c = this.f63146e;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g10 = (G) this.f63143b;
                    B0.a aVar2 = B0.f63004a;
                    U0 u9 = this.f63144c;
                    View view = u9.getView();
                    aVar2.getClass();
                    C5306t0 c5306t0 = new C5306t0(view);
                    C0 c10 = new C0(u9.getView(), new C0749b(this.f63147f), c5306t0);
                    if (d.f59979a) {
                        C1699g.c(g10, null, null, new C0747a(c5272c, c5306t0, null), 3);
                    }
                    C5268a c5268a = this.f63145d;
                    if (c5268a != null) {
                        c5268a.invoke(c10);
                    }
                    c5272c.f63190c = c10;
                    this.f63142a = 1;
                    if (u9.a(c10, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                throw new h();
            } catch (Throwable th2) {
                c5272c.f63190c = null;
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5270b(C5268a c5268a, C5272c c5272c, C5312w0 c5312w0, Continuation continuation) {
        super(2, continuation);
        this.f63139c = c5268a;
        this.f63140d = c5272c;
        this.f63141e = c5312w0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5270b c5270b = new C5270b(this.f63139c, this.f63140d, this.f63141e, continuation);
        c5270b.f63138b = obj;
        return c5270b;
    }

    @Override // p308oi.p
    public final Object invoke(U0 u9, Continuation<?> continuation) {
        return ((C5270b) create(u9, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f63137a;
        if (i10 == 0) {
            r.b(obj);
            a aVar2 = new a((U0) this.f63138b, this.f63139c, this.f63140d, this.f63141e, null);
            this.f63137a = 1;
            if (H.e(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
