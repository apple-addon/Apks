package p984z0;

import ai.C8541r;
import kotlin.Unit;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C25574d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f87913a;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C4111l c4111l;
        Object objM11033a;
        long j10 = this.f87913a;
        C25577e.a aVar = (C25577e.a) obj;
        InterfaceC21233l<? super Long, ? extends R> interfaceC21233l = aVar.f87921b;
        if (interfaceC21233l != 0 && (c4111l = aVar.f87920a) != null) {
            try {
                objM11033a = interfaceC21233l.invoke(Long.valueOf(j10));
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            c4111l.resumeWith(objM11033a);
        }
        return Unit.f64582a;
    }
}
