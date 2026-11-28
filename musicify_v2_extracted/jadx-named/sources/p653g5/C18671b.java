package p653g5;

import androidx.room.InterfaceC9464G;
import java.io.IOException;
import kotlin.coroutines.Continuation;
import p082Dg.C0857a;
import p634f5.InterfaceC18393b;
import p803oi.InterfaceC21237p;
import p812p5.InterfaceC21519c;

/* JADX INFO: renamed from: g5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18671b implements InterfaceC18393b {

    /* JADX INFO: renamed from: a */
    public final C0857a f60165a;

    public C18671b(C0857a c0857a) {
        this.f60165a = c0857a;
    }

    @Override // p634f5.InterfaceC18393b
    /* JADX INFO: renamed from: F0 */
    public final <R> Object mo24556F0(boolean z10, InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super R> continuation) {
        InterfaceC21519c interfaceC21519c = (InterfaceC21519c) this.f60165a.f2867a;
        interfaceC21519c.getDatabaseName();
        return interfaceC21237p.invoke(new C18672c(new C18670a(interfaceC21519c.getWritableDatabase())), continuation);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        ((InterfaceC21519c) this.f60165a.f2867a).close();
    }
}
