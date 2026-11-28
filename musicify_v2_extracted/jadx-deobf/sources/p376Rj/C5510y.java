package p376Rj;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.InterfaceC4694t;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: Rj.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5510y<T> implements InterfaceC4866h<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4694t f18784a;

    public C5510y(InterfaceC4694t interfaceC4694t) {
        this.f18784a = interfaceC4694t;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objMo6942I = this.f18784a.mo6942I(t9, continuation);
        return objMo6942I == EnumC18475a.COROUTINE_SUSPENDED ? objMo6942I : Unit.f64582a;
    }
}
