package p712ja;

import ai.C8541r;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManagerBridge$readBlockingSafely$1", m24904f = "PreferencesManagerBridge.kt", m24905l = {93}, m24906m = "invokeSuspend")
public final class C19380H0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62046a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC4310e.a<?> f62047b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f62048c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f62049d;

    /* JADX INFO: renamed from: ja.H0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PreferencesManagerBridge$readBlockingSafely$1$1", m24904f = "PreferencesManagerBridge.kt", m24905l = {94}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62050a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC18781i f62051b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super Continuation<Object>, ? extends Object> interfaceC21233l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62051b = (AbstractC18781i) interfaceC21233l;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [gi.i, oi.l] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62051b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.l] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62050a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            this.f62050a = 1;
            Object objInvoke = this.f62051b.invoke(this);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C19380H0(AbstractC4310e.a<?> aVar, Object obj, InterfaceC21233l<? super Continuation<Object>, ? extends Object> interfaceC21233l, Continuation<? super C19380H0> continuation) {
        super(2, continuation);
        this.f62047b = aVar;
        this.f62048c = obj;
        this.f62049d = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19380H0(this.f62047b, this.f62048c, this.f62049d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C19380H0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62046a;
        AbstractC4310e.a<?> aVar = this.f62047b;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            a aVar2 = new a(this.f62049d, null);
            this.f62046a = 1;
            Object objM6183b = C4076S0.m6183b(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, aVar2, this);
            return objM6183b == enumC18475a ? enumC18475a : objM6183b;
        } catch (C4073Q0 unused) {
            C19382I0 c19382i0 = C19382I0.f62053a;
            String str = aVar.f14605a;
            return this.f62048c;
        } catch (Exception unused2) {
            C19382I0 c19382i1 = C19382I0.f62053a;
            String str2 = aVar.f14605a;
            return this.f62048c;
        }
    }
}
