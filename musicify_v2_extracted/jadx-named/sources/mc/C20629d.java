package mc;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import ni.C20883a;
import p149Gj.C1708A;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p389Sb.C6166w1;
import p520Z2.C8124i;
import p520Z2.C8128j0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: mc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$refreshDataSource$job$1", m24904f = "BaseConfigurableWidgetRepository.kt", m24905l = {138, 142, 144}, m24906m = "invokeSuspend")
public final class C20629d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public String f67003a;

    /* JADX INFO: renamed from: b */
    public int f67004b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f67005c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC20633h f67006d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6166w1 f67007e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20629d(int i10, AbstractC20633h abstractC20633h, C6166w1 c6166w1, Continuation continuation) {
        super(2, continuation);
        this.f67005c = i10;
        this.f67006d = abstractC20633h;
        this.f67007e = c6166w1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20629d(this.f67005c, this.f67006d, this.f67007e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20629d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        if (r7.m27197i(r6, r1, (com.apple.android.music.mediaapi.models.MediaEntity) r9, r8) == r0) goto L35;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f67004b;
        C6166w1 c6166w1 = this.f67007e;
        int i11 = this.f67005c;
        AbstractC20633h abstractC20633h = this.f67006d;
        try {
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                    C8124i c8124iM10650c = new C8128j0(contextM15193a).m10650c(i11);
                    this.f67004b = 1;
                    obj = C20883a.m27450g(contextM15193a, c8124iM10650c, this);
                    if (obj == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    str = this.f67003a;
                    C8541r.m11034b(obj);
                    this.f67003a = null;
                    this.f67004b = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                c6166w1.invoke();
                return Unit.f64582a;
                String strMo27196h = (String) ((AbstractC4310e) obj).mo6534c(abstractC20633h.mo27193d());
                if (strMo27196h == null || C1708A.m2860Q(strMo27196h)) {
                    strMo27196h = abstractC20633h.mo27196h(i11);
                }
                str = strMo27196h;
                this.f67003a = str;
                this.f67004b = 2;
                obj = abstractC20633h.mo27195f(str, this);
                if (obj != enumC18475a) {
                    this.f67003a = null;
                    this.f67004b = 3;
                }
                return enumC18475a;
            } catch (Exception e10) {
                if (e10 instanceof CancellationException) {
                    throw e10;
                }
                abstractC20633h.getClass();
            }
        } catch (Throwable th2) {
            c6166w1.invoke();
            throw th2;
        }
    }
}
