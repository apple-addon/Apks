package p355Qj;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4895v0 implements InterfaceC4893u0 {

    /* JADX INFO: renamed from: Qj.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.StartedLazily$command$1", m24904f = "SharingStarted.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super EnumC4889s0>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f16427a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f16428b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4899x0<Integer> f16429c;

        /* JADX INFO: renamed from: Qj.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26011a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19960B f16430a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4866h<EnumC4889s0> f16431b;

            /* JADX INFO: renamed from: Qj.v0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", m24904f = "SharingStarted.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "emit")
            public static final class C26012a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f16432a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C26011a<T> f16433b;

                /* JADX INFO: renamed from: c */
                public int f16434c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C26012a(C26011a<? super T> c26011a, Continuation<? super C26012a> continuation) {
                    super(continuation);
                    this.f16433b = c26011a;
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f16432a = obj;
                    this.f16434c |= Integer.MIN_VALUE;
                    return this.f16433b.m7130c(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C26011a(C19960B c19960b, InterfaceC4866h<? super EnumC4889s0> interfaceC4866h) {
                this.f16430a = c19960b;
                this.f16431b = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: c */
            public final Object m7130c(int i10, Continuation<? super Unit> continuation) {
                C26012a c26012a;
                if (continuation instanceof C26012a) {
                    c26012a = (C26012a) continuation;
                    int i11 = c26012a.f16434c;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c26012a.f16434c = i11 - Integer.MIN_VALUE;
                    } else {
                        c26012a = new C26012a(this, continuation);
                    }
                } else {
                    c26012a = new C26012a(this, continuation);
                }
                Object obj = c26012a.f16432a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i12 = c26012a.f16434c;
                if (i12 == 0) {
                    C8541r.m11034b(obj);
                    if (i10 > 0) {
                        C19960B c19960b = this.f16430a;
                        if (!c19960b.f64583a) {
                            c19960b.f64583a = true;
                            EnumC4889s0 enumC4889s0 = EnumC4889s0.START;
                            c26012a.f16434c = 1;
                            if (this.f16431b.emit(enumC4889s0, c26012a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    }
                    return Unit.f64582a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m7130c(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4899x0<Integer> interfaceC4899x0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16429c = interfaceC4899x0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f16429c, continuation);
            aVar.f16428b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super EnumC4889s0> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f16427a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26011a c26011a = new C26011a(new C19960B(), (InterfaceC4866h) this.f16428b);
                this.f16427a = 1;
                if (this.f16429c.collect(c26011a, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    @Override // p355Qj.InterfaceC4893u0
    /* JADX INFO: renamed from: b */
    public final InterfaceC4864g<EnumC4889s0> mo1723b(InterfaceC4899x0<Integer> interfaceC4899x0) {
        return new C4877m0(new a(interfaceC4899x0, null));
    }

    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
