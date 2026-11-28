package p402T4;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p334Pj.InterfaceC4697w;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: T4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6331m<T> implements InterfaceC4866h<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4697w<T> f21283a;

    /* JADX WARN: Multi-variable type inference failed */
    public C6331m(InterfaceC4697w<? super T> channel) {
        C19981l.m26525g(channel, "channel");
        this.f21283a = channel;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        Object objMo6942I = this.f21283a.mo6942I(t9, continuation);
        return objMo6942I == EnumC18475a.COROUTINE_SUSPENDED ? objMo6942I : Unit.f64582a;
    }
}
