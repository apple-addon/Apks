package p355Qj;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;

/* JADX INFO: renamed from: Qj.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4828D implements InterfaceC4864g<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4864g f16142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f16143b;

    public C4828D(InterfaceC4864g interfaceC4864g, int i10) {
        this.f16142a = interfaceC4864g;
        this.f16143b = i10;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h<? super Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        Object objCollect = this.f16142a.collect(new C4830E(new C19962D(), this.f16143b, interfaceC4866h), continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
