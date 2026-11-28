package Pj;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface v<E> {
    Yj.c A();

    Object B();

    Object F(Continuation<? super E> continuation);

    void a(CancellationException cancellationException);

    j<E> iterator();

    Object s(Rj.n.a aVar);

    Yj.c y();
}
