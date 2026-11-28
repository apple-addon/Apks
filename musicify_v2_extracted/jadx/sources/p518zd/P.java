package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import p303od.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends T<AtomicLong> {
    public P() {
        super(AtomicLong.class);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.v(((AtomicLong) obj).get());
    }
}
