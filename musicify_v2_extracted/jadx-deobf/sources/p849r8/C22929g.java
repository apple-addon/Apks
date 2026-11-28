package p849r8;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.utils.C15497H;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p658gc.C18715d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: r8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2", m24904f = "FpdiHealthProbe.kt", m24905l = {55}, m24906m = "invokeSuspend")
public final class C22929g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f76586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f76587b;

    /* JADX INFO: renamed from: r8.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$1", m24904f = "FpdiHealthProbe.kt", m24905l = {54}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super C4589a>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f76588a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f76589b;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f76589b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f76588a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f76589b;
                C4589a c4589a = new C4589a(EnumC15618e.APP_FOREGROUND, null);
                this.f76588a = 1;
                if (interfaceC4866h.emit(c4589a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: r8.g$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$2", m24904f = "FpdiHealthProbe.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f76590a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f76590a = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f76590a, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4589a c4589a, Continuation<? super Boolean> continuation) {
            return ((b) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C18715d.m24829d().getClass();
            return Boolean.valueOf(C18715d.m24831f(this.f76590a));
        }
    }

    /* JADX INFO: renamed from: r8.g$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$3", m24904f = "FpdiHealthProbe.kt", m24905l = {57}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f76591a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f76592b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f76592b = context;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f76592b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f76591a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C22923a c22923a = C22923a.f76564a;
                this.f76591a = 1;
                if (C22923a.m29259a(c22923a, this.f76592b, "on_app_foreground", this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22929g(Context context, Continuation<? super C22929g> continuation) {
        super(2, continuation);
        this.f76587b = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C22929g(this.f76587b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C22929g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f76586a;
        Context context = this.f76587b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4594f.f15522a.getClass();
            C4900y c4900y = new C4900y(C4594f.f15531j, new a(2, null));
            b bVar = new b(context, null);
            this.f76586a = 1;
            if (C12947Q0.m16693w(c4900y, bVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C7858c c7858c = C4087Y.f13770a;
        C15497H.m19337a("FpdiHealthProbe", ExecutorC7857b.f26834b, new c(context, null));
        return Unit.f64582a;
    }
}
