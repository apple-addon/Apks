package p355Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p376Rj.C5486a;

/* JADX INFO: renamed from: Qj.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4842P implements InterfaceC4866h<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F f16210a;

    public C4842P(C19964F c19964f) {
        this.f16210a = c19964f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
        this.f16210a.f64587a = obj;
        throw new C5486a(this);
    }
}
