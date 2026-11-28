package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends T<AtomicInteger> {
    public O() {
        super(AtomicInteger.class);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.u(((AtomicInteger) obj).get());
    }
}
