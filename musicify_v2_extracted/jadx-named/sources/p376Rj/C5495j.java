package p376Rj;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.EnumC4675a;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Rj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5495j<T> extends AbstractC5494i<T, T> {
    public C5495j(InterfaceC4864g interfaceC4864g, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a, int i11) {
        super((i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? EnumC4675a.SUSPEND : enumC4675a, interfaceC4864g, (i11 & 2) != 0 ? C18311f.f58862a : interfaceC18310e);
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: g */
    public final AbstractC5492g<T> mo7100g(InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return new C5495j(i10, enumC4675a, this.f18721d, interfaceC18310e);
    }

    @Override // p376Rj.AbstractC5492g
    /* JADX INFO: renamed from: i */
    public final InterfaceC4864g<T> mo7102i() {
        return (InterfaceC4864g<T>) this.f18721d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p376Rj.AbstractC5494i
    /* JADX INFO: renamed from: k */
    public final Object mo8117k(InterfaceC4866h<? super T> interfaceC4866h, Continuation<? super Unit> continuation) {
        Object objCollect = this.f18721d.collect((InterfaceC4866h<? super S>) interfaceC4866h, continuation);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }
}
