package p712ja;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4311f;
import p355Qj.C4902z;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: ja.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$init$1", m24904f = "SubscriptionPreferencesManager.kt", m24905l = {C13449BR.imageUrls}, m24906m = "invokeSuspend")
public final class C19427d1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62365a;

    /* JADX INFO: renamed from: ja.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$init$1$1", m24904f = "SubscriptionPreferencesManager.kt", m24905l = {C13449BR.imageUrl}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super AbstractC4310e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62366a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f62367b;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super AbstractC4310e> interfaceC4866h, Throwable th2, Continuation<? super Unit> continuation) {
            a aVar = new a(3, continuation);
            aVar.f62367b = interfaceC4866h;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62366a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f62367b;
                C4306a c4306aM6541a = C4311f.m6541a();
                this.f62366a = 1;
                if (interfaceC4866h.emit(c4306aM6541a, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: ja.d1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public static final b<T> f62368a = new b<>();

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            C19418a1.f62235H.setValue((AbstractC4310e) obj);
            Unit unit = Unit.f64582a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return unit;
        }
    }

    public C19427d1() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19427d1(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19427d1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62365a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19418a1.f62237a.getClass();
            C4902z c4902z = new C4902z(C19418a1.m25769j().f61991a.getData(), new a(3, null));
            InterfaceC4866h<? super Object> interfaceC4866h = b.f62368a;
            this.f62365a = 1;
            if (c4902z.collect(interfaceC4866h, this) == enumC18475a) {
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
