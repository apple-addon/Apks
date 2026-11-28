package lk;

import java.io.IOException;
import kotlin.Unit;
import wk.I;
import wk.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f64600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f64601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d.b f64602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(I i10, d dVar, d.b bVar) {
        super(i10);
        this.f64601c = dVar;
        this.f64602d = bVar;
    }

    @Override // wk.n, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.f64600b) {
            return;
        }
        this.f64600b = true;
        d dVar = this.f64601c;
        d.b bVar = this.f64602d;
        synchronized (dVar) {
            try {
                int i10 = bVar.f64593h - 1;
                bVar.f64593h = i10;
                if (i10 == 0 && bVar.f64591f) {
                    dVar.o(bVar);
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
