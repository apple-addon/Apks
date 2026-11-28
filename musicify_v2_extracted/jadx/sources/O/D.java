package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<Float, Float> f13716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f13717b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.Q0 f13718c = new K.Q0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f13719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f13720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f13721f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", f = "ScrollableState.kt", l = {BR.isButtonEnabled}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13722a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K.O0 f13724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<O0, Continuation<? super Unit>, Object> f13725d;

        /* JADX INFO: renamed from: O.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", f = "ScrollableState.kt", l = {BR.isDarkArtwork}, m = "invokeSuspend", v = 1)
        public static final class C0135a extends p150gi.i implements p308oi.p<O0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f13726a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f13727b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ D f13728c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p308oi.p<O0, Continuation<? super Unit>, Object> f13729d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0135a(D d10, p308oi.p<? super O0, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C0135a> continuation) {
                super(2, continuation);
                this.f13728c = d10;
                this.f13729d = pVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0135a c0135a = new C0135a(this.f13728c, this.f13729d, continuation);
                c0135a.f13727b = obj;
                return c0135a;
            }

            @Override // p308oi.p
            public final Object invoke(O0 o10, Continuation<? super Unit> continuation) {
                return ((C0135a) create(o10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f13726a;
                D d10 = this.f13728c;
                try {
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        O0 o10 = (O0) this.f13727b;
                        d10.f13719d.setValue(Boolean.TRUE);
                        p308oi.p<O0, Continuation<? super Unit>, Object> pVar = this.f13729d;
                        this.f13726a = 1;
                        if (pVar.invoke(o10, this) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                    d10.f13719d.setValue(Boolean.FALSE);
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    d10.f13719d.setValue(Boolean.FALSE);
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(K.O0 o10, p308oi.p<? super O0, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13724c = o10;
            this.f13725d = pVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return D.this.new a(this.f13724c, this.f13725d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f13722a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                D d10 = D.this;
                K.Q0 q2 = d10.f13718c;
                b bVar = d10.f13717b;
                C0135a c0135a = new C0135a(d10, this.f13725d, null);
                this.f13722a = 1;
                q2.getClass();
                if (Nj.H.e(new K.S0(this.f13724c, q2, c0135a, bVar, null), this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O0 {
        public b() {
        }

        @Override // O.O0
        public final float c(float f10) {
            if (Float.isNaN(f10)) {
                return 0.0f;
            }
            D d10 = D.this;
            float fFloatValue = d10.f13716a.invoke(Float.valueOf(f10)).floatValue();
            d10.f13720e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            d10.f13721f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public D(p308oi.l<? super Float, Float> lVar) {
        this.f13716a = lVar;
        Boolean bool = Boolean.FALSE;
        this.f13719d = C4.f.h(bool);
        this.f13720e = C4.f.h(bool);
        this.f13721f = C4.f.h(bool);
    }

    @Override // O.e1
    public final Object a(K.O0 o10, p308oi.p<? super O0, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        Object objE = Nj.H.e(new a(o10, pVar, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O.e1
    public final boolean b() {
        return ((Boolean) this.f13719d.getValue()).booleanValue();
    }

    @Override // O.e1
    public final float e(float f10) {
        return this.f13716a.invoke(Float.valueOf(f10)).floatValue();
    }
}
