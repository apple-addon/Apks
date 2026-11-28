package p808p1;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import p022B0.C0212c;
import p089E1.C0954N;
import p089E1.C0963X;
import p089E1.InterfaceC0945E;
import p089E1.InterfaceInputConnectionC0988w;
import p292Nj.C4111l;
import p786o1.C20977O0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", m24904f = "AndroidPlatformTextInputSession.android.kt", m24905l = {C13449BR.icon}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21405O extends AbstractC18781i implements InterfaceC21237p<C21388F0, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69508a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69509b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21407P f69510c;

    /* JADX INFO: renamed from: p1.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21388F0 f69511a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21407P f69512b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21388F0 c21388f0, C21407P c21407p) {
            super(1);
            this.f69511a = c21388f0;
            this.f69512b = c21407p;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            C21388F0 c21388f0 = this.f69511a;
            synchronized (c21388f0.f69478c) {
                try {
                    c21388f0.f69480e = true;
                    C0212c<C20977O0<InterfaceInputConnectionC0988w>> c0212c = c21388f0.f69479d;
                    C20977O0<InterfaceInputConnectionC0988w>[] c20977o0Arr = c0212c.f732a;
                    int i10 = c0212c.f734c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        InterfaceInputConnectionC0988w interfaceInputConnectionC0988w = c20977o0Arr[i11].get();
                        if (interfaceInputConnectionC0988w != null) {
                            interfaceInputConnectionC0988w.mo1708a();
                        }
                    }
                    c21388f0.f69479d.m408o();
                    Unit unit = Unit.f64582a;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            C0954N c0954n = this.f69512b.f69514b;
            c0954n.f3079b.set(null);
            c0954n.f3078a.mo1650c();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21405O(C21407P c21407p, Continuation<? super C21405O> continuation) {
        super(2, continuation);
        this.f69510c = c21407p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21405O c21405o = new C21405O(this.f69510c, continuation);
        c21405o.f69509b = obj;
        return c21405o;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C21388F0 c21388f0, Continuation<?> continuation) {
        return ((C21405O) create(c21388f0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69508a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21388F0 c21388f0 = (C21388F0) this.f69509b;
            this.f69509b = c21388f0;
            C21407P c21407p = this.f69510c;
            this.f69508a = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
            c4111l.m6245s();
            C0954N c0954n = c21407p.f69514b;
            InterfaceC0945E interfaceC0945E = c0954n.f3078a;
            interfaceC0945E.mo1648a();
            c0954n.f3079b.set(new C0963X(c0954n, interfaceC0945E));
            c4111l.m6247u(new a(c21388f0, c21407p));
            if (c4111l.m6244r() == enumC18475a) {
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
