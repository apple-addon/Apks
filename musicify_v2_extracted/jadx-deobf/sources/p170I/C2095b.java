package p170I;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1727r;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;

/* JADX INFO: renamed from: I.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.animation.core.Animatable$runAnimation$2", m24904f = "Animatable.kt", m24905l = {C13449BR.numOfItems}, m24906m = "invokeSuspend", m24907v = 1)
public final class C2095b extends AbstractC18781i implements InterfaceC21233l<Continuation<? super C2119j<Object, AbstractC2146s>>, Object> {

    /* JADX INFO: renamed from: a */
    public C2131n f6769a;

    /* JADX INFO: renamed from: b */
    public C19960B f6770b;

    /* JADX INFO: renamed from: c */
    public int f6771c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2098c<Object, AbstractC2146s> f6772d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f6773e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2159w0 f6774f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f6775g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21233l<C2098c<Object, AbstractC2146s>, Unit> f6776h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2095b(C2098c c2098c, Object obj, C2159w0 c2159w0, long j10, InterfaceC21233l interfaceC21233l, Continuation continuation) {
        super(1, continuation);
        this.f6772d = c2098c;
        this.f6773e = obj;
        this.f6774f = c2159w0;
        this.f6775g = j10;
        this.f6776h = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C2095b(this.f6772d, this.f6773e, this.f6774f, this.f6775g, this.f6776h, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super C2119j<Object, AbstractC2146s>> continuation) {
        return ((C2095b) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C2131n c2131n;
        C19960B c19960b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f6771c;
        final C2098c<Object, AbstractC2146s> c2098c = this.f6772d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c2098c.f6782c.f6869c = (V) c2098c.f6780a.mo3465a().invoke(this.f6773e);
                C2159w0 c2159w0 = this.f6774f;
                c2098c.f6784e.setValue(c2159w0.f6985c);
                c2098c.f6783d.setValue(Boolean.TRUE);
                C2131n<Object, V> c2131n2 = c2098c.f6782c;
                final C2131n c2131n3 = new C2131n(c2131n2.f6867a, c2131n2.f6868b.getValue(), C1727r.m2955e(c2131n2.f6869c), c2131n2.f6870d, Long.MIN_VALUE, c2131n2.f6872f);
                final C19960B c19960b2 = new C19960B();
                long j10 = this.f6775g;
                final InterfaceC21233l<C2098c<Object, AbstractC2146s>, Unit> interfaceC21233l = this.f6776h;
                InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: I.a
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        C2122k c2122k = (C2122k) obj2;
                        C2098c c2098c2 = c2098c;
                        C2156v0.m3539i(c2122k, c2098c2.f6782c);
                        C25512C0 c25512c0 = c2122k.f6849e;
                        Object objM3478a = C2098c.m3478a(c2098c2, c25512c0.getValue());
                        boolean zM26521c = C19981l.m26521c(objM3478a, c25512c0.getValue());
                        InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                        if (!zM26521c) {
                            c2098c2.f6782c.f6868b.setValue(objM3478a);
                            c2131n3.f6868b.setValue(objM3478a);
                            if (interfaceC21233l3 != null) {
                                interfaceC21233l3.invoke(c2098c2);
                            }
                            c2122k.m3498a();
                            c19960b2.f64583a = true;
                        } else if (interfaceC21233l3 != null) {
                            interfaceC21233l3.invoke(c2098c2);
                        }
                        return Unit.f64582a;
                    }
                };
                this.f6769a = c2131n3;
                this.f6770b = c19960b2;
                this.f6771c = 1;
                if (C2156v0.m3532b(c2131n3, c2159w0, j10, interfaceC21233l2, this) == enumC18475a) {
                    return enumC18475a;
                }
                c2131n = c2131n3;
                c19960b = c19960b2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19960b = this.f6770b;
                c2131n = this.f6769a;
                C8541r.m11034b(obj);
            }
            EnumC2116i enumC2116i = c19960b.f64583a ? EnumC2116i.BoundReached : EnumC2116i.Finished;
            C2098c.m3479b(c2098c);
            return new C2119j(c2131n, enumC2116i);
        } catch (CancellationException e10) {
            C2098c.m3479b(c2098c);
            throw e10;
        }
    }
}
