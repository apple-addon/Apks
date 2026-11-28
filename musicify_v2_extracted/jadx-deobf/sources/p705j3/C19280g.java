package p705j3;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.InteractiveFrameClock$startInteractive$2", m24904f = "InteractiveFrameClock.kt", m24905l = {132}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19280g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61633a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19281h f61634b;

    /* JADX INFO: renamed from: j3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19281h f61635a;

        public a(C19281h c19281h) {
            this.f61635a = c19281h;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            C19281h c19281h = this.f61635a;
            synchronized (c19281h.f61642g) {
                c19281h.f61643h = c19281h.f61637b;
                c19281h.f61645k = null;
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19280g(C19281h c19281h, Continuation<? super C19280g> continuation) {
        super(2, continuation);
        this.f61634b = c19281h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19280g(this.f61634b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19280g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61633a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f61634b.m25627d();
            C19281h c19281h = this.f61634b;
            this.f61633a = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
            c4111l.m6245s();
            synchronized (c19281h.f61642g) {
                c19281h.f61643h = c19281h.f61638c;
                c19281h.f61645k = c4111l;
                Unit unit = Unit.f64582a;
            }
            c4111l.m6247u(new a(c19281h));
            if (c4111l.m6244r() == enumC18475a) {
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
