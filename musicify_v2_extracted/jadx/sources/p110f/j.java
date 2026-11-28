package p110f;

import kotlin.Unit;
import p152h.c;
import p152h.h;
import p215k2.d;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<I, O> extends c<I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<I> f57464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC7000t0 f57465b;

    public j(a aVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f57464a = aVar;
        this.f57465b = interfaceC7000t0;
    }

    @Override // p152h.c
    public final void a(Object obj, d.a aVar) {
        Unit unit;
        h hVar = this.f57464a.f57439a;
        if (hVar != null) {
            hVar.a(obj, aVar);
            unit = Unit.f62964a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
