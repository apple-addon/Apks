package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p095E7.C1017n;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6316e0 implements InterfaceC4864g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f21238a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1017n f21239b;

    /* JADX INFO: renamed from: T4.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f21240a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1017n f21241b;

        /* JADX INFO: renamed from: T4.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$map$$inlined$transform$1$2", m24904f = "PagingDataTransforms.kt", m24905l = {C13449BR.isFirst, C13449BR.isExplicit}, m24906m = "emit")
        public static final class C26029a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f21242a;

            /* JADX INFO: renamed from: b */
            public int f21243b;

            /* JADX INFO: renamed from: c */
            public InterfaceC4866h f21244c;

            public C26029a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21242a = obj;
                this.f21243b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h, C1017n c1017n) {
            this.f21240a = interfaceC4866h;
            this.f21241b = c1017n;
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
            C26029a c26029a;
            InterfaceC4866h interfaceC4866h;
            if (continuation instanceof C26029a) {
                c26029a = (C26029a) continuation;
                int i10 = c26029a.f21243b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26029a.f21243b = i10 - Integer.MIN_VALUE;
                } else {
                    c26029a = new C26029a(continuation);
                }
            } else {
                c26029a = new C26029a(continuation);
            }
            Object obj2 = c26029a.f21242a;
            Object obj3 = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26029a.f21243b;
            if (i11 != 0) {
                if (i11 == 1) {
                    InterfaceC4866h interfaceC4866h2 = c26029a.f21244c;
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
            InterfaceC4866h interfaceC4866h3 = this.f21240a;
            c26029a.f21244c = interfaceC4866h3;
            c26029a.f21243b = 1;
            Object objMo13124a = ((AbstractC9281C) obj).mo13124a(this.f21241b, c26029a);
            if (objMo13124a != obj3) {
                obj2 = objMo13124a;
                interfaceC4866h = interfaceC4866h3;
            }
            return obj3;
            c26029a.f21244c = null;
            c26029a.f21243b = 2;
        }
    }

    public C6316e0(InterfaceC4864g interfaceC4864g, C1017n c1017n) {
        this.f21238a = interfaceC4864g;
        this.f21239b = c1017n;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f21238a.collect(new a(interfaceC4866h, this.f21239b), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
