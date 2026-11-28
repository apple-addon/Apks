package Ei;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Ei.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1084q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f3452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f3453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f3454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f3455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f3456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f3457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f3458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f3459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f3460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<r> f3461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Map<r, Integer> f3462k;
    public static final h l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f3463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f3464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Deprecated
    public static final c f3465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Aj.o f3466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap f3467q;

    /* JADX INFO: renamed from: Ei.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p309oj.f {
        @Override // p309oj.f
        public final AbstractC6333z getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Ei.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements p309oj.f {
        @Override // p309oj.f
        public final AbstractC6333z getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Ei.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements p309oj.f {
        @Override // p309oj.f
        public final AbstractC6333z getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Ei.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC1083p {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r3v0, types: [Ei.k, Ei.o] */
        /* JADX WARN: Type inference failed for: r3v2, types: [Ei.k] */
        /* JADX WARN: Type inference failed for: r3v3, types: [Ei.k] */
        /* JADX WARN: Type inference failed for: r3v4, types: [Ei.k] */
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
            }
            if (p151gj.h.s(interfaceC1082o) && p151gj.h.f(interfaceC1078k) != c0.f3435a) {
                return C1084q.d(interfaceC1082o, interfaceC1078k);
            }
            if (interfaceC1082o instanceof InterfaceC1077j) {
                ((InterfaceC1077j) interfaceC1082o).d();
            }
            while (interfaceC1082o != 0) {
                interfaceC1082o = interfaceC1082o.d();
                if (((interfaceC1082o instanceof InterfaceC1072e) && !p151gj.h.l(interfaceC1082o)) || (interfaceC1082o instanceof I)) {
                    break;
                }
            }
            if (interfaceC1082o == 0) {
                return false;
            }
            while (interfaceC1078k != null) {
                if (interfaceC1082o == interfaceC1078k) {
                    return true;
                }
                if (interfaceC1078k instanceof I) {
                    return (interfaceC1082o instanceof I) && ((I) interfaceC1082o).c().equals(((I) interfaceC1078k).c()) && p151gj.h.d(interfaceC1078k).equals(p151gj.h.d(interfaceC1082o));
                }
                interfaceC1078k = interfaceC1078k.d();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Ei.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC1083p {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            InterfaceC1078k interfaceC1078kI;
            if (interfaceC1078k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
            }
            if (!C1084q.f3452a.c(bVar, interfaceC1082o, interfaceC1078k)) {
                return false;
            }
            if (bVar == C1084q.f3464n) {
                return true;
            }
            if (bVar == C1084q.f3463m || (interfaceC1078kI = p151gj.h.i(interfaceC1082o, InterfaceC1072e.class, true)) == null || !(bVar instanceof p309oj.h)) {
                return false;
            }
            return ((p309oj.h) bVar).r().a().equals(interfaceC1078kI.a());
        }
    }

    /* JADX INFO: renamed from: Ei.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC1083p {
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
        
            if (p426uj.C6326s.a(r0) == false) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // Ei.r
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean c(Ei.C1084q.b r7, Ei.InterfaceC1082o r8, Ei.InterfaceC1078k r9) {
            /*
                r6 = this;
                r0 = 0
                r1 = 1
                if (r9 == 0) goto L99
                java.lang.Class<Ei.e> r2 = Ei.InterfaceC1072e.class
                Ei.k r3 = p151gj.h.i(r8, r2, r1)
                Ei.e r3 = (Ei.InterfaceC1072e) r3
                r4 = 0
                Ei.k r9 = p151gj.h.i(r9, r2, r4)
                Ei.e r9 = (Ei.InterfaceC1072e) r9
                if (r9 != 0) goto L16
                goto L4a
            L16:
                if (r3 == 0) goto L35
                boolean r5 = p151gj.h.l(r3)
                if (r5 == 0) goto L35
                Ei.k r3 = p151gj.h.i(r3, r2, r1)
                Ei.e r3 = (Ei.InterfaceC1072e) r3
                if (r3 == 0) goto L35
                uj.H r5 = r9.m()
                Ei.e r3 = r3.a()
                boolean r3 = p151gj.h.r(r5, r3)
                if (r3 == 0) goto L35
                goto L8b
            L35:
                boolean r3 = r8 instanceof Ei.InterfaceC1069b
                if (r3 == 0) goto L41
                r3 = r8
                Ei.b r3 = (Ei.InterfaceC1069b) r3
                Ei.b r3 = p151gj.h.t(r3)
                goto L42
            L41:
                r3 = r8
            L42:
                Ei.k r2 = p151gj.h.i(r3, r2, r1)
                Ei.e r2 = (Ei.InterfaceC1072e) r2
                if (r2 != 0) goto L4b
            L4a:
                return r4
            L4b:
                uj.H r4 = r9.m()
                Ei.e r2 = r2.a()
                boolean r2 = p151gj.h.r(r4, r2)
                if (r2 == 0) goto L90
                Ei.q$c r2 = Ei.C1084q.f3465o
                if (r7 != r2) goto L5e
                goto L90
            L5e:
                boolean r2 = r3 instanceof Ei.InterfaceC1069b
                if (r2 != 0) goto L63
                goto L8b
            L63:
                boolean r2 = r3 instanceof Ei.InterfaceC1077j
                if (r2 == 0) goto L68
                goto L8b
            L68:
                Ei.q$b r2 = Ei.C1084q.f3464n
                if (r7 != r2) goto L6d
                goto L8b
            L6d:
                Ei.q$a r2 = Ei.C1084q.f3463m
                if (r7 == r2) goto L90
                if (r7 != 0) goto L74
                goto L90
            L74:
                boolean r2 = r7 instanceof p309oj.g
                if (r2 == 0) goto L8c
                r0 = r7
                oj.g r0 = (p309oj.g) r0
                uj.z r0 = r0.b()
                boolean r2 = p151gj.h.r(r0, r9)
                if (r2 != 0) goto L8b
                boolean r0 = p426uj.C6326s.a(r0)
                if (r0 == 0) goto L90
            L8b:
                return r1
            L8c:
                r7.getType()
                throw r0
            L90:
                Ei.k r9 = r9.d()
                boolean r6 = r6.c(r7, r8, r9)
                return r6
            L99:
                r6 = 3
                java.lang.Object[] r6 = new java.lang.Object[r6]
                r7 = 1
                r8 = 0
                r9 = 2
                java.lang.String r0 = "from"
                r6[r8] = r0
                java.lang.String r8 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3"
                r6[r7] = r8
                java.lang.String r7 = "isVisible"
                r6[r9] = r7
                java.lang.String r7 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r6 = java.lang.String.format(r7, r6)
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r6)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: Ei.C1084q.f.c(Ei.q$b, Ei.o, Ei.k):boolean");
        }
    }

    /* JADX INFO: renamed from: Ei.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
            }
            if (!p151gj.h.d(interfaceC1078k).w(p151gj.h.d(interfaceC1082o))) {
                return false;
            }
            C1084q.f3466p.a(interfaceC1082o, interfaceC1078k);
            return true;
        }
    }

    /* JADX INFO: renamed from: Ei.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k != null) {
                return true;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Ei.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: Ei.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: Ei.q$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Ei.q$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends AbstractC1083p {
        @Override // Ei.r
        public final boolean c(b bVar, InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
            if (interfaceC1078k != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
        }
    }

    static {
        d dVar = new d(p0.e.f3447d);
        f3452a = dVar;
        e eVar = new e(p0.f.f3448d);
        f3453b = eVar;
        f fVar = new f(p0.g.f3449d);
        f3454c = fVar;
        g gVar = new g(p0.b.f3444d);
        f3455d = gVar;
        h hVar = new h(p0.h.f3450d);
        f3456e = hVar;
        i iVar = new i(p0.d.f3446d);
        f3457f = iVar;
        j jVar = new j(p0.a.f3443d);
        f3458g = jVar;
        k kVar = new k(p0.c.f3445d);
        f3459h = kVar;
        l lVar = new l(p0.i.f3451d);
        f3460i = lVar;
        f3461j = Collections.unmodifiableSet(p042bi.n.q0(new r[]{dVar, eVar, gVar, iVar}));
        HashMap map = new HashMap(6);
        map.put(eVar, 0);
        map.put(dVar, 0);
        map.put(gVar, 1);
        map.put(fVar, 1);
        map.put(hVar, 2);
        f3462k = Collections.unmodifiableMap(map);
        l = hVar;
        f3463m = new a();
        f3464n = new b();
        f3465o = new c();
        try {
            Iterator it = Arrays.asList(new Aj.o[0]).iterator();
            f3466p = it.hasNext() ? (Aj.o) it.next() : Aj.o.a.f528a;
            f3467q = new HashMap();
            f(dVar);
            f(eVar);
            f(fVar);
            f(gVar);
            f(hVar);
            f(iVar);
            f(jVar);
            f(kVar);
            f(lVar);
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    objArr[0] = Constants.MessagePayloadKeys.FROM;
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = Constants.MessagePayloadKeys.FROM;
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = PersonalSocialProfile.Attribute.IS_PRIVATE;
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer b(r rVar, r rVar2) {
        if (rVar == null) {
            a(12);
            throw null;
        }
        if (rVar2 == null) {
            a(13);
            throw null;
        }
        Integer numB = rVar.a().b(rVar2.a());
        if (numB != null) {
            return numB;
        }
        Integer numB2 = rVar2.a().b(rVar.a());
        if (numB2 != null) {
            return Integer.valueOf(-numB2.intValue());
        }
        return null;
    }

    public static InterfaceC1082o c(b bVar, InterfaceC1069b interfaceC1069b, InterfaceC1078k interfaceC1078k) {
        InterfaceC1082o interfaceC1082oC;
        if (interfaceC1069b == null) {
            a(8);
            throw null;
        }
        if (interfaceC1078k == null) {
            a(9);
            throw null;
        }
        for (InterfaceC1082o interfaceC1082o = (InterfaceC1082o) interfaceC1069b.a(); interfaceC1082o != null && interfaceC1082o.getVisibility() != f3457f; interfaceC1082o = (InterfaceC1082o) p151gj.h.i(interfaceC1082o, InterfaceC1082o.class, true)) {
            if (!interfaceC1082o.getVisibility().c(bVar, interfaceC1082o, interfaceC1078k)) {
                return interfaceC1082o;
            }
        }
        if (!(interfaceC1069b instanceof Hi.Z) || (interfaceC1082oC = c(bVar, ((Hi.Z) interfaceC1069b).R(), interfaceC1078k)) == null) {
            return null;
        }
        return interfaceC1082oC;
    }

    public static boolean d(InterfaceC1082o interfaceC1082o, InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k == null) {
            a(7);
            throw null;
        }
        c0 c0VarF = p151gj.h.f(interfaceC1078k);
        if (c0VarF != c0.f3435a) {
            return c0VarF.equals(p151gj.h.f(interfaceC1082o));
        }
        return false;
    }

    public static boolean e(r rVar) {
        if (rVar != null) {
            return rVar == f3452a || rVar == f3453b;
        }
        a(14);
        throw null;
    }

    public static void f(AbstractC1083p abstractC1083p) {
        f3467q.put(abstractC1083p.f3441a, abstractC1083p);
    }

    public static r g(q0 q0Var) {
        if (q0Var == null) {
            a(15);
            throw null;
        }
        r rVar = (r) f3467q.get(q0Var);
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + q0Var);
    }
}
