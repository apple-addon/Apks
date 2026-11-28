package p276N2;

import ai.C8541r;
import bi.C10077p;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", m24904f = "SharedPreferencesMigration.android.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C3812i extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f12829a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Set<String> f12830b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3812i(Set<String> set, Continuation<? super C3812i> continuation) {
        super(2, continuation);
        this.f12830b = set;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3812i c3812i = new C3812i(this.f12830b, continuation);
        c3812i.f12829a = obj;
        return c3812i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super Boolean> continuation) {
        return ((C3812i) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Set<AbstractC4310e.a<?>> setKeySet = ((AbstractC4310e) this.f12829a).mo6532a().keySet();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC4310e.a) it.next()).f14605a);
        }
        LinkedHashSet linkedHashSet = C3813j.f12831a;
        boolean z10 = true;
        Set<String> set = this.f12830b;
        if (set != linkedHashSet) {
            Set<String> set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z10 = false;
            } else {
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (!arrayList.contains((String) it2.next())) {
                    }
                }
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
