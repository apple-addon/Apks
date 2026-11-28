package p292Nj;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Nj.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4124r0 extends InterfaceC18310e.a {

    /* JADX INFO: renamed from: Nj.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18310e.b<InterfaceC4124r0> {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f13827a = new a();
    }

    /* JADX INFO: renamed from: G */
    InterfaceC4090a0 mo6129G(InterfaceC21233l<? super Throwable, Unit> interfaceC21233l);

    /* JADX INFO: renamed from: L */
    Object mo6130L(Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: S */
    InterfaceC4090a0 mo6131S(boolean z10, boolean z11, C4132v0 c4132v0);

    /* JADX INFO: renamed from: a */
    void mo6132a(CancellationException cancellationException);

    /* JADX INFO: renamed from: e0 */
    boolean mo6133e0();

    /* JADX INFO: renamed from: i */
    CancellationException mo6134i();

    boolean isActive();

    /* JADX INFO: renamed from: p */
    InterfaceC4119p mo6135p(C4136x0 c4136x0);

    boolean start();

    /* JADX INFO: renamed from: z */
    boolean mo6136z();
}
