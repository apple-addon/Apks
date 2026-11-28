package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p215K2.InterfaceC3125i;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4315j;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AppStatePreferencesManager$nextNotificationId$1", m24904f = "AppStatePreferencesManager.kt", m24905l = {1367}, m24906m = "invokeSuspend")
public final class C19442j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: a */
    public C19962D f62445a;

    /* JADX INFO: renamed from: b */
    public int f62446b;

    /* JADX INFO: renamed from: ja.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.AppStatePreferencesManager$nextNotificationId$1$1", m24904f = "AppStatePreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62447a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19962D f62448b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19962D c19962d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62448b = c19962d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f62448b, continuation);
            aVar.f62447a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((a) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f62447a;
            AbstractC4310e.a<Integer> aVar = C19422c.f62291G;
            Integer num = (Integer) c4306a.mo6534c(aVar);
            int iIntValue = (num != null ? num.intValue() : 0) + 1;
            this.f62448b.f64585a = iIntValue;
            c4306a.m6537h(aVar, new Integer(iIntValue));
            return Unit.f64582a;
        }
    }

    public C19442j() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19442j(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
        return ((C19442j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C19962D c19962d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62446b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19962D c19962d2 = new C19962D();
            c19962d2.f64585a = 1;
            C19422c.f62311a.getClass();
            InterfaceC3125i<AbstractC4310e> interfaceC3125i = C19422c.m25780f().f61991a;
            a aVar = new a(c19962d2, null);
            this.f62445a = c19962d2;
            this.f62446b = 1;
            if (C4315j.m6551f(interfaceC3125i, aVar, this) == enumC18475a) {
                return enumC18475a;
            }
            c19962d = c19962d2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19962d = this.f62445a;
            C8541r.m11034b(obj);
        }
        return new Integer(c19962d.f64585a);
    }
}
