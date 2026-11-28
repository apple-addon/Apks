package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import androidx.paging.C9323i0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6330l0 implements InterfaceC4864g<AbstractC9281C<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f21275a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9323i0 f21276b;

    /* JADX INFO: renamed from: T4.l0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f21277a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9323i0 f21278b;

        /* JADX INFO: renamed from: T4.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.SeparatorsKt$insertEventSeparators$$inlined$map$1$2", m24904f = "Separators.kt", m24905l = {224, C13449BR.isExplicit}, m24906m = "emit")
        public static final class C26030a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f21279a;

            /* JADX INFO: renamed from: b */
            public int f21280b;

            /* JADX INFO: renamed from: c */
            public InterfaceC4866h f21281c;

            public C26030a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21279a = obj;
                this.f21280b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h, C9323i0 c9323i0) {
            this.f21277a = interfaceC4866h;
            this.f21278b = c9323i0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
        
            if (r6.emit(r8, r0) == r1) goto L22;
         */
        @Override // p355Qj.InterfaceC4866h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            C26030a c26030a;
            InterfaceC4866h interfaceC4866h;
            if (continuation instanceof C26030a) {
                c26030a = (C26030a) continuation;
                int i10 = c26030a.f21280b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26030a.f21280b = i10 - Integer.MIN_VALUE;
                } else {
                    c26030a = new C26030a(continuation);
                }
            } else {
                c26030a = new C26030a(continuation);
            }
            Object obj2 = c26030a.f21279a;
            Object obj3 = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26030a.f21280b;
            if (i11 != 0) {
                if (i11 == 1) {
                    InterfaceC4866h interfaceC4866h2 = c26030a.f21281c;
                    C8541r.m11034b(obj2);
                    interfaceC4866h = interfaceC4866h2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj2);
            InterfaceC4866h interfaceC4866h3 = this.f21277a;
            c26030a.f21281c = interfaceC4866h3;
            c26030a.f21280b = 1;
            Object objM13209a = this.f21278b.m13209a((AbstractC9281C) obj, c26030a);
            if (objM13209a != obj3) {
                obj2 = objM13209a;
                interfaceC4866h = interfaceC4866h3;
            }
            return obj3;
            c26030a.f21281c = null;
            c26030a.f21280b = 2;
        }
    }

    public C6330l0(InterfaceC4864g interfaceC4864g, C9323i0 c9323i0) {
        this.f21275a = interfaceC4864g;
        this.f21276b = c9323i0;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super AbstractC9281C<Object>> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f21275a.collect(new a(interfaceC4866h, this.f21276b), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
