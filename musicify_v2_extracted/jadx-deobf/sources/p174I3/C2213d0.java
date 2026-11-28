package p174I3;

import android.util.Pair;
import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.C9231h;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.google.android.exoplayer2.C16311C;
import p047C3.C0550x;
import p112F3.C1255m;
import p129G.C1477b;
import p360R3.C4975T;
import p360R3.C4981d;
import p360R3.InterfaceC4966J;
import p360R3.InterfaceC4998u;
import p360R3.InterfaceC4999v;
import p422U3.AbstractC6605v;
import p422U3.C6606w;
import p422U3.InterfaceC6600q;
import p441V3.InterfaceC7028b;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: I3.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2213d0 {

    /* JADX INFO: renamed from: a */
    public final Object f7087a;

    /* JADX INFO: renamed from: b */
    public final Object f7088b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4966J[] f7089c;

    /* JADX INFO: renamed from: d */
    public boolean f7090d;

    /* JADX INFO: renamed from: e */
    public boolean f7091e;

    /* JADX INFO: renamed from: f */
    public boolean f7092f;

    /* JADX INFO: renamed from: g */
    public C2215e0 f7093g;

    /* JADX INFO: renamed from: h */
    public boolean f7094h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f7095i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC9235k[] f7096j;

    /* JADX INFO: renamed from: k */
    public final AbstractC6605v f7097k;

    /* JADX INFO: renamed from: l */
    public final C9231h f7098l;

    /* JADX INFO: renamed from: m */
    public C2213d0 f7099m;

    /* JADX INFO: renamed from: n */
    public C4975T f7100n;

    /* JADX INFO: renamed from: o */
    public C6606w f7101o;

    /* JADX INFO: renamed from: p */
    public long f7102p;

    public C2213d0(InterfaceC9235k[] interfaceC9235kArr, long j10, AbstractC6605v abstractC6605v, InterfaceC7028b interfaceC7028b, C9231h c9231h, C2215e0 c2215e0, C6606w c6606w) {
        this.f7096j = interfaceC9235kArr;
        this.f7102p = j10;
        this.f7097k = abstractC6605v;
        this.f7098l = c9231h;
        InterfaceC4999v.b bVar = c2215e0.f7115a;
        this.f7088b = bVar.f17038a;
        this.f7093g = c2215e0;
        this.f7100n = C4975T.f16904d;
        this.f7101o = c6606w;
        this.f7089c = new InterfaceC4966J[interfaceC9235kArr.length];
        this.f7095i = new boolean[interfaceC9235kArr.length];
        c9231h.getClass();
        int i10 = AbstractC2206a.f7080g;
        Pair pair = (Pair) bVar.f17038a;
        Object obj = pair.first;
        InterfaceC4999v.b bVarM7292a = bVar.m7292a(pair.second);
        C9231h.c cVar = (C9231h.c) c9231h.f32488d.get(obj);
        cVar.getClass();
        c9231h.f32491g.add(cVar);
        C9231h.b bVar2 = c9231h.f32490f.get(cVar);
        if (bVar2 != null) {
            bVar2.f32499a.mo7265a(bVar2.f32500b);
        }
        cVar.f32504c.add(bVarM7292a);
        InterfaceC4998u interfaceC4998uMo7200h = cVar.f32502a.mo7200h(bVarM7292a, interfaceC7028b, c2215e0.f7116b);
        c9231h.f32487c.put(interfaceC4998uMo7200h, cVar);
        c9231h.m13029c();
        long j11 = c2215e0.f7119e;
        this.f7087a = j11 != C16311C.TIME_UNSET ? new C4981d(interfaceC4998uMo7200h, !c2215e0.f7121g, 0L, j11) : interfaceC4998uMo7200h;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public final long m3581a(C6606w c6606w, long j10, boolean z10, boolean[] zArr) {
        InterfaceC9235k[] interfaceC9235kArr;
        InterfaceC4966J[] interfaceC4966JArr;
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= c6606w.f22334a) {
                break;
            }
            if (z10 || !c6606w.m8958a(this.f7101o, i10)) {
                z11 = false;
            }
            this.f7095i[i10] = z11;
            i10++;
        }
        int i11 = 0;
        while (true) {
            interfaceC9235kArr = this.f7096j;
            int length = interfaceC9235kArr.length;
            interfaceC4966JArr = this.f7089c;
            if (i11 >= length) {
                break;
            }
            if (((AbstractC9198a) interfaceC9235kArr[i11]).f32116b == -2) {
                interfaceC4966JArr[i11] = null;
            }
            i11++;
        }
        m3582b();
        this.f7101o = c6606w;
        m3583c();
        long jMo5355g = this.f7087a.mo5355g(c6606w.f22336c, this.f7095i, this.f7089c, zArr, j10);
        for (int i12 = 0; i12 < interfaceC9235kArr.length; i12++) {
            if (((AbstractC9198a) interfaceC9235kArr[i12]).f32116b == -2 && this.f7101o.m8959b(i12)) {
                interfaceC4966JArr[i12] = new C1477b();
            }
        }
        this.f7092f = false;
        for (int i13 = 0; i13 < interfaceC4966JArr.length; i13++) {
            if (interfaceC4966JArr[i13] != null) {
                C1255m.m2211y(c6606w.m8959b(i13));
                if (((AbstractC9198a) interfaceC9235kArr[i13]).f32116b != -2) {
                    this.f7092f = true;
                }
            } else {
                C1255m.m2211y(c6606w.f22336c[i13] == null);
            }
        }
        return jMo5355g;
    }

    /* JADX INFO: renamed from: b */
    public final void m3582b() {
        if (this.f7099m != null) {
            return;
        }
        int i10 = 0;
        while (true) {
            C6606w c6606w = this.f7101o;
            if (i10 >= c6606w.f22334a) {
                return;
            }
            boolean zM8959b = c6606w.m8959b(i10);
            InterfaceC6600q interfaceC6600q = this.f7101o.f22336c[i10];
            if (zM8959b && interfaceC6600q != null) {
                interfaceC6600q.disable();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3583c() {
        if (this.f7099m != null) {
            return;
        }
        int i10 = 0;
        while (true) {
            C6606w c6606w = this.f7101o;
            if (i10 >= c6606w.f22334a) {
                return;
            }
            boolean zM8959b = c6606w.m8959b(i10);
            InterfaceC6600q interfaceC6600q = this.f7101o.f22336c[i10];
            if (zM8959b && interfaceC6600q != null) {
                interfaceC6600q.enable();
            }
            i10++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [R3.K, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public final long m3584d() {
        if (!this.f7091e) {
            return this.f7093g.f7116b;
        }
        long bufferedPositionUs = this.f7092f ? this.f7087a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f7093g.f7120f : bufferedPositionUs;
    }

    /* JADX INFO: renamed from: e */
    public final long m3585e() {
        return this.f7093g.f7116b + this.f7102p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R3.u, java.lang.Object] */
    /* JADX INFO: renamed from: f */
    public final void m3586f(float f10, AbstractC25712M abstractC25712M, boolean z10) throws C2226k {
        this.f7091e = true;
        this.f7100n = this.f7087a.getTrackGroups();
        C6606w c6606wM3590j = m3590j(f10, abstractC25712M, z10);
        C2215e0 c2215e0 = this.f7093g;
        long j10 = c2215e0.f7120f;
        long jMax = c2215e0.f7116b;
        if (j10 != C16311C.TIME_UNSET && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jM3581a = m3581a(c6606wM3590j, jMax, false, new boolean[this.f7096j.length]);
        long j11 = this.f7102p;
        C2215e0 c2215e1 = this.f7093g;
        this.f7102p = (c2215e1.f7116b - jM3581a) + j11;
        this.f7093g = c2215e1.m3593b(jM3581a, c2215e1.f7117c);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [R3.K, java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public final boolean m3587g() {
        if (this.f7091e) {
            return !this.f7092f || this.f7087a.getBufferedPositionUs() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m3588h() {
        if (this.f7091e) {
            return m3587g() || m3584d() - this.f7093g.f7116b >= C16311C.TIME_UNSET;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [R3.u, java.lang.Object] */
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
    /* JADX INFO: renamed from: i */
    public final void m3589i() {
        m3582b();
        ?? r10 = this.f7087a;
        try {
            boolean z10 = r10 instanceof C4981d;
            C9231h c9231h = this.f7098l;
            if (z10) {
                c9231h.m13032f(((C4981d) r10).f16921a);
            } else {
                c9231h.m13032f(r10);
            }
        } catch (RuntimeException e10) {
            C0550x.m1060e("Period release failed.", e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public final C6606w m3590j(float f10, AbstractC25712M abstractC25712M, boolean z10) throws C2226k {
        InterfaceC6600q[] interfaceC6600qArr;
        C4975T c4975t = this.f7100n;
        C2215e0 c2215e0 = this.f7093g;
        AbstractC6605v abstractC6605v = this.f7097k;
        InterfaceC9235k[] interfaceC9235kArr = this.f7096j;
        C6606w c6606wMo8957e = abstractC6605v.mo8957e(interfaceC9235kArr, c4975t, c2215e0.f7115a, abstractC25712M);
        int i10 = 0;
        while (true) {
            int i11 = c6606wMo8957e.f22334a;
            interfaceC6600qArr = c6606wMo8957e.f22336c;
            if (i10 >= i11) {
                break;
            }
            boolean z11 = true;
            if (c6606wMo8957e.m8959b(i10)) {
                if (interfaceC6600qArr[i10] == null && ((AbstractC9198a) interfaceC9235kArr[i10]).f32116b != -2) {
                    z11 = false;
                }
                C1255m.m2211y(z11);
            } else {
                C1255m.m2211y(interfaceC6600qArr[i10] == null);
            }
            i10++;
        }
        for (InterfaceC6600q interfaceC6600q : interfaceC6600qArr) {
            if (interfaceC6600q != null) {
                interfaceC6600q.onPlaybackSpeed(f10);
                interfaceC6600q.mo8922e(z10);
            }
        }
        return c6606wMo8957e;
    }

    /* JADX INFO: renamed from: k */
    public final void m3591k() {
        Object obj = this.f7087a;
        if (obj instanceof C4981d) {
            long j10 = this.f7093g.f7119e;
            if (j10 == C16311C.TIME_UNSET) {
                j10 = Long.MIN_VALUE;
            }
            C4981d c4981d = (C4981d) obj;
            c4981d.f16926f = 0L;
            c4981d.f16927g = j10;
        }
    }
}
