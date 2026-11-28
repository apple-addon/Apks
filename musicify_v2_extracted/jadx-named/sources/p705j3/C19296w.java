package p705j3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.C25505A;
import p984z0.C25554U0;

/* JADX INFO: renamed from: j3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionWorkerKt$runSession$3", m24904f = "SessionWorker.kt", m24905l = {C13449BR.inviter_email_id, C13449BR.isAddMusicMode}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19296w extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Throwable f61695a;

    /* JADX INFO: renamed from: b */
    public int f61696b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25505A f61697c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC19283j f61698d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f61699e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C25554U0 f61700f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC19269G f61701g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19296w(C25505A c25505a, AbstractC19283j abstractC19283j, Context context, C25554U0 c25554u0, InterfaceC19269G interfaceC19269G, Continuation continuation) {
        super(2, continuation);
        this.f61697c = c25505a;
        this.f61698d = abstractC19283j;
        this.f61699e = context;
        this.f61700f = c25554u0;
        this.f61701g = interfaceC19269G;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19296w(this.f61697c, this.f61698d, this.f61699e, this.f61700f, this.f61701g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19296w) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r6 == r0) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        ?? r10;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61696b;
        Context context = this.f61699e;
        AbstractC19283j abstractC19283j = this.f61698d;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f61697c.mo11528c(abstractC19283j.mo10665f(context));
                C25554U0 c25554u0 = this.f61700f;
                this.f61696b = 1;
                Object objM31727P = c25554u0.m31727P(this);
                this = objM31727P;
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.f61695a;
                    C8541r.m11034b(obj);
                    this = this;
                    C4054H.m6144c(r10.f61701g, "Error in recomposition coroutine", th2);
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                this = this;
            }
        } catch (CancellationException unused) {
        } catch (Throwable th3) {
            this.f61695a = th3;
            this.f61696b = 2;
            abstractC19283j.f61654c.set(true);
            Unit unitMo10662c = abstractC19283j.mo10662c(context, th3);
            if (unitMo10662c != EnumC18475a.COROUTINE_SUSPENDED) {
                unitMo10662c = Unit.f64582a;
            }
            if (unitMo10662c != enumC18475a) {
                th2 = th3;
                r10 = this;
            }
            return enumC18475a;
        }
        return Unit.f64582a;
    }
}
