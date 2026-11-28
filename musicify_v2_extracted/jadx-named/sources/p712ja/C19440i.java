package p712ja;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AppStatePreferencesManager$getInstallerRefStateBlocking$1", m24904f = "AppStatePreferencesManager.kt", m24905l = {633}, m24906m = "invokeSuspend")
public final class C19440i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C19422c.b>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62416a;

    public C19440i() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19440i(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C19422c.b> continuation) {
        return ((C19440i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62416a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19422c.f62311a.getClass();
            InterfaceC4864g<AbstractC4310e> data = C19422c.m25780f().f61991a.getData();
            this.f62416a = 1;
            obj = C12947Q0.m16692v(data, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        AbstractC4310e abstractC4310e = (AbstractC4310e) obj;
        Boolean bool = (Boolean) abstractC4310e.mo6534c(C19422c.f62333o);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = (Boolean) abstractC4310e.mo6534c(C19422c.f62332n);
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Boolean bool3 = (Boolean) abstractC4310e.mo6534c(C19422c.f62331m);
        return new C19422c.b(zBooleanValue, zBooleanValue2, bool3 != null ? bool3.booleanValue() : false);
    }
}
