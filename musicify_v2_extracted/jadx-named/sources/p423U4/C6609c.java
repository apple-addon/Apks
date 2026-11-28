package p423U4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p402T4.C6333n;

/* JADX INFO: renamed from: U4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6609c<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6611e<T> f22343a;

    public C6609c(C6611e<T> c6611e) {
        this.f22343a = c6611e;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        this.f22343a.f22351e.setValue((C6333n) obj);
        return Unit.f64582a;
    }
}
