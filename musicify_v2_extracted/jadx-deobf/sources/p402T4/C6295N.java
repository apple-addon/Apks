package p402T4;

import androidx.paging.C9286H;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6295N<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9286H<Object, Object> f21136a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC6285D f21137b;

    public C6295N(C9286H<Object, Object> c9286h, EnumC6285D enumC6285D) {
        this.f21136a = c9286h;
        this.f21137b = enumC6285D;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        Object objM13129b = C9286H.m13129b(this.f21136a, this.f21137b, (C6355y) obj, continuation);
        return objM13129b == EnumC18475a.COROUTINE_SUSPENDED ? objM13129b : Unit.f64582a;
    }
}
