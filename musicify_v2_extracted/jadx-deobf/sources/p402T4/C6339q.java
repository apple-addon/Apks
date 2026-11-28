package p402T4;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.C4901y0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p712ja.C19447l0;

/* JADX INFO: renamed from: T4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6339q implements InterfaceC4864g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21321a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4864g f21322b;

    public /* synthetic */ C6339q(InterfaceC4864g interfaceC4864g, int i10) {
        this.f21321a = i10;
        this.f21322b = interfaceC4864g;
    }

    @Override // p355Qj.InterfaceC4864g
    public final Object collect(InterfaceC4866h interfaceC4866h, Continuation continuation) throws Throwable {
        switch (this.f21321a) {
            case 0:
                Object objCollect = ((C4901y0) this.f21322b).collect(new C6337p(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            default:
                Object objCollect2 = this.f21322b.collect(new C19447l0(interfaceC4866h), continuation);
                return objCollect2 == EnumC18475a.COROUTINE_SUSPENDED ? objCollect2 : Unit.f64582a;
        }
    }
}
