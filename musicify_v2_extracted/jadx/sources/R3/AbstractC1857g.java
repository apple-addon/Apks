package R3;

import J3.R0;
import J4.X0;
import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: R3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1857g<T> extends AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap<T, b<T>> f16746h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f16747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F3.C f16748j;

    /* JADX INFO: renamed from: R3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements z, androidx.media3.exoplayer.drm.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f16749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public z.a f16750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.media3.exoplayer.drm.j.a f16751c;

        public a(T t9) {
            this.f16750b = new z.a(AbstractC1857g.this.f16703c.f16844c, 0, null);
            this.f16751c = new androidx.media3.exoplayer.drm.j.a(AbstractC1857g.this.f16704d.f31943c, 0, null);
            this.f16749a = t9;
        }

        public final boolean D(int i10, InterfaceC1871v.b bVar) {
            InterfaceC1871v.b bVarU;
            T t9 = this.f16749a;
            AbstractC1857g abstractC1857g = AbstractC1857g.this;
            if (bVar != null) {
                bVarU = abstractC1857g.u(t9, bVar);
                if (bVarU == null) {
                    return false;
                }
            } else {
                bVarU = null;
            }
            int iW = abstractC1857g.w(t9, i10);
            z.a aVar = this.f16750b;
            if (aVar.f16842a != iW || !Objects.equals(aVar.f16843b, bVarU)) {
                this.f16750b = new z.a(abstractC1857g.f16703c.f16844c, iW, bVarU);
            }
            androidx.media3.exoplayer.drm.j.a aVar2 = this.f16751c;
            if (aVar2.f31941a == iW && Objects.equals(aVar2.f31942b, bVarU)) {
                return true;
            }
            this.f16751c = new androidx.media3.exoplayer.drm.j.a(abstractC1857g.f16704d.f31943c, iW, bVarU);
            return true;
        }

        public final C1869t E(C1869t c1869t, InterfaceC1871v.b bVar) {
            AbstractC1857g abstractC1857g = AbstractC1857g.this;
            T t9 = this.f16749a;
            long j10 = c1869t.f16823f;
            long jV = abstractC1857g.v(t9, j10);
            long j11 = c1869t.f16824g;
            long jV2 = abstractC1857g.v(t9, j11);
            if (jV == j10 && jV2 == j11) {
                return c1869t;
            }
            return new C1869t(c1869t.f16818a, c1869t.f16819b, c1869t.f16820c, c1869t.f16821d, c1869t.f16822e, jV, jV2);
        }

        @Override // R3.z
        public final void i(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t) {
            if (D(i10, bVar)) {
                z.a aVar = this.f16750b;
                C1869t c1869tE = E(c1869t, bVar);
                aVar.getClass();
                aVar.a(new Od.l(aVar, c1867q, c1869tE));
            }
        }

        @Override // R3.z
        public final void j(int i10, InterfaceC1871v.b bVar, C1869t c1869t) {
            if (D(i10, bVar)) {
                z.a aVar = this.f16750b;
                C1869t c1869tE = E(c1869t, bVar);
                InterfaceC1871v.b bVar2 = aVar.f16843b;
                bVar2.getClass();
                aVar.a(new y(aVar, bVar2, c1869tE));
            }
        }

        @Override // R3.z
        public final void l(int i10, InterfaceC1871v.b bVar, C1869t c1869t) {
            if (D(i10, bVar)) {
                z.a aVar = this.f16750b;
                C1869t c1869tE = E(c1869t, bVar);
                aVar.getClass();
                aVar.a(new X0(aVar, 1, c1869tE));
            }
        }

        @Override // R3.z
        public final void m(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t) {
            if (D(i10, bVar)) {
                z.a aVar = this.f16750b;
                C1869t c1869tE = E(c1869t, bVar);
                aVar.getClass();
                aVar.a(new Od.k(aVar, c1867q, c1869tE, 1));
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysLoaded(int i10, InterfaceC1871v.b bVar, androidx.media3.exoplayer.drm.v vVar) {
            if (D(i10, bVar)) {
                this.f16751c.a(vVar);
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmKeysRestored(int i10, InterfaceC1871v.b bVar) {
            if (D(i10, bVar)) {
                this.f16751c.b();
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionAcquired(int i10, InterfaceC1871v.b bVar, int i11) {
            if (D(i10, bVar)) {
                this.f16751c.c(i11);
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionManagerError(int i10, InterfaceC1871v.b bVar, Exception exc) {
            if (D(i10, bVar)) {
                this.f16751c.d(exc);
            }
        }

        @Override // androidx.media3.exoplayer.drm.j
        public final void onDrmSessionReleased(int i10, InterfaceC1871v.b bVar) {
            if (D(i10, bVar)) {
                this.f16751c.e();
            }
        }

        @Override // R3.z
        public final void u(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, IOException iOException, boolean z10) {
            if (D(i10, bVar)) {
                z.a aVar = this.f16750b;
                C1869t c1869tE = E(c1869t, bVar);
                aVar.getClass();
                aVar.a(new x(aVar, c1867q, c1869tE, iOException, z10));
            }
        }

        @Override // R3.z
        public final void y(int i10, InterfaceC1871v.b bVar, C1867q c1867q, C1869t c1869t, int i11) {
            if (D(i10, bVar)) {
                z.a aVar = this.f16750b;
                C1869t c1869tE = E(c1869t, bVar);
                aVar.getClass();
                aVar.a(new w(aVar, c1867q, c1869tE, i11));
            }
        }
    }

    /* JADX INFO: renamed from: R3.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1871v f16753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1856f f16754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC1857g<T>.a f16755c;

        public b(InterfaceC1871v interfaceC1871v, C1856f c1856f, a aVar) {
            this.f16753a = interfaceC1871v;
            this.f16754b = c1856f;
            this.f16755c = aVar;
        }
    }

    @Override // R3.InterfaceC1871v
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<b<T>> it = this.f16746h.values().iterator();
        while (it.hasNext()) {
            it.next().f16753a.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // R3.AbstractC1851a
    public final void p() {
        for (b<T> bVar : this.f16746h.values()) {
            bVar.f16753a.m(bVar.f16754b);
        }
    }

    @Override // R3.AbstractC1851a
    public final void q() {
        for (b<T> bVar : this.f16746h.values()) {
            bVar.f16753a.a(bVar.f16754b);
        }
    }

    @Override // R3.AbstractC1851a
    public void t() {
        HashMap<T, b<T>> map = this.f16746h;
        for (b<T> bVar : map.values()) {
            bVar.f16753a.d(bVar.f16754b);
            AbstractC1857g<T>.a aVar = bVar.f16755c;
            InterfaceC1871v interfaceC1871v = bVar.f16753a;
            interfaceC1871v.n(aVar);
            interfaceC1871v.f(aVar);
        }
        map.clear();
    }

    public abstract InterfaceC1871v.b u(T t9, InterfaceC1871v.b bVar);

    public abstract void x(Object obj, AbstractC1851a abstractC1851a, p509z3.M m10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [R3.f, R3.v$c] */
    public final void y(final T t9, InterfaceC1871v interfaceC1871v) {
        HashMap<T, b<T>> map = this.f16746h;
        F3.m.n(!map.containsKey(t9));
        ?? r10 = new InterfaceC1871v.c() { // from class: R3.f
            @Override // R3.InterfaceC1871v.c
            public final void a(AbstractC1851a abstractC1851a, p509z3.M m10) {
                this.f16744a.x(t9, abstractC1851a, m10);
            }
        };
        a aVar = new a(t9);
        map.put(t9, new b<>(interfaceC1871v, r10, aVar));
        Handler handler = this.f16747i;
        handler.getClass();
        interfaceC1871v.o(handler, aVar);
        Handler handler2 = this.f16747i;
        handler2.getClass();
        interfaceC1871v.e(handler2, aVar);
        F3.C c10 = this.f16748j;
        R0 r11 = this.f16707g;
        r11.getClass();
        interfaceC1871v.c(r10, c10, r11);
        if (this.f16702b.isEmpty()) {
            interfaceC1871v.m(r10);
        }
    }

    public long v(Object obj, long j10) {
        return j10;
    }

    public int w(T t9, int i10) {
        return i10;
    }
}
