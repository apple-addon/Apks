package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends T<AtomicBoolean> {
    public N() {
        super(AtomicBoolean.class);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.k(((AtomicBoolean) obj).get());
    }
}
