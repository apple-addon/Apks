package p503Y5;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.C4901y0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p419U0.C6546f;
import p708j6.AbstractC19315a;
import p708j6.C19318d;
import p708j6.C19321g;
import p837qi.C22829a;

/* JADX INFO: renamed from: Y5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7921d implements InterfaceC4864g<C19321g> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4901y0 f27104a;

    /* JADX INFO: renamed from: Y5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f27105a;

        /* JADX INFO: renamed from: Y5.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2", m24904f = "AsyncImagePainter.kt", m24905l = {C13449BR.isFirst}, m24906m = "emit")
        public static final class C26070a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f27106a;

            /* JADX INFO: renamed from: b */
            public int f27107b;

            public C26070a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f27106a = obj;
                this.f27107b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h) {
            this.f27105a = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26070a c26070a;
            C19321g c19321g;
            if (continuation instanceof C26070a) {
                c26070a = (C26070a) continuation;
                int i10 = c26070a.f27107b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26070a.f27107b = i10 - Integer.MIN_VALUE;
                } else {
                    c26070a = new C26070a(continuation);
                }
            } else {
                c26070a = new C26070a(continuation);
            }
            Object obj2 = c26070a.f27106a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26070a.f27107b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                long j10 = ((C6546f) obj).f22033a;
                if (j10 == 9205357640488583168L) {
                    c19321g = C19321g.f61795c;
                } else {
                    C19318d c19318d = C7940w.f27152b;
                    if (C6546f.m8835d(j10) < 0.5d || C6546f.m8833b(j10) < 0.5d) {
                        c19321g = null;
                    } else {
                        float fM8835d = C6546f.m8835d(j10);
                        AbstractC19315a aVar = (Float.isInfinite(fM8835d) || Float.isNaN(fM8835d)) ? AbstractC19315a.b.f61791a : new AbstractC19315a.a(C22829a.m29134b(C6546f.m8835d(j10)));
                        float fM8833b = C6546f.m8833b(j10);
                        c19321g = new C19321g(aVar, (Float.isInfinite(fM8833b) || Float.isNaN(fM8833b)) ? AbstractC19315a.b.f61791a : new AbstractC19315a.a(C22829a.m29134b(C6546f.m8833b(j10))));
                    }
                }
                if (c19321g != null) {
                    c26070a.f27107b = 1;
                    if (this.f27105a.emit(c19321g, c26070a) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj2);
            }
            return Unit.f64582a;
        }
    }

    public C7921d(C4901y0 c4901y0) {
        this.f27104a = c4901y0;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super C19321g> interfaceC4866h, Continuation continuation) throws Throwable {
        Object objCollect = this.f27104a.collect(new a(interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
