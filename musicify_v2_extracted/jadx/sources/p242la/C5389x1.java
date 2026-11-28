package p242la;

import I.C1231c;
import I.C1250l0;
import I.C1251m;
import I.C1255o;
import Nj.C1699g;
import Nj.G;
import O1.s;
import U.L;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;
import p425ui.j;

/* JADX INFO: renamed from: la.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5389x1 implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f64228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f64229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G f64230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ L f64231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f64232e;

    /* JADX INFO: renamed from: la.x1$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1", f = "ArtistScrollEffects.kt", l = {327}, m = "onPostFling-RZ2iAVY")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f64233a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f64235c;

        public a(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f64233a = obj;
            this.f64235c |= Integer.MIN_VALUE;
            return C5389x1.this.z(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: la.x1$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPostScroll$1", f = "ArtistScrollEffects.kt", l = {BR.negativeOptionDrawable}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f64237b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1231c<Float, C1255o> c1231c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f64237b = c1231c;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f64237b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64236a;
            if (i10 == 0) {
                r.b(obj);
                Float f10 = new Float(0.0f);
                C1250l0 c1250l0E = C1251m.e(0.0f, 1500.0f, null, 5);
                this.f64236a = 1;
                if (C1231c.c(this.f64237b, f10, c1250l0E, null, this, 12) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: la.x1$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPostScroll$2", f = "ArtistScrollEffects.kt", l = {BR.offline}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f64239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f64240c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1231c<Float, C1255o> c1231c, float f10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f64239b = c1231c;
            this.f64240c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f64239b, this.f64240c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64238a;
            if (i10 == 0) {
                r.b(obj);
                Float f10 = new Float(this.f64240c);
                this.f64238a = 1;
                if (this.f64239b.e(f10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: la.x1$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1", f = "ArtistScrollEffects.kt", l = {319}, m = "onPreFling-QWom1Mo")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f64241a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f64243c;

        public d(p150gi.c cVar) {
            super(cVar);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f64241a = obj;
            this.f64243c |= Integer.MIN_VALUE;
            return C5389x1.this.F1(0L, this);
        }
    }

    /* JADX INFO: renamed from: la.x1$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistScrollEffectsKt$rememberOverscrollNestedScrollConnection$1$1$onPreScroll$1", f = "ArtistScrollEffects.kt", l = {BR.memoryUsageString}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1231c<Float, C1255o> f64245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f64246c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C1231c<Float, C1255o> c1231c, float f10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f64245b = c1231c;
            this.f64246c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f64245b, this.f64246c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f64244a;
            if (i10 == 0) {
                r.b(obj);
                Float f10 = new Float(this.f64246c);
                this.f64244a = 1;
                if (this.f64245b.e(f10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public C5389x1(C1231c<Float, C1255o> c1231c, G g10, L l, float f10) {
        this.f64229b = c1231c;
        this.f64230c = g10;
        this.f64231d = l;
        this.f64232e = f10;
        this.f64228a = c1231c.d().floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p154h1.a
    public final Object F1(long j10, Continuation<? super s> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f64243c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f64243c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d((p150gi.c) continuation);
            }
        } else {
            dVar = new d((p150gi.c) continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.f64241a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar2.f64243c;
        if (i11 == 0) {
            r.b(obj);
            if (this.f64228a > 0.0f) {
                this.f64228a = 0.0f;
                Float f10 = new Float(0.0f);
                C1250l0 c1250l0E = C1251m.e(0.0f, 1500.0f, null, 5);
                dVar2.f64243c = 1;
                if (C1231c.c(this.f64229b, f10, c1250l0E, null, dVar2, 12) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return new s(0L);
    }

    @Override // p154h1.a
    public final long V(int i10, long j10) {
        if (this.f64228a <= 0.0f) {
            return 0L;
        }
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i11) >= 0.0f) {
            return 0L;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i11);
        float f10 = this.f64228a;
        float f11 = -f10;
        if (fIntBitsToFloat < f11) {
            fIntBitsToFloat = f11;
        }
        float f12 = f10 + fIntBitsToFloat;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        this.f64228a = f12;
        C1699g.c(this.f64230c, null, null, new e(this.f64229b, f12, null), 3);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        G g10 = this.f64230c;
        C1231c<Float, C1255o> c1231c = this.f64229b;
        if (i10 == 2 && this.f64228a > 0.0f) {
            this.f64228a = 0.0f;
            C1699g.c(g10, null, null, new b(c1231c, null), 3);
            return 0L;
        }
        int i11 = (int) (j11 & 4294967295L);
        if (Float.intBitsToFloat(i11) > 0.0f) {
            L l = this.f64231d;
            if (l.h() == 0 && l.i() == 0) {
                float fG = j.g((Float.intBitsToFloat(i11) * 0.4f) + this.f64228a, 0.0f, this.f64232e);
                this.f64228a = fG;
                C1699g.c(g10, null, null, new c(c1231c, fG, null), 3);
                return (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
            }
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p154h1.a
    public final Object z(long j10, long j11, Continuation<? super s> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f64235c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f64235c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a((p150gi.c) continuation);
            }
        } else {
            aVar = new a((p150gi.c) continuation);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f64233a;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar2.f64235c;
        if (i11 == 0) {
            r.b(obj);
            if (this.f64228a > 0.0f) {
                this.f64228a = 0.0f;
                Float f10 = new Float(0.0f);
                C1250l0 c1250l0E = C1251m.e(0.0f, 1500.0f, null, 5);
                aVar2.f64235c = 1;
                if (C1231c.c(this.f64229b, f10, c1250l0E, null, aVar2, 12) == aVar3) {
                    return aVar3;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return new s(0L);
    }
}
