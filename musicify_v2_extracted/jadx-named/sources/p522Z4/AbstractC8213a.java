package p522Z4;

import ai.C8541r;
import android.net.Uri;
import android.view.InputEvent;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p502Y4.C7917b;
import p533Zf.InterfaceFutureC8297q;
import p544a5.AbstractC8411c;
import p544a5.C8409a;
import p544a5.C8419k;
import p544a5.C8420l;
import p544a5.C8421m;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8213a {

    /* JADX INFO: renamed from: Z4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8213a {

        /* JADX INFO: renamed from: a */
        public final AbstractC8411c f28540a;

        /* JADX INFO: renamed from: Z4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", m24904f = "MeasurementManagerFutures.kt", m24905l = {C13449BR.imageUrl}, m24906m = "invokeSuspend")
        public static final class C26079a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a */
            public int f28541a;

            public C26079a(Continuation<? super C26079a> continuation) {
                super(2, continuation);
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new C26079a(continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
                return ((C26079a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f28541a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                a aVar = a.this;
                this.f28541a = 1;
                Object objMo10911a = aVar.f28540a.mo10911a(this);
                return objMo10911a == enumC18475a ? enumC18475a : objMo10911a;
            }
        }

        /* JADX INFO: renamed from: Z4.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", m24904f = "MeasurementManagerFutures.kt", m24905l = {143}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f28543a;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Uri f28545c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InputEvent f28546d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Uri uri, InputEvent inputEvent, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f28545c = uri;
                this.f28546d = inputEvent;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new b(this.f28545c, this.f28546d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f28543a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = a.this;
                    this.f28543a = 1;
                    if (aVar.f28540a.mo10913c(this.f28545c, this.f28546d, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: Z4.a$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$2", m24904f = "MeasurementManagerFutures.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f28547a;

            public c(C8419k c8419k, Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new c(null, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f28547a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = a.this;
                    this.f28547a = 1;
                    if (aVar.f28540a.mo10912b(null, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: Z4.a$a$d */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", m24904f = "MeasurementManagerFutures.kt", m24905l = {C13449BR.heroArtwork}, m24906m = "invokeSuspend")
        public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f28549a;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Uri f28551c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Uri uri, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f28551c = uri;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new d(this.f28551c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f28549a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    a aVar = a.this;
                    this.f28549a = 1;
                    if (aVar.f28540a.mo10914d(this.f28551c, this) == enumC18475a) {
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

        public a(AbstractC8411c abstractC8411c) {
            this.f28540a = abstractC8411c;
        }

        @Override // p522Z4.AbstractC8213a
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC8297q<Integer> mo10752a() {
            return C7917b.m10379a(C4101g.m6219a(C4054H.m6142a(C4087Y.f13770a), null, null, new C26079a(null), 3));
        }

        @Override // p522Z4.AbstractC8213a
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC8297q<Unit> mo10753b(Uri trigger) {
            C19981l.m26525g(trigger, "trigger");
            return C7917b.m10379a(C4101g.m6219a(C4054H.m6142a(C4087Y.f13770a), null, null, new d(trigger, null), 3));
        }

        /* JADX INFO: renamed from: c */
        public InterfaceFutureC8297q<Unit> m10754c(C8409a deletionRequest) {
            C19981l.m26525g(deletionRequest, "deletionRequest");
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public InterfaceFutureC8297q<Unit> m10755d(C8419k request) {
            C19981l.m26525g(request, "request");
            return C7917b.m10379a(C4101g.m6219a(C4054H.m6142a(C4087Y.f13770a), null, null, new c(request, null), 3));
        }

        /* JADX INFO: renamed from: e */
        public InterfaceFutureC8297q<Unit> m10756e(Uri attributionSource, InputEvent inputEvent) {
            C19981l.m26525g(attributionSource, "attributionSource");
            return C7917b.m10379a(C4101g.m6219a(C4054H.m6142a(C4087Y.f13770a), null, null, new b(attributionSource, inputEvent, null), 3));
        }

        /* JADX INFO: renamed from: f */
        public InterfaceFutureC8297q<Unit> m10757f(C8420l request) {
            C19981l.m26525g(request, "request");
            throw null;
        }

        /* JADX INFO: renamed from: g */
        public InterfaceFutureC8297q<Unit> m10758g(C8421m request) {
            C19981l.m26525g(request, "request");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceFutureC8297q<Integer> mo10752a();

    /* JADX INFO: renamed from: b */
    public abstract InterfaceFutureC8297q<Unit> mo10753b(Uri uri);
}
