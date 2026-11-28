package p360R3;

import android.os.Handler;
import androidx.media3.exoplayer.drm.C9223v;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p112F3.C1255m;
import p112F3.InterfaceC1241C;
import p195J3.C2478R0;
import p196J4.C2654X0;
import p307Od.C4480k;
import p307Od.C4481l;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: R3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4984g<T> extends AbstractC4978a {

    /* JADX INFO: renamed from: h */
    public final HashMap<T, b<T>> f16958h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public Handler f16959i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1241C f16960j;

    /* JADX INFO: renamed from: R3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC5003z, InterfaceC9211j {

        /* JADX INFO: renamed from: a */
        public final T f16961a;

        /* JADX INFO: renamed from: b */
        public InterfaceC5003z.a f16962b;

        /* JADX INFO: renamed from: c */
        public InterfaceC9211j.a f16963c;

        public a(T t9) {
            this.f16962b = new InterfaceC5003z.a(AbstractC4984g.this.f16913c.f17057c, 0, null);
            this.f16963c = new InterfaceC9211j.a(AbstractC4984g.this.f16914d.f32419c, 0, null);
            this.f16961a = t9;
        }

        /* JADX INFO: renamed from: D */
        public final boolean m7281D(int i10, InterfaceC4999v.b bVar) {
            InterfaceC4999v.b bVarMo7205u;
            T t9 = this.f16961a;
            AbstractC4984g abstractC4984g = AbstractC4984g.this;
            if (bVar != null) {
                bVarMo7205u = abstractC4984g.mo7205u(t9, bVar);
                if (bVarMo7205u == null) {
                    return false;
                }
            } else {
                bVarMo7205u = null;
            }
            int iMo7263w = abstractC4984g.mo7263w(t9, i10);
            InterfaceC5003z.a aVar = this.f16962b;
            if (aVar.f17055a != iMo7263w || !Objects.equals(aVar.f17056b, bVarMo7205u)) {
                this.f16962b = new InterfaceC5003z.a(abstractC4984g.f16913c.f17057c, iMo7263w, bVarMo7205u);
            }
            InterfaceC9211j.a aVar2 = this.f16963c;
            if (aVar2.f32417a == iMo7263w && Objects.equals(aVar2.f32418b, bVarMo7205u)) {
                return true;
            }
            this.f16963c = new InterfaceC9211j.a(abstractC4984g.f16914d.f32419c, iMo7263w, bVarMo7205u);
            return true;
        }

        /* JADX INFO: renamed from: E */
        public final C4997t m7282E(C4997t c4997t, InterfaceC4999v.b bVar) {
            AbstractC4984g abstractC4984g = AbstractC4984g.this;
            T t9 = this.f16961a;
            long j10 = c4997t.f17036f;
            long jMo7262v = abstractC4984g.mo7262v(t9, j10);
            long j11 = c4997t.f17037g;
            long jMo7262v2 = abstractC4984g.mo7262v(t9, j11);
            if (jMo7262v == j10 && jMo7262v2 == j11) {
                return c4997t;
            }
            return new C4997t(c4997t.f17031a, c4997t.f17032b, c4997t.f17033c, c4997t.f17034d, c4997t.f17035e, jMo7262v, jMo7262v2);
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: i */
        public final void mo3899i(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t) {
            if (m7281D(i10, bVar)) {
                InterfaceC5003z.a aVar = this.f16962b;
                C4997t c4997tM7282E = m7282E(c4997t, bVar);
                aVar.getClass();
                aVar.m7294a(new C4481l(aVar, c4994q, c4997tM7282E));
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: j */
        public final void mo3900j(int i10, InterfaceC4999v.b bVar, C4997t c4997t) {
            if (m7281D(i10, bVar)) {
                InterfaceC5003z.a aVar = this.f16962b;
                C4997t c4997tM7282E = m7282E(c4997t, bVar);
                InterfaceC4999v.b bVar2 = aVar.f17056b;
                bVar2.getClass();
                aVar.m7294a(new C5002y(aVar, bVar2, c4997tM7282E));
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: l */
        public final void mo3902l(int i10, InterfaceC4999v.b bVar, C4997t c4997t) {
            if (m7281D(i10, bVar)) {
                InterfaceC5003z.a aVar = this.f16962b;
                C4997t c4997tM7282E = m7282E(c4997t, bVar);
                aVar.getClass();
                aVar.m7294a(new C2654X0(aVar, 1, c4997tM7282E));
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: m */
        public final void mo3903m(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t) {
            if (m7281D(i10, bVar)) {
                InterfaceC5003z.a aVar = this.f16962b;
                C4997t c4997tM7282E = m7282E(c4997t, bVar);
                aVar.getClass();
                aVar.m7294a(new C4480k(aVar, c4994q, c4997tM7282E, 1));
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar, C9223v c9223v) {
            if (m7281D(i10, bVar)) {
                this.f16963c.m12988a(c9223v);
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmKeysRestored(int i10, InterfaceC4999v.b bVar) {
            if (m7281D(i10, bVar)) {
                this.f16963c.m12989b();
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmSessionAcquired(int i10, InterfaceC4999v.b bVar, int i11) {
            if (m7281D(i10, bVar)) {
                this.f16963c.m12990c(i11);
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmSessionManagerError(int i10, InterfaceC4999v.b bVar, Exception exc) {
            if (m7281D(i10, bVar)) {
                this.f16963c.m12991d(exc);
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmSessionReleased(int i10, InterfaceC4999v.b bVar) {
            if (m7281D(i10, bVar)) {
                this.f16963c.m12992e();
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: u */
        public final void mo3911u(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, IOException iOException, boolean z10) {
            if (m7281D(i10, bVar)) {
                InterfaceC5003z.a aVar = this.f16962b;
                C4997t c4997tM7282E = m7282E(c4997t, bVar);
                aVar.getClass();
                aVar.m7294a(new C5001x(aVar, c4994q, c4997tM7282E, iOException, z10));
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: y */
        public final void mo3915y(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, int i11) {
            if (m7281D(i10, bVar)) {
                InterfaceC5003z.a aVar = this.f16962b;
                C4997t c4997tM7282E = m7282E(c4997t, bVar);
                aVar.getClass();
                aVar.m7294a(new C5000w(aVar, c4994q, c4997tM7282E, i11));
            }
        }
    }

    /* JADX INFO: renamed from: R3.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4999v f16965a;

        /* JADX INFO: renamed from: b */
        public final C4983f f16966b;

        /* JADX INFO: renamed from: c */
        public final AbstractC4984g<T>.a f16967c;

        public b(InterfaceC4999v interfaceC4999v, C4983f c4983f, a aVar) {
            this.f16965a = interfaceC4999v;
            this.f16966b = c4983f;
            this.f16967c = aVar;
        }
    }

    @Override // p360R3.InterfaceC4999v
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<b<T>> it = this.f16958h.values().iterator();
        while (it.hasNext()) {
            it.next().f16965a.maybeThrowSourceInfoRefreshError();
        }
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: p */
    public final void mo7273p() {
        for (b<T> bVar : this.f16958h.values()) {
            bVar.f16965a.mo7270m(bVar.f16966b);
        }
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: q */
    public final void mo7274q() {
        for (b<T> bVar : this.f16958h.values()) {
            bVar.f16965a.mo7265a(bVar.f16966b);
        }
    }

    @Override // p360R3.AbstractC4978a
    /* JADX INFO: renamed from: t */
    public void mo7204t() {
        HashMap<T, b<T>> map = this.f16958h;
        for (b<T> bVar : map.values()) {
            bVar.f16965a.mo7267d(bVar.f16966b);
            AbstractC4984g<T>.a aVar = bVar.f16967c;
            InterfaceC4999v interfaceC4999v = bVar.f16965a;
            interfaceC4999v.mo7271n(aVar);
            interfaceC4999v.mo7269f(aVar);
        }
        map.clear();
    }

    /* JADX INFO: renamed from: u */
    public abstract InterfaceC4999v.b mo7205u(T t9, InterfaceC4999v.b bVar);

    /* JADX INFO: renamed from: x */
    public abstract void mo7206x(Object obj, AbstractC4978a abstractC4978a, AbstractC25712M abstractC25712M);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [R3.f, R3.v$c] */
    /* JADX INFO: renamed from: y */
    public final void m7280y(final T t9, InterfaceC4999v interfaceC4999v) {
        HashMap<T, b<T>> map = this.f16958h;
        C1255m.m2200n(!map.containsKey(t9));
        ?? r10 = new InterfaceC4999v.c() { // from class: R3.f
            @Override // p360R3.InterfaceC4999v.c
            /* JADX INFO: renamed from: a */
            public final void mo3597a(AbstractC4978a abstractC4978a, AbstractC25712M abstractC25712M) {
                this.f16956a.mo7206x(t9, abstractC4978a, abstractC25712M);
            }
        };
        a aVar = new a(t9);
        map.put(t9, new b<>(interfaceC4999v, r10, aVar));
        Handler handler = this.f16959i;
        handler.getClass();
        interfaceC4999v.mo7272o(handler, aVar);
        Handler handler2 = this.f16959i;
        handler2.getClass();
        interfaceC4999v.mo7268e(handler2, aVar);
        InterfaceC1241C interfaceC1241C = this.f16960j;
        C2478R0 c2478r0 = this.f16917g;
        c2478r0.getClass();
        interfaceC4999v.mo7266c(r10, interfaceC1241C, c2478r0);
        if (this.f16912b.isEmpty()) {
            interfaceC4999v.mo7270m(r10);
        }
    }

    /* JADX INFO: renamed from: v */
    public long mo7262v(Object obj, long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: w */
    public int mo7263w(T t9, int i10) {
        return i10;
    }
}
