package Z4;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Zf.q;
import android.net.Uri;
import android.view.InputEvent;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p007a5.k;
import p007a5.m;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: Z4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0313a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p007a5.c f28142a;

        /* JADX INFO: renamed from: Z4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", f = "MeasurementManagerFutures.kt", l = {BR.imageUrl}, m = "invokeSuspend")
        public static final class C0314a extends i implements p<G, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28143a;

            public C0314a(Continuation<? super C0314a> continuation) {
                super(2, continuation);
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0313a.this.new C0314a(continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Integer> continuation) {
                return ((C0314a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f28143a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                r.b(obj);
                C0313a c0313a = C0313a.this;
                this.f28143a = 1;
                Object objA = c0313a.f28142a.a(this);
                return objA == aVar ? aVar : objA;
            }
        }

        /* JADX INFO: renamed from: Z4.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {143}, m = "invokeSuspend")
        public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28145a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uri f28147c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ InputEvent f28148d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Uri uri, InputEvent inputEvent, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f28147c = uri;
                this.f28148d = inputEvent;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0313a.this.new b(this.f28147c, this.f28148d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f28145a;
                if (i10 == 0) {
                    r.b(obj);
                    C0313a c0313a = C0313a.this;
                    this.f28145a = 1;
                    if (c0313a.f28142a.c(this.f28147c, this.f28148d, this) == aVar) {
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

        /* JADX INFO: renamed from: Z4.a$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$2", f = "MeasurementManagerFutures.kt", l = {BR.hasArtistLink}, m = "invokeSuspend")
        public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28149a;

            public c(k kVar, Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0313a.this.new c(null, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f28149a;
                if (i10 == 0) {
                    r.b(obj);
                    C0313a c0313a = C0313a.this;
                    this.f28149a = 1;
                    if (c0313a.f28142a.b(null, this) == aVar) {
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

        /* JADX INFO: renamed from: Z4.a$a$d */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {BR.heroArtwork}, m = "invokeSuspend")
        public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f28151a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uri f28153c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Uri uri, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f28153c = uri;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return C0313a.this.new d(this.f28153c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f28151a;
                if (i10 == 0) {
                    r.b(obj);
                    C0313a c0313a = C0313a.this;
                    this.f28151a = 1;
                    if (c0313a.f28142a.d(this.f28153c, this) == aVar) {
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

        public C0313a(p007a5.c cVar) {
            this.f28142a = cVar;
        }

        @Override // Z4.a
        public q<Integer> a() {
            return Y4.b.a(C1699g.a(H.a(Y.f13596a), null, null, new C0314a(null), 3));
        }

        @Override // Z4.a
        public q<Unit> b(Uri trigger) {
            l.g(trigger, "trigger");
            return Y4.b.a(C1699g.a(H.a(Y.f13596a), null, null, new d(trigger, null), 3));
        }

        public q<Unit> c(p007a5.a deletionRequest) {
            l.g(deletionRequest, "deletionRequest");
            throw null;
        }

        public q<Unit> d(k request) {
            l.g(request, "request");
            return Y4.b.a(C1699g.a(H.a(Y.f13596a), null, null, new c(request, null), 3));
        }

        public q<Unit> e(Uri attributionSource, InputEvent inputEvent) {
            l.g(attributionSource, "attributionSource");
            return Y4.b.a(C1699g.a(H.a(Y.f13596a), null, null, new b(attributionSource, inputEvent, null), 3));
        }

        public q<Unit> f(p007a5.l request) {
            l.g(request, "request");
            throw null;
        }

        public q<Unit> g(m request) {
            l.g(request, "request");
            throw null;
        }
    }

    public abstract q<Integer> a();

    public abstract q<Unit> b(Uri uri);
}
