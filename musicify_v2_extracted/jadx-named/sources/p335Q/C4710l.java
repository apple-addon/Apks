package p335Q;

import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.EnumC4675a;
import p355Qj.C4881o0;
import p355Qj.C4885q0;

/* JADX INFO: renamed from: Q.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4710l implements InterfaceC4709k {

    /* JADX INFO: renamed from: a */
    public final C4881o0 f15769a = C4885q0.m7125b(0, 16, EnumC4675a.DROP_OLDEST, 1);

    @Override // p335Q.InterfaceC4709k
    /* JADX INFO: renamed from: a */
    public final boolean mo6985a(InterfaceC4708j interfaceC4708j) {
        return this.f15769a.mo7104a(interfaceC4708j);
    }

    @Override // p335Q.InterfaceC4709k
    /* JADX INFO: renamed from: b */
    public final Object mo6986b(InterfaceC4708j interfaceC4708j, Continuation<? super Unit> continuation) throws Throwable {
        Object objEmit = this.f15769a.emit(interfaceC4708j, continuation);
        return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
    }

    @Override // p335Q.InterfaceC4709k
    /* JADX INFO: renamed from: c */
    public final C4881o0 mo6987c() {
        return this.f15769a;
    }
}
