package p137g5;

import Dg.a;
import androidx.room.G;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import p308oi.p;
import p316p5.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p116f5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f58610a;

    public b(a aVar) {
        this.f58610a = aVar;
    }

    @Override // p116f5.b
    public final <R> Object F0(boolean z10, p<? super G, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        c cVar = (c) this.f58610a.f2865a;
        cVar.getDatabaseName();
        return pVar.invoke(new c(new a(cVar.getWritableDatabase())), continuation);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        ((c) this.f58610a.f2865a).close();
    }
}
