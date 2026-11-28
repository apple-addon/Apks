package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.C9231h;
import androidx.media3.exoplayer.drm.C9223v;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import p047C3.C0519d0;
import p047C3.InterfaceC0546t;
import p047C3.RunnableC0494H;
import p112F3.InterfaceC1241C;
import p174I3.AbstractC2206a;
import p174I3.C2221h0;
import p174I3.C2249v0;
import p174I3.InterfaceC2219g0;
import p174I3.RunnableC2233n0;
import p174I3.RunnableC2241r0;
import p195J3.C2478R0;
import p195J3.InterfaceC2487a;
import p360R3.AbstractC4978a;
import p360R3.C4994q;
import p360R3.C4995r;
import p360R3.C4996s;
import p360R3.C4997t;
import p360R3.InterfaceC4968L;
import p360R3.InterfaceC4998u;
import p360R3.InterfaceC4999v;
import p360R3.InterfaceC5003z;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: androidx.media3.exoplayer.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9231h {

    /* JADX INFO: renamed from: a */
    public final C2478R0 f32485a;

    /* JADX INFO: renamed from: e */
    public final C9201d f32489e;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2487a f32492h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC0546t f32493i;

    /* JADX INFO: renamed from: k */
    public boolean f32495k;

    /* JADX INFO: renamed from: l */
    public InterfaceC1241C f32496l;

    /* JADX INFO: renamed from: j */
    public InterfaceC4968L f32494j = new InterfaceC4968L.a();

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap<InterfaceC4998u, c> f32487c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d */
    public final HashMap f32488d = new HashMap();

    /* JADX INFO: renamed from: b */
    public final ArrayList f32486b = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final HashMap<c, b> f32490f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    public final HashSet f32491g = new HashSet();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC5003z, InterfaceC9211j {

        /* JADX INFO: renamed from: a */
        public final c f32497a;

        public a(c cVar) {
            this.f32497a = cVar;
        }

        /* JADX INFO: renamed from: D */
        public final Pair<Integer, InterfaceC4999v.b> m13034D(int i10, InterfaceC4999v.b bVar) {
            InterfaceC4999v.b bVarM7292a;
            c cVar = this.f32497a;
            InterfaceC4999v.b bVar2 = null;
            if (bVar != null) {
                int i11 = 0;
                while (true) {
                    if (i11 >= cVar.f32504c.size()) {
                        bVarM7292a = null;
                        break;
                    }
                    if (((InterfaceC4999v.b) cVar.f32504c.get(i11)).f17041d == bVar.f17041d) {
                        Object obj = cVar.f32503b;
                        int i12 = AbstractC2206a.f7080g;
                        bVarM7292a = bVar.m7292a(Pair.create(obj, bVar.f17038a));
                        break;
                    }
                    i11++;
                }
                if (bVarM7292a == null) {
                    return null;
                }
                bVar2 = bVarM7292a;
            }
            return Pair.create(Integer.valueOf(i10 + cVar.f32505d), bVar2);
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: i */
        public final void mo3899i(int i10, InterfaceC4999v.b bVar, final C4994q c4994q, final C4997t c4997t) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.mo3899i(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, c4994q, c4997t);
                    }
                });
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: j */
        public final void mo3900j(int i10, InterfaceC4999v.b bVar, final C4997t c4997t) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        int iIntValue = ((Integer) pair.first).intValue();
                        InterfaceC4999v.b bVar2 = (InterfaceC4999v.b) pair.second;
                        bVar2.getClass();
                        interfaceC2487a.mo3900j(iIntValue, bVar2, c4997t);
                    }
                });
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: l */
        public final void mo3902l(int i10, InterfaceC4999v.b bVar, final C4997t c4997t) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.mo3902l(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, c4997t);
                    }
                });
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: m */
        public final void mo3903m(int i10, InterfaceC4999v.b bVar, final C4994q c4994q, final C4997t c4997t) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.mo3903m(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, c4994q, c4997t);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmKeysLoaded(int i10, InterfaceC4999v.b bVar, final C9223v c9223v) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.onDrmKeysLoaded(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, c9223v);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmKeysRestored(int i10, InterfaceC4999v.b bVar) {
            Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new RunnableC2233n0(this, 0, pairM13034D));
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmSessionAcquired(int i10, InterfaceC4999v.b bVar, final int i11) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.onDrmSessionAcquired(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, i11);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmSessionManagerError(int i10, InterfaceC4999v.b bVar, final Exception exc) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.l0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.onDrmSessionManagerError(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC9211j
        public final void onDrmSessionReleased(int i10, InterfaceC4999v.b bVar) {
            Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new RunnableC0494H(this, 1, pairM13034D));
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: u */
        public final void mo3911u(int i10, InterfaceC4999v.b bVar, C4994q c4994q, C4997t c4997t, IOException iOException, boolean z10) {
            Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new RunnableC2241r0(this, pairM13034D, c4994q, c4997t, iOException, z10, 0));
            }
        }

        @Override // p360R3.InterfaceC5003z
        /* JADX INFO: renamed from: y */
        public final void mo3915y(int i10, InterfaceC4999v.b bVar, final C4994q c4994q, final C4997t c4997t, final int i11) {
            final Pair<Integer, InterfaceC4999v.b> pairM13034D = m13034D(i10, bVar);
            if (pairM13034D != null) {
                C9231h.this.f32493i.post(new Runnable() { // from class: I3.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                        Pair pair = pairM13034D;
                        interfaceC2487a.mo3915y(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second, c4994q, c4997t, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4999v f32499a;

        /* JADX INFO: renamed from: b */
        public final C2221h0 f32500b;

        /* JADX INFO: renamed from: c */
        public final a f32501c;

        public b(InterfaceC4999v interfaceC4999v, C2221h0 c2221h0, a aVar) {
            this.f32499a = interfaceC4999v;
            this.f32500b = c2221h0;
            this.f32501c = aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC2219g0 {

        /* JADX INFO: renamed from: a */
        public final C4996s f32502a;

        /* JADX INFO: renamed from: d */
        public int f32505d;

        /* JADX INFO: renamed from: e */
        public boolean f32506e;

        /* JADX INFO: renamed from: c */
        public final ArrayList f32504c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f32503b = new Object();

        public c(InterfaceC4999v interfaceC4999v, boolean z10) {
            this.f32502a = new C4996s(interfaceC4999v, z10);
        }

        @Override // p174I3.InterfaceC2219g0
        /* JADX INFO: renamed from: a */
        public final AbstractC25712M mo3595a() {
            return this.f32502a.f17022o;
        }

        @Override // p174I3.InterfaceC2219g0
        public final Object getUid() {
            return this.f32503b;
        }
    }

    public C9231h(C9201d c9201d, InterfaceC2487a interfaceC2487a, InterfaceC0546t interfaceC0546t, C2478R0 c2478r0) {
        this.f32485a = c2478r0;
        this.f32489e = c9201d;
        this.f32492h = interfaceC2487a;
        this.f32493i = interfaceC0546t;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M m13027a(int i10, ArrayList arrayList, InterfaceC4968L interfaceC4968L) {
        if (!arrayList.isEmpty()) {
            this.f32494j = interfaceC4968L;
            for (int i11 = i10; i11 < arrayList.size() + i10; i11++) {
                c cVar = (c) arrayList.get(i11 - i10);
                ArrayList arrayList2 = this.f32486b;
                if (i11 > 0) {
                    c cVar2 = (c) arrayList2.get(i11 - 1);
                    cVar.f32505d = cVar2.f32502a.f17022o.f16998e.mo3618o() + cVar2.f32505d;
                    cVar.f32506e = false;
                    cVar.f32504c.clear();
                } else {
                    cVar.f32505d = 0;
                    cVar.f32506e = false;
                    cVar.f32504c.clear();
                }
                int iMo3618o = cVar.f32502a.f17022o.f16998e.mo3618o();
                for (int i12 = i11; i12 < arrayList2.size(); i12++) {
                    ((c) arrayList2.get(i12)).f32505d += iMo3618o;
                }
                arrayList2.add(i11, cVar);
                this.f32488d.put(cVar.f32503b, cVar);
                if (this.f32495k) {
                    m13031e(cVar);
                    if (this.f32487c.isEmpty()) {
                        this.f32491g.add(cVar);
                    } else {
                        b bVar = this.f32490f.get(cVar);
                        if (bVar != null) {
                            bVar.f32499a.mo7270m(bVar.f32500b);
                        }
                    }
                }
            }
        }
        return m13028b();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC25712M m13028b() {
        ArrayList arrayList = this.f32486b;
        if (arrayList.isEmpty()) {
            return AbstractC25712M.f88414a;
        }
        int iMo3618o = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c cVar = (c) arrayList.get(i10);
            cVar.f32505d = iMo3618o;
            iMo3618o += cVar.f32502a.f17022o.f16998e.mo3618o();
        }
        return new C2249v0(arrayList, this.f32494j);
    }

    /* JADX INFO: renamed from: c */
    public final void m13029c() {
        Iterator it = this.f32491g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f32504c.isEmpty()) {
                b bVar = this.f32490f.get(cVar);
                if (bVar != null) {
                    bVar.f32499a.mo7270m(bVar.f32500b);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13030d(c cVar) {
        if (cVar.f32506e && cVar.f32504c.isEmpty()) {
            b bVarRemove = this.f32490f.remove(cVar);
            bVarRemove.getClass();
            C2221h0 c2221h0 = bVarRemove.f32500b;
            InterfaceC4999v interfaceC4999v = bVarRemove.f32499a;
            interfaceC4999v.mo7267d(c2221h0);
            a aVar = bVarRemove.f32501c;
            interfaceC4999v.mo7271n(aVar);
            interfaceC4999v.mo7269f(aVar);
            this.f32491g.remove(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [I3.h0, R3.v$c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    public final void m13031e(c cVar) {
        C4996s c4996s = cVar.f32502a;
        ?? r10 = new InterfaceC4999v.c() { // from class: I3.h0
            @Override // p360R3.InterfaceC4999v.c
            /* JADX INFO: renamed from: a */
            public final void mo3597a(AbstractC4978a abstractC4978a, AbstractC25712M abstractC25712M) {
                InterfaceC0546t interfaceC0546t = this.f7154a.f32489e.f32269h;
                interfaceC0546t.removeMessages(2);
                interfaceC0546t.sendEmptyMessage(22);
            }
        };
        a aVar = new a(cVar);
        this.f32490f.put(cVar, new b(c4996s, r10, aVar));
        int i10 = C0519d0.f1713a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        c4996s.mo7272o(new Handler(looperMyLooper, null), aVar);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        c4996s.mo7268e(new Handler(looperMyLooper2, null), aVar);
        c4996s.mo7266c(r10, this.f32496l, this.f32485a);
    }

    /* JADX INFO: renamed from: f */
    public final void m13032f(InterfaceC4998u interfaceC4998u) {
        IdentityHashMap<InterfaceC4998u, c> identityHashMap = this.f32487c;
        c cVarRemove = identityHashMap.remove(interfaceC4998u);
        cVarRemove.getClass();
        cVarRemove.f32502a.mo7202j(interfaceC4998u);
        cVarRemove.f32504c.remove(((C4995r) interfaceC4998u).f17011a);
        if (!identityHashMap.isEmpty()) {
            m13029c();
        }
        m13030d(cVarRemove);
    }

    /* JADX INFO: renamed from: g */
    public final void m13033g(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            ArrayList arrayList = this.f32486b;
            c cVar = (c) arrayList.remove(i12);
            this.f32488d.remove(cVar.f32503b);
            int i13 = -cVar.f32502a.f17022o.f16998e.mo3618o();
            for (int i14 = i12; i14 < arrayList.size(); i14++) {
                ((c) arrayList.get(i14)).f32505d += i13;
            }
            cVar.f32506e = true;
            if (this.f32495k) {
                m13030d(cVar);
            }
        }
    }
}
