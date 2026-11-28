package p634f5;

import ai.C8541r;
import androidx.room.AbstractC9504w;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2106e1;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p899ue.C23512a;

/* JADX INFO: renamed from: f5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18397f implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f59475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9504w f59476b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2106e1 f59477c;

    /* JADX INFO: renamed from: f5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4866h f59478a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC9504w f59479b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2106e1 f59480c;

        /* JADX INFO: renamed from: f5.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", m24904f = "FlowBuilder.kt", m24905l = {224, C13449BR.isExplicit}, m24906m = "emit")
        public static final class C26216a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f59481a;

            /* JADX INFO: renamed from: b */
            public int f59482b;

            /* JADX INFO: renamed from: c */
            public InterfaceC4866h f59483c;

            public C26216a(Continuation continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f59481a = obj;
                this.f59482b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC4866h interfaceC4866h, AbstractC9504w abstractC9504w, C2106e1 c2106e1) {
            this.f59478a = interfaceC4866h;
            this.f59479b = abstractC9504w;
            this.f59480c = c2106e1;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        
            if (r5.emit(r7, r0) == r1) goto L22;
         */
        @Override // p355Qj.InterfaceC4866h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) throws Throwable {
            C26216a c26216a;
            InterfaceC4866h interfaceC4866h;
            if (continuation instanceof C26216a) {
                c26216a = (C26216a) continuation;
                int i10 = c26216a.f59482b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26216a.f59482b = i10 - Integer.MIN_VALUE;
                } else {
                    c26216a = new C26216a(continuation);
                }
            } else {
                c26216a = new C26216a(continuation);
            }
            Object objM29831k = c26216a.f59481a;
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26216a.f59482b;
            if (i11 != 0) {
                if (i11 == 1) {
                    InterfaceC4866h interfaceC4866h2 = c26216a.f59483c;
                    C8541r.m11034b(objM29831k);
                    interfaceC4866h = interfaceC4866h2;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM29831k);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(objM29831k);
            InterfaceC4866h interfaceC4866h3 = this.f59478a;
            c26216a.f59483c = interfaceC4866h3;
            c26216a.f59482b = 1;
            objM29831k = C23512a.m29831k(this.f59479b, c26216a, this.f59480c, true, false);
            if (objM29831k != obj2) {
                interfaceC4866h = interfaceC4866h3;
            }
            return obj2;
            c26216a.f59483c = null;
            c26216a.f59482b = 2;
        }
    }

    public C18397f(InterfaceC4864g interfaceC4864g, AbstractC9504w abstractC9504w, C2106e1 c2106e1) {
        this.f59475a = interfaceC4864g;
        this.f59476b = abstractC9504w;
        this.f59477c = c2106e1;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation continuation) {
        Object objCollect = this.f59475a.collect(new a(interfaceC4866h, this.f59476b, this.f59477c), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
