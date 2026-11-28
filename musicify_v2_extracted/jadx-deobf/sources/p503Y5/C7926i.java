package p503Y5;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p295O1.C4287a;
import p355Qj.C4901y0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p708j6.AbstractC19315a;
import p708j6.C19318d;
import p708j6.C19321g;

/* JADX INFO: renamed from: Y5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7926i implements InterfaceC4864g<C19321g> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4901y0 f27116a;

    /* JADX INFO: renamed from: Y5.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f27117a;

        /* JADX INFO: renamed from: Y5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "coil.compose.ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2", m24904f = "ConstraintsSizeResolver.kt", m24905l = {C13449BR.isFirst}, m24906m = "emit")
        public static final class C26071a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f27118a;

            /* JADX INFO: renamed from: b */
            public int f27119b;

            public C26071a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f27118a = obj;
                this.f27119b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h) {
            this.f27117a = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C26071a c26071a;
            C19321g c19321g;
            if (continuation instanceof C26071a) {
                c26071a = (C26071a) continuation;
                int i10 = c26071a.f27119b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26071a.f27119b = i10 - Integer.MIN_VALUE;
                } else {
                    c26071a = new C26071a(continuation);
                }
            } else {
                c26071a = new C26071a(continuation);
            }
            Object obj2 = c26071a.f27118a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26071a.f27119b;
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                long j10 = ((C4287a) obj).f14574a;
                C19318d c19318d = C7940w.f27152b;
                int i12 = (int) (3 & j10);
                int i13 = (((i12 & 2) >> 1) * 3) + ((i12 & 1) << 1);
                if (((((int) (j10 >> 33)) & ((1 << (i13 + 13)) - 1)) - 1 == 0) || ((((1 << (18 - i13)) - 1) & ((int) (j10 >> (i13 + 46)))) - 1 == 0)) {
                    c19321g = null;
                } else {
                    c19321g = new C19321g(C4287a.m6449d(j10) ? new AbstractC19315a.a(C4287a.m6453h(j10)) : AbstractC19315a.b.f61791a, C4287a.m6448c(j10) ? new AbstractC19315a.a(C4287a.m6452g(j10)) : AbstractC19315a.b.f61791a);
                }
                if (c19321g != null) {
                    c26071a.f27119b = 1;
                    if (this.f27117a.emit(c19321g, c26071a) == enumC18475a) {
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

    public C7926i(C4901y0 c4901y0) {
        this.f27116a = c4901y0;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super C19321g> interfaceC4866h, Continuation continuation) throws Throwable {
        Object objCollect = this.f27116a.collect(new a(interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
