package p106Ei;

import bi.C10075n;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;
import p019Aj.InterfaceC0160o;
import p168Hi.InterfaceC2001Z;
import p659gj.C18789h;
import p804oj.InterfaceC21250f;
import p804oj.InterfaceC21251g;
import p804oj.InterfaceC21252h;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Ei.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1162q {

    /* JADX INFO: renamed from: a */
    public static final d f3460a;

    /* JADX INFO: renamed from: b */
    public static final e f3461b;

    /* JADX INFO: renamed from: c */
    public static final f f3462c;

    /* JADX INFO: renamed from: d */
    public static final g f3463d;

    /* JADX INFO: renamed from: e */
    public static final h f3464e;

    /* JADX INFO: renamed from: f */
    public static final i f3465f;

    /* JADX INFO: renamed from: g */
    public static final j f3466g;

    /* JADX INFO: renamed from: h */
    public static final k f3467h;

    /* JADX INFO: renamed from: i */
    public static final l f3468i;

    /* JADX INFO: renamed from: j */
    public static final Set<AbstractC1164r> f3469j;

    /* JADX INFO: renamed from: k */
    public static final Map<AbstractC1164r, Integer> f3470k;

    /* JADX INFO: renamed from: l */
    public static final h f3471l;

    /* JADX INFO: renamed from: m */
    public static final a f3472m;

    /* JADX INFO: renamed from: n */
    public static final b f3473n;

    /* JADX INFO: renamed from: o */
    @Deprecated
    public static final c f3474o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC0160o f3475p;

    /* JADX INFO: renamed from: q */
    public static final HashMap f3476q;

    /* JADX INFO: renamed from: Ei.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC21250f {
        @Override // p804oj.InterfaceC21250f
        public final AbstractC23607z getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Ei.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC21250f {
        @Override // p804oj.InterfaceC21250f
        public final AbstractC23607z getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Ei.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC21250f {
        @Override // p804oj.InterfaceC21250f
        public final AbstractC23607z getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Ei.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC1160p {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r3v0, types: [Ei.k, Ei.o] */
        /* JADX WARN: Type inference failed for: r3v2, types: [Ei.k] */
        /* JADX WARN: Type inference failed for: r3v3, types: [Ei.k] */
        /* JADX WARN: Type inference failed for: r3v4, types: [Ei.k] */
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1", "isVisible"));
            }
            if (C18789h.m24943s(interfaceC1158o) && C18789h.m24930f(interfaceC1150k) != InterfaceC1135c0.f3443a) {
                return C1162q.m1919d(interfaceC1158o, interfaceC1150k);
            }
            if (interfaceC1158o instanceof InterfaceC1148j) {
                ((InterfaceC1148j) interfaceC1158o).mo1223d();
            }
            while (interfaceC1158o != 0) {
                interfaceC1158o = interfaceC1158o.mo1223d();
                if (((interfaceC1158o instanceof InterfaceC1138e) && !C18789h.m24936l(interfaceC1158o)) || (interfaceC1158o instanceof InterfaceC1113I)) {
                    break;
                }
            }
            if (interfaceC1158o == 0) {
                return false;
            }
            while (interfaceC1150k != null) {
                if (interfaceC1158o == interfaceC1150k) {
                    return true;
                }
                if (interfaceC1150k instanceof InterfaceC1113I) {
                    return (interfaceC1158o instanceof InterfaceC1113I) && ((InterfaceC1113I) interfaceC1158o).mo1823c().equals(((InterfaceC1113I) interfaceC1150k).mo1823c()) && C18789h.m24928d(interfaceC1150k).equals(C18789h.m24928d(interfaceC1158o));
                }
                interfaceC1150k = interfaceC1150k.mo1223d();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Ei.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC1160p {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            InterfaceC1150k interfaceC1150kM24933i;
            if (interfaceC1150k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2", "isVisible"));
            }
            if (!C1162q.f3460a.mo1923c(bVar, interfaceC1158o, interfaceC1150k)) {
                return false;
            }
            if (bVar == C1162q.f3473n) {
                return true;
            }
            if (bVar == C1162q.f3472m || (interfaceC1150kM24933i = C18789h.m24933i(interfaceC1158o, InterfaceC1138e.class, true)) == null || !(bVar instanceof InterfaceC21252h)) {
                return false;
            }
            return ((InterfaceC21252h) bVar).mo28023r().mo1846a().equals(interfaceC1150kM24933i.mo1846a());
        }
    }

    /* JADX INFO: renamed from: Ei.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC1160p {
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
        
            if (p903uj.C23600s.m29960a(r0) == false) goto L49;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            InterfaceC1138e interfaceC1138e;
            if (interfaceC1150k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
            }
            InterfaceC1138e interfaceC1138e2 = (InterfaceC1138e) C18789h.m24933i(interfaceC1158o, InterfaceC1138e.class, true);
            InterfaceC1138e interfaceC1138e3 = (InterfaceC1138e) C18789h.m24933i(interfaceC1150k, InterfaceC1138e.class, false);
            if (interfaceC1138e3 != null) {
                if (interfaceC1138e2 == null || !C18789h.m24936l(interfaceC1138e2) || (interfaceC1138e = (InterfaceC1138e) C18789h.m24933i(interfaceC1138e2, InterfaceC1138e.class, true)) == null || !C18789h.m24942r(interfaceC1138e3.mo1865m(), interfaceC1138e.mo1846a())) {
                    InterfaceC1158o interfaceC1158oM24944t = interfaceC1158o instanceof InterfaceC1132b ? C18789h.m24944t((InterfaceC1132b) interfaceC1158o) : interfaceC1158o;
                    InterfaceC1138e interfaceC1138e4 = (InterfaceC1138e) C18789h.m24933i(interfaceC1158oM24944t, InterfaceC1138e.class, true);
                    if (interfaceC1138e4 != null) {
                        if (C18789h.m24942r(interfaceC1138e3.mo1865m(), interfaceC1138e4.mo1846a()) && bVar != C1162q.f3474o) {
                            if ((interfaceC1158oM24944t instanceof InterfaceC1132b) && !(interfaceC1158oM24944t instanceof InterfaceC1148j) && bVar != C1162q.f3473n) {
                                if (bVar != C1162q.f3472m && bVar != 0) {
                                    if (!(bVar instanceof InterfaceC21251g)) {
                                        bVar.getType();
                                        throw null;
                                    }
                                    AbstractC23607z abstractC23607zM28024b = ((InterfaceC21251g) bVar).m28024b();
                                    if (!C18789h.m24942r(abstractC23607zM28024b, interfaceC1138e3)) {
                                    }
                                }
                            }
                        }
                        return mo1923c(bVar, interfaceC1158o, interfaceC1138e3.mo1223d());
                    }
                }
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Ei.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4", "isVisible"));
            }
            if (!C18789h.m24928d(interfaceC1150k).mo1819w(C18789h.m24928d(interfaceC1158o))) {
                return false;
            }
            C1162q.f3475p.mo337a(interfaceC1158o, interfaceC1150k);
            return true;
        }
    }

    /* JADX INFO: renamed from: Ei.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k != null) {
                return true;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Ei.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6", "isVisible"));
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: Ei.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k == null) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7", "isVisible"));
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: Ei.q$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8", "isVisible"));
        }
    }

    /* JADX INFO: renamed from: Ei.q$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends AbstractC1160p {
        @Override // p106Ei.AbstractC1164r
        /* JADX INFO: renamed from: c */
        public final boolean mo1923c(b bVar, InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
            if (interfaceC1150k != null) {
                return false;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.MessagePayloadKeys.FROM, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9", "isVisible"));
        }
    }

    static {
        d dVar = new d(C1161p0.e.f3455d);
        f3460a = dVar;
        e eVar = new e(C1161p0.f.f3456d);
        f3461b = eVar;
        f fVar = new f(C1161p0.g.f3457d);
        f3462c = fVar;
        g gVar = new g(C1161p0.b.f3452d);
        f3463d = gVar;
        h hVar = new h(C1161p0.h.f3458d);
        f3464e = hVar;
        i iVar = new i(C1161p0.d.f3454d);
        f3465f = iVar;
        j jVar = new j(C1161p0.a.f3451d);
        f3466g = jVar;
        k kVar = new k(C1161p0.c.f3453d);
        f3467h = kVar;
        l lVar = new l(C1161p0.i.f3459d);
        f3468i = lVar;
        f3469j = Collections.unmodifiableSet(C10075n.m14383q0(new AbstractC1164r[]{dVar, eVar, gVar, iVar}));
        HashMap map = new HashMap(6);
        map.put(eVar, 0);
        map.put(dVar, 0);
        map.put(gVar, 1);
        map.put(fVar, 1);
        map.put(hVar, 2);
        f3470k = Collections.unmodifiableMap(map);
        f3471l = hVar;
        f3472m = new a();
        f3473n = new b();
        f3474o = new c();
        try {
            Iterator it = Arrays.asList(new InterfaceC0160o[0]).iterator();
            f3475p = it.hasNext() ? (InterfaceC0160o) it.next() : InterfaceC0160o.a.f500a;
            f3476q = new HashMap();
            m1921f(dVar);
            m1921f(eVar);
            m1921f(fVar);
            m1921f(gVar);
            m1921f(hVar);
            m1921f(iVar);
            m1921f(jVar);
            m1921f(kVar);
            m1921f(lVar);
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m1916a(int i10) {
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

    /* JADX INFO: renamed from: b */
    public static Integer m1917b(AbstractC1164r abstractC1164r, AbstractC1164r abstractC1164r2) {
        if (abstractC1164r == null) {
            m1916a(12);
            throw null;
        }
        if (abstractC1164r2 == null) {
            m1916a(13);
            throw null;
        }
        Integer numMo1938b = abstractC1164r.mo1912a().mo1938b(abstractC1164r2.mo1912a());
        if (numMo1938b != null) {
            return numMo1938b;
        }
        Integer numMo1938b2 = abstractC1164r2.mo1912a().mo1938b(abstractC1164r.mo1912a());
        if (numMo1938b2 != null) {
            return Integer.valueOf(-numMo1938b2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1158o m1918c(b bVar, InterfaceC1132b interfaceC1132b, InterfaceC1150k interfaceC1150k) {
        InterfaceC1158o interfaceC1158oM1918c;
        if (interfaceC1132b == null) {
            m1916a(8);
            throw null;
        }
        if (interfaceC1150k == null) {
            m1916a(9);
            throw null;
        }
        for (InterfaceC1158o interfaceC1158o = (InterfaceC1158o) interfaceC1132b.mo1846a(); interfaceC1158o != null && interfaceC1158o.getVisibility() != f3465f; interfaceC1158o = (InterfaceC1158o) C18789h.m24933i(interfaceC1158o, InterfaceC1158o.class, true)) {
            if (!interfaceC1158o.getVisibility().mo1923c(bVar, interfaceC1158o, interfaceC1150k)) {
                return interfaceC1158o;
            }
        }
        if (!(interfaceC1132b instanceof InterfaceC2001Z) || (interfaceC1158oM1918c = m1918c(bVar, ((InterfaceC2001Z) interfaceC1132b).mo3320R(), interfaceC1150k)) == null) {
            return null;
        }
        return interfaceC1158oM1918c;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m1919d(InterfaceC1158o interfaceC1158o, InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k == null) {
            m1916a(7);
            throw null;
        }
        InterfaceC1135c0 interfaceC1135c0M24930f = C18789h.m24930f(interfaceC1150k);
        if (interfaceC1135c0M24930f != InterfaceC1135c0.f3443a) {
            return interfaceC1135c0M24930f.equals(C18789h.m24930f(interfaceC1158o));
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1920e(AbstractC1164r abstractC1164r) {
        if (abstractC1164r != null) {
            return abstractC1164r == f3460a || abstractC1164r == f3461b;
        }
        m1916a(14);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static void m1921f(AbstractC1160p abstractC1160p) {
        f3476q.put(abstractC1160p.f3449a, abstractC1160p);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC1164r m1922g(AbstractC1163q0 abstractC1163q0) {
        if (abstractC1163q0 == null) {
            m1916a(15);
            throw null;
        }
        AbstractC1164r abstractC1164r = (AbstractC1164r) f3476q.get(abstractC1163q0);
        if (abstractC1164r != null) {
            return abstractC1164r;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + abstractC1163q0);
    }
}
