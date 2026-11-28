package Nj;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1721r0 extends ei.e.a {

    /* JADX INFO: renamed from: Nj.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<InterfaceC1721r0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f13653a = new a();
    }

    InterfaceC1688a0 G(p308oi.l<? super Throwable, Unit> lVar);

    Object L(Continuation<? super Unit> continuation);

    InterfaceC1688a0 S(boolean z10, boolean z11, C1729v0 c1729v0);

    void a(CancellationException cancellationException);

    boolean e0();

    CancellationException i();

    boolean isActive();

    InterfaceC1717p p(C1733x0 c1733x0);

    boolean start();

    boolean z();
}
