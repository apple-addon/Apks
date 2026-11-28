package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9345x;
import androidx.paging.C9318g;
import bi.C10080s;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PagedList$dispatchStateChangeAsync$1", m24904f = "PagedList.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C6303W extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9318g f21175a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC6285D f21176b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9345x f21177c;

    /* JADX INFO: renamed from: T4.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<WeakReference<InterfaceC21237p<? super EnumC6285D, ? super AbstractC9345x, ? extends Unit>>, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f21178a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(WeakReference<InterfaceC21237p<? super EnumC6285D, ? super AbstractC9345x, ? extends Unit>> weakReference) {
            WeakReference<InterfaceC21237p<? super EnumC6285D, ? super AbstractC9345x, ? extends Unit>> it = weakReference;
            C19981l.m26525g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6303W(C9318g c9318g, EnumC6285D enumC6285D, AbstractC9345x abstractC9345x, Continuation continuation) {
        super(2, continuation);
        this.f21175a = c9318g;
        this.f21176b = enumC6285D;
        this.f21177c = abstractC9345x;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6303W(this.f21175a, this.f21176b, this.f21177c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6303W) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        ArrayList arrayList = this.f21175a.f33109j;
        C10080s.m14407K(arrayList, a.f21178a);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) ((WeakReference) it.next()).get();
            if (interfaceC21237p != null) {
                interfaceC21237p.invoke(this.f21176b, this.f21177c);
            }
        }
        return Unit.f64582a;
    }
}
