package p402T4;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p712ja.C19414Z;

/* JADX INFO: renamed from: T4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6319g implements InterfaceC4864g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21252a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4864g f21253b;

    public /* synthetic */ C6319g(InterfaceC4864g interfaceC4864g, int i10) {
        this.f21252a = i10;
        this.f21253b = interfaceC4864g;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h interfaceC4866h, Continuation continuation) throws Throwable {
        switch (this.f21252a) {
            case 0:
                Object objCollect = ((C4877m0) this.f21253b).collect(new C6317f(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            default:
                Object objCollect2 = this.f21253b.collect(new C19414Z(interfaceC4866h), continuation);
                return objCollect2 == EnumC18475a.COROUTINE_SUSPENDED ? objCollect2 : Unit.f64582a;
        }
    }
}
