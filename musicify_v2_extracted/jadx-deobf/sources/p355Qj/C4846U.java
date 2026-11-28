package p355Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p376Rj.C5486a;

/* JADX INFO: renamed from: Qj.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4846U implements InterfaceC4866h<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F f16226a;

    public C4846U(C19964F c19964f) {
        this.f16226a = c19964f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
        this.f16226a.f64587a = obj;
        throw new C5486a(this);
    }
}
