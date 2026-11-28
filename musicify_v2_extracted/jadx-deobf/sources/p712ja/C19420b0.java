package p712ja;

import ai.C8541r;
import android.util.Pair;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LibraryPreferencesManager$cachedUserSelectedSectionsPosition$1$initial$1", m24904f = "LibraryPreferencesManager.kt", m24905l = {653}, m24906m = "invokeSuspend")
public final class C19420b0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends Pair<Integer, Boolean>>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62282a;

    public C19420b0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19420b0(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends Pair<Integer, Boolean>>> continuation) {
        return ((C19420b0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62282a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19412Y c19412y = C19412Y.f62180a;
        this.f62282a = 1;
        Object objM25734a = C19412Y.m25734a(c19412y, this);
        return objM25734a == enumC18475a ? enumC18475a : objM25734a;
    }
}
