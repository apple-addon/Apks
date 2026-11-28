package p163Hd;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.Executor;
import p205Jd.C2865c;
import p307Od.C4482m;
import p535Zh.InterfaceC8343a;
import sa.C23136d;

/* JADX INFO: renamed from: Hd.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1951n implements Closeable {

    /* JADX INFO: renamed from: a */
    public InterfaceC8343a<Executor> f6334a;

    /* JADX INFO: renamed from: b */
    public C2865c f6335b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8343a f6336c;

    /* JADX INFO: renamed from: d */
    public C23136d f6337d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8343a<C4482m> f6338e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8343a<C1962y> f6339f;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6338e.get().close();
    }
}
