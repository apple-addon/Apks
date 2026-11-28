package Z5;

import wk.C;
import wk.InterfaceC6718h;
import wk.v;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f28178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.l f28179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a6.a.b f28181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C f28183f;

    public o(z zVar, wk.l lVar, String str, a6.a.b bVar) {
        this.f28178a = zVar;
        this.f28179b = lVar;
        this.f28180c = str;
        this.f28181d = bVar;
    }

    @Override // Z5.p
    public final p.a a() {
        return null;
    }

    @Override // Z5.p
    public final synchronized InterfaceC6718h b() {
        if (this.f28182e) {
            throw new IllegalStateException("closed");
        }
        C c10 = this.f28183f;
        if (c10 != null) {
            return c10;
        }
        C cB = v.b(this.f28179b.i(this.f28178a));
        this.f28183f = cB;
        return cB;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f28182e = true;
            C c10 = this.f28183f;
            if (c10 != null) {
                p276n6.g.a(c10);
            }
            a6.a.b bVar = this.f28181d;
            if (bVar != null) {
                p276n6.g.a(bVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
