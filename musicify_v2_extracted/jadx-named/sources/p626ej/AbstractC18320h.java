package p626ej;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p118F9.C1365k;

/* JADX INFO: renamed from: ej.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18320h extends AbstractC18313a implements Serializable {

    /* JADX INFO: renamed from: ej.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58901a;

        static {
            int[] iArr = new int[EnumC18337y.values().length];
            f58901a = iArr;
            try {
                iArr[EnumC18337y.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58901a[EnumC18337y.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: ej.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends AbstractC18320h, BuilderType extends b> extends AbstractC18313a.a<BuilderType> {

        /* JADX INFO: renamed from: a */
        public AbstractC18315c f58902a = AbstractC18315c.f58871a;

        @Override // 
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: e */
        public abstract BuilderType mo10464e(MessageType messagetype);
    }

    /* JADX INFO: renamed from: ej.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements InterfaceC18329q {

        /* JADX INFO: renamed from: b */
        public C18319g<e> f58903b = C18319g.f58895d;

        /* JADX INFO: renamed from: c */
        public boolean f58904c;

        /* JADX INFO: renamed from: f */
        public final void m24419f(MessageType messagetype) {
            C18332t c18332t;
            if (!this.f58904c) {
                this.f58903b = this.f58903b.clone();
                this.f58904c = true;
            }
            C18319g<e> c18319g = this.f58903b;
            C18319g<e> c18319g2 = messagetype.f58905a;
            c18319g.getClass();
            int i10 = 0;
            while (true) {
                int size = c18319g2.f58896a.f58943b.size();
                c18332t = c18319g2.f58896a;
                if (i10 >= size) {
                    break;
                }
                c18319g.m24410h(c18332t.f58943b.get(i10));
                i10++;
            }
            Iterator<Map.Entry<Object, Object>> it = c18332t.m24442c().iterator();
            while (it.hasNext()) {
                c18319g.m24410h((Map.Entry) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: ej.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements C18319g.b<e> {

        /* JADX INFO: renamed from: a */
        public final int f58908a;

        /* JADX INFO: renamed from: b */
        public final EnumC18336x f58909b;

        /* JADX INFO: renamed from: c */
        public final boolean f58910c;

        public e(int i10, EnumC18336x enumC18336x, boolean z10) {
            this.f58908a = i10;
            this.f58909b = enumC18336x;
            this.f58910c = z10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f58908a - ((e) obj).f58908a;
        }

        @Override // p626ej.C18319g.b
        public final int getNumber() {
            return this.f58908a;
        }

        @Override // p626ej.C18319g.b
        /* JADX INFO: renamed from: h */
        public final EnumC18337y mo24412h() {
            return this.f58909b.m24447a();
        }

        @Override // p626ej.C18319g.b
        /* JADX INFO: renamed from: i */
        public final boolean mo24413i() {
            return this.f58910c;
        }

        @Override // p626ej.C18319g.b
        /* JADX INFO: renamed from: j */
        public final EnumC18336x mo24414j() {
            return this.f58909b;
        }

        @Override // p626ej.C18319g.b
        /* JADX INFO: renamed from: k */
        public final boolean mo24415k() {
            return false;
        }

        @Override // p626ej.C18319g.b
        /* JADX INFO: renamed from: m */
        public final b mo24416m(InterfaceC18328p.a aVar, InterfaceC18328p interfaceC18328p) {
            return ((b) aVar).mo10464e((AbstractC18320h) interfaceC18328p);
        }
    }

    /* JADX INFO: renamed from: ej.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f<ContainingType extends InterfaceC18328p, Type> {

        /* JADX INFO: renamed from: a */
        public final d f58911a;

        /* JADX INFO: renamed from: b */
        public final Type f58912b;

        /* JADX INFO: renamed from: c */
        public final AbstractC18320h f58913c;

        /* JADX INFO: renamed from: d */
        public final e f58914d;

        /* JADX INFO: renamed from: e */
        public final Method f58915e;

        /* JADX WARN: Multi-variable type inference failed */
        public f(d dVar, Object obj, AbstractC18320h abstractC18320h, e eVar, Class cls) {
            if (dVar == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.f58909b == EnumC18336x.MESSAGE && abstractC18320h == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f58911a = dVar;
            this.f58912b = obj;
            this.f58913c = abstractC18320h;
            this.f58914d = eVar;
            if (!C18321i.a.class.isAssignableFrom(cls)) {
                this.f58915e = null;
                return;
            }
            try {
                this.f58915e = cls.getMethod("valueOf", Integer.TYPE);
            } catch (NoSuchMethodException e10) {
                String name = cls.getName();
                throw new RuntimeException(C1365k.m2299c(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e10);
            }
        }

        /* JADX INFO: renamed from: a */
        public final Object m24428a(Object obj) {
            if (this.f58914d.f58909b.m24447a() != EnumC18337y.ENUM) {
                return obj;
            }
            try {
                return this.f58915e.invoke(null, (Integer) obj);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }

        /* JADX INFO: renamed from: b */
        public final Object m24429b(Object obj) {
            return this.f58914d.f58909b.m24447a() == EnumC18337y.ENUM ? Integer.valueOf(((C18321i.a) obj).getNumber()) : obj;
        }
    }

    /* JADX INFO: renamed from: b */
    public static f m24417b(d dVar, AbstractC18320h abstractC18320h, int i10, EnumC18336x enumC18336x, Class cls) {
        return new f(dVar, Collections.EMPTY_LIST, abstractC18320h, new e(i10, enumC18336x, true), cls);
    }

    /* JADX INFO: renamed from: c */
    public static f m24418c(d dVar, Serializable serializable, AbstractC18320h abstractC18320h, int i10, EnumC18336x enumC18336x, Class cls) {
        return new f(dVar, serializable, abstractC18320h, new e(i10, enumC18336x, false), cls);
    }

    /* JADX INFO: renamed from: ej.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends d<MessageType>> extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: a */
        public final C18319g<e> f58905a;

        /* JADX INFO: renamed from: ej.h$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a {

            /* JADX INFO: renamed from: a */
            public final Iterator<Map.Entry<e, Object>> f58906a;

            /* JADX INFO: renamed from: b */
            public Map.Entry<e, Object> f58907b;

            public a(d dVar) {
                Iterator<Map.Entry<e, Object>> it;
                C18319g<e> c18319g = dVar.f58905a;
                boolean z10 = c18319g.f58898c;
                C18332t c18332t = c18319g.f58896a;
                if (z10) {
                    Iterator<Map.Entry<K, Object>> it2 = ((C18333u.d) c18332t.entrySet()).iterator();
                    C18323k.b bVar = new C18323k.b();
                    bVar.f58919a = it2;
                    it = bVar;
                } else {
                    it = ((C18333u.d) c18332t.entrySet()).iterator();
                }
                this.f58906a = it;
                if (it.hasNext()) {
                    this.f58907b = it.next();
                }
            }

            /* JADX INFO: renamed from: a */
            public final void m24427a(int i10, C18317e c18317e) throws IOException {
                while (true) {
                    Map.Entry<e, Object> entry = this.f58907b;
                    if (entry == null || entry.getKey().f58908a >= i10) {
                        return;
                    }
                    e key = this.f58907b.getKey();
                    Object value = this.f58907b.getValue();
                    C18319g c18319g = C18319g.f58895d;
                    EnumC18336x enumC18336x = key.f58909b;
                    int i11 = key.f58908a;
                    if (key.f58910c) {
                        Iterator it = ((List) value).iterator();
                        while (it.hasNext()) {
                            C18319g.m24405l(c18317e, enumC18336x, i11, it.next());
                        }
                    } else if (value instanceof C18323k) {
                        C18319g.m24405l(c18317e, enumC18336x, i11, ((C18323k) value).m24431a());
                    } else {
                        C18319g.m24405l(c18317e, enumC18336x, i11, value);
                    }
                    Iterator<Map.Entry<e, Object>> it2 = this.f58906a;
                    if (it2.hasNext()) {
                        this.f58907b = it2.next();
                    } else {
                        this.f58907b = null;
                    }
                }
            }
        }

        public d() {
            this.f58905a = new C18319g<>();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m24420d() {
            int i10 = 0;
            while (true) {
                C18332t c18332t = this.f58905a.f58896a;
                if (i10 >= c18332t.f58943b.size()) {
                    Iterator<Map.Entry<Object, Object>> it = c18332t.m24442c().iterator();
                    while (it.hasNext()) {
                        if (!C18319g.m24402f(it.next())) {
                            break;
                        }
                    }
                    return true;
                }
                if (!C18319g.m24402f(c18332t.f58943b.get(i10))) {
                    break;
                }
                i10++;
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public final int m24421e() {
            C18332t c18332t;
            int i10 = 0;
            int iM24401d = 0;
            while (true) {
                c18332t = this.f58905a.f58896a;
                if (i10 >= c18332t.f58943b.size()) {
                    break;
                }
                C18333u<K, V>.b bVar = c18332t.f58943b.get(i10);
                iM24401d += C18319g.m24401d((C18319g.b) bVar.getKey(), bVar.getValue());
                i10++;
            }
            for (Map.Entry<Object, Object> entry : c18332t.m24442c()) {
                iM24401d += C18319g.m24401d((C18319g.b) entry.getKey(), entry.getValue());
            }
            return iM24401d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [Type, java.util.ArrayList] */
        /* JADX INFO: renamed from: f */
        public final <Type> Type m24422f(f<MessageType, Type> fVar) {
            m24426j(fVar);
            C18319g<e> c18319g = this.f58905a;
            e eVar = fVar.f58914d;
            Type type = (Type) c18319g.m24408e(eVar);
            if (type == null) {
                return fVar.f58912b;
            }
            if (!eVar.f58910c) {
                return (Type) fVar.m24428a(type);
            }
            if (eVar.f58909b.m24447a() != EnumC18337y.ENUM) {
                return type;
            }
            ?? r10 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r10.add(fVar.m24428a(it.next()));
            }
            return r10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: g */
        public final <Type> boolean m24423g(f<MessageType, Type> fVar) {
            m24426j(fVar);
            C18319g<e> c18319g = this.f58905a;
            c18319g.getClass();
            e eVar = fVar.f58914d;
            if (eVar.f58910c) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return c18319g.f58896a.get(eVar) != null;
        }

        /* JADX INFO: renamed from: h */
        public final void m24424h() {
            this.f58905a.m24409g();
        }

        /* JADX WARN: Code duplicated, block: B:4:0x001d  */
        /* JADX INFO: renamed from: i */
        public final boolean m24425i(C18316d c18316d, C18317e c18317e, C18318f c18318f, int i10) throws IOException {
            boolean z10;
            boolean z11;
            Object objBuild;
            InterfaceC18328p interfaceC18328p;
            InterfaceC18328p defaultInstanceForType = getDefaultInstanceForType();
            int i11 = i10 & 7;
            c18318f.getClass();
            f<?, ?> fVar = c18318f.f58892a.get(new C18318f.a(i10 >>> 3, defaultInstanceForType));
            if (fVar == null) {
                z11 = false;
                z10 = true;
            } else {
                e eVar = fVar.f58914d;
                EnumC18336x enumC18336x = eVar.f58909b;
                C18319g c18319g = C18319g.f58895d;
                if (i11 == enumC18336x.m24448e()) {
                    z10 = false;
                    z11 = false;
                } else if (eVar.f58910c && eVar.f58909b.mo24449g() && i11 == 2) {
                    z10 = false;
                    z11 = true;
                } else {
                    z11 = false;
                    z10 = true;
                }
            }
            if (z10) {
                return c18316d.m24372q(i10, c18317e);
            }
            InterfaceC18328p.a aVarNewBuilderForType = null;
            C18319g<e> c18319g2 = this.f58905a;
            if (z11) {
                int iM24359d = c18316d.m24359d(c18316d.m24366k());
                e eVar2 = fVar.f58914d;
                if (eVar2.f58909b != EnumC18336x.ENUM) {
                    while (c18316d.m24357b() > 0) {
                        c18319g2.m24406a(eVar2, C18319g.m24403i(c18316d, eVar2.f58909b));
                    }
                } else if (c18316d.m24357b() > 0) {
                    c18316d.m24366k();
                    throw null;
                }
                c18316d.m24358c(iM24359d);
                return true;
            }
            int i12 = a.f58901a[fVar.f58914d.f58909b.m24447a().ordinal()];
            e eVar3 = fVar.f58914d;
            if (i12 == 1) {
                if (!eVar3.f58910c && (interfaceC18328p = (InterfaceC18328p) c18319g2.m24408e(eVar3)) != null) {
                    aVarNewBuilderForType = interfaceC18328p.toBuilder();
                }
                if (aVarNewBuilderForType == null) {
                    aVarNewBuilderForType = fVar.f58913c.newBuilderForType();
                }
                if (eVar3.f58909b == EnumC18336x.GROUP) {
                    int i13 = c18316d.f58886i;
                    if (i13 >= 64) {
                        throw new C18322j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    c18316d.f58886i = i13 + 1;
                    aVarNewBuilderForType.mo10463d0(c18316d, c18318f);
                    c18316d.m24356a((eVar3.f58908a << 3) | 4);
                    c18316d.f58886i--;
                } else {
                    int iM24366k = c18316d.m24366k();
                    if (c18316d.f58886i >= 64) {
                        throw new C18322j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    int iM24359d2 = c18316d.m24359d(iM24366k);
                    c18316d.f58886i++;
                    aVarNewBuilderForType.mo10463d0(c18316d, c18318f);
                    c18316d.m24356a(0);
                    c18316d.f58886i--;
                    c18316d.m24358c(iM24359d2);
                }
                objBuild = aVarNewBuilderForType.build();
            } else {
                if (i12 == 2) {
                    c18316d.m24366k();
                    eVar3.getClass();
                    throw null;
                }
                objBuild = C18319g.m24403i(c18316d, eVar3.f58909b);
            }
            if (eVar3.f58910c) {
                c18319g2.m24406a(eVar3, fVar.m24429b(objBuild));
                return true;
            }
            c18319g2.m24411j(eVar3, fVar.m24429b(objBuild));
            return true;
        }

        /* JADX INFO: renamed from: j */
        public final void m24426j(f<MessageType, ?> fVar) {
            if (fVar.f58911a != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public d(c<MessageType, ?> cVar) {
            cVar.f58903b.m24409g();
            cVar.f58904c = false;
            this.f58905a = cVar.f58903b;
        }
    }
}
