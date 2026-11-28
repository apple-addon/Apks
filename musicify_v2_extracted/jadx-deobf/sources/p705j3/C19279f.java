package p705j3;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.C25574d;
import p984z0.C25577e;

/* JADX INFO: renamed from: j3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.InteractiveFrameClock$onNewAwaiters$2", m24904f = "InteractiveFrameClock.kt", m24905l = {114, C13449BR.downloaded}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19279f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61628a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19963E f61629b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19963E f61630c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19281h f61631d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f61632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19279f(C19963E c19963e, C19963E c19963e2, C19281h c19281h, long j10, Continuation<? super C19279f> continuation) {
        super(2, continuation);
        this.f61629b = c19963e;
        this.f61630c = c19963e2;
        this.f61631d = c19281h;
        this.f61632e = j10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19279f(this.f61629b, this.f61630c, this.f61631d, this.f61632e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19279f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (p731k8.C19754V.m26293f(r9) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (p292Nj.C4075S.m6178b((r7 - r5) / 1000000, r9) == r0) goto L25;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61628a;
        C19281h c19281h = this.f61631d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            long j10 = this.f61629b.f64586a;
            long j11 = this.f61630c.f64586a;
            if (j10 >= j11) {
                this.f61628a = 1;
            } else {
                this.f61628a = 2;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
            long j12 = this.f61632e;
            C25577e c25577e = c19281h.f61641f;
            c25577e.getClass();
            c25577e.f87919b.m3059b(new C25574d(j12));
            synchronized (c19281h.f61642g) {
                c19281h.f61644j = j12;
                Unit unit = Unit.f64582a;
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            long jLongValue = ((Number) c19281h.f61640e.invoke()).longValue();
            C25577e c25577e2 = c19281h.f61641f;
            c25577e2.getClass();
            c25577e2.f87919b.m3059b(new C25574d(jLongValue));
            synchronized (c19281h.f61642g) {
                c19281h.f61644j = jLongValue;
                Unit unit2 = Unit.f64582a;
            }
        }
        return Unit.f64582a;
    }
}
