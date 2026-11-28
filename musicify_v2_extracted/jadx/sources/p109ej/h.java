package p109ej;

import F9.k;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends p109ej.a implements Serializable {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57380a;

        static {
            int[] iArr = new int[y.values().length];
            f57380a = iArr;
            try {
                iArr[y.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57380a[y.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends h, BuilderType extends b> extends p109ej.a.AbstractC0676a<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p109ej.c f57381a = p109ej.c.f57350a;

        @Override // 
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public abstract BuilderType e(MessageType messagetype);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g<e> f57382b = g.f57374d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f57383c;

        public final void f(MessageType messagetype) {
            t tVar;
            if (!this.f57383c) {
                this.f57382b = this.f57382b.clone();
                this.f57383c = true;
            }
            g<e> gVar = this.f57382b;
            g<e> gVar2 = messagetype.f57384a;
            gVar.getClass();
            int i10 = 0;
            while (true) {
                int size = gVar2.f57375a.f57422b.size();
                tVar = gVar2.f57375a;
                if (i10 >= size) {
                    break;
                }
                gVar.h(tVar.f57422b.get(i10));
                i10++;
            }
            Iterator<Map.Entry<Object, Object>> it = tVar.c().iterator();
            while (it.hasNext()) {
                gVar.h((Map.Entry) it.next());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements g.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f57388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f57389c;

        public e(int i10, x xVar, boolean z10) {
            this.f57387a = i10;
            this.f57388b = xVar;
            this.f57389c = z10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f57387a - ((e) obj).f57387a;
        }

        @Override // ej.g.b
        public final int getNumber() {
            return this.f57387a;
        }

        @Override // ej.g.b
        public final y h() {
            return this.f57388b.a();
        }

        @Override // ej.g.b
        public final boolean i() {
            return this.f57389c;
        }

        @Override // ej.g.b
        public final x j() {
            return this.f57388b;
        }

        @Override // ej.g.b
        public final boolean k() {
            return false;
        }

        @Override // ej.g.b
        public final b m(p.a aVar, p pVar) {
            return ((b) aVar).e((h) pVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f<ContainingType extends p, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f57390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f57391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f57392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final e f57393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Method f57394e;

        /* JADX WARN: Multi-variable type inference failed */
        public f(d dVar, Object obj, h hVar, e eVar, Class cls) {
            if (dVar == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.f57388b == x.MESSAGE && hVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f57390a = dVar;
            this.f57391b = obj;
            this.f57392c = hVar;
            this.f57393d = eVar;
            if (!i.a.class.isAssignableFrom(cls)) {
                this.f57394e = null;
                return;
            }
            try {
                this.f57394e = cls.getMethod("valueOf", Integer.TYPE);
            } catch (NoSuchMethodException e10) {
                String name = cls.getName();
                throw new RuntimeException(k.c(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e10);
            }
        }

        public final Object a(Object obj) {
            if (this.f57393d.f57388b.a() != y.ENUM) {
                return obj;
            }
            try {
                return this.f57394e.invoke(null, (Integer) obj);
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

        public final Object b(Object obj) {
            return this.f57393d.f57388b.a() == y.ENUM ? Integer.valueOf(((i.a) obj).getNumber()) : obj;
        }
    }

    public static f b(d dVar, h hVar, int i10, x xVar, Class cls) {
        return new f(dVar, Collections.EMPTY_LIST, hVar, new e(i10, xVar, true), cls);
    }

    public static f c(d dVar, Serializable serializable, h hVar, int i10, x xVar, Class cls) {
        return new f(dVar, serializable, hVar, new e(i10, xVar, false), cls);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends d<MessageType>> extends h implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g<e> f57384a;

        /* JADX INFO: compiled from: MusicApp */
        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<e, Object>> f57385a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Map.Entry<e, Object> f57386b;

            public a(d dVar) {
                Iterator<Map.Entry<e, Object>> it;
                g<e> gVar = dVar.f57384a;
                boolean z10 = gVar.f57377c;
                t tVar = gVar.f57375a;
                if (z10) {
                    Iterator<Map.Entry<K, Object>> it2 = ((u.d) tVar.entrySet()).iterator();
                    k.b bVar = new k.b();
                    bVar.f57398a = it2;
                    it = bVar;
                } else {
                    it = ((u.d) tVar.entrySet()).iterator();
                }
                this.f57385a = it;
                if (it.hasNext()) {
                    this.f57386b = it.next();
                }
            }

            public final void a(int i10, p109ej.e eVar) throws IOException {
                while (true) {
                    Map.Entry<e, Object> entry = this.f57386b;
                    if (entry == null || entry.getKey().f57387a >= i10) {
                        return;
                    }
                    e key = this.f57386b.getKey();
                    Object value = this.f57386b.getValue();
                    g gVar = g.f57374d;
                    x xVar = key.f57388b;
                    int i11 = key.f57387a;
                    if (key.f57389c) {
                        Iterator it = ((List) value).iterator();
                        while (it.hasNext()) {
                            g.l(eVar, xVar, i11, it.next());
                        }
                    } else if (value instanceof k) {
                        g.l(eVar, xVar, i11, ((k) value).a());
                    } else {
                        g.l(eVar, xVar, i11, value);
                    }
                    Iterator<Map.Entry<e, Object>> it2 = this.f57385a;
                    if (it2.hasNext()) {
                        this.f57386b = it2.next();
                    } else {
                        this.f57386b = null;
                    }
                }
            }
        }

        public d() {
            this.f57384a = new g<>();
        }

        public final boolean d() {
            int i10 = 0;
            while (true) {
                t tVar = this.f57384a.f57375a;
                if (i10 >= tVar.f57422b.size()) {
                    Iterator<Map.Entry<Object, Object>> it = tVar.c().iterator();
                    while (it.hasNext()) {
                        if (!g.f(it.next())) {
                            break;
                        }
                    }
                    return true;
                }
                if (!g.f(tVar.f57422b.get(i10))) {
                    break;
                }
                i10++;
            }
            return false;
        }

        public final int e() {
            t tVar;
            int i10 = 0;
            int iD = 0;
            while (true) {
                tVar = this.f57384a.f57375a;
                if (i10 >= tVar.f57422b.size()) {
                    break;
                }
                u<K, V>.b bVar = tVar.f57422b.get(i10);
                iD += g.d((g.b) bVar.getKey(), bVar.getValue());
                i10++;
            }
            for (Map.Entry<Object, Object> entry : tVar.c()) {
                iD += g.d((g.b) entry.getKey(), entry.getValue());
            }
            return iD;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [Type, java.util.ArrayList] */
        public final <Type> Type f(f<MessageType, Type> fVar) {
            j(fVar);
            g<e> gVar = this.f57384a;
            e eVar = fVar.f57393d;
            Type type = (Type) gVar.e(eVar);
            if (type == null) {
                return fVar.f57391b;
            }
            if (!eVar.f57389c) {
                return (Type) fVar.a(type);
            }
            if (eVar.f57388b.a() != y.ENUM) {
                return type;
            }
            ?? r10 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r10.add(fVar.a(it.next()));
            }
            return r10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean g(f<MessageType, Type> fVar) {
            j(fVar);
            g<e> gVar = this.f57384a;
            gVar.getClass();
            e eVar = fVar.f57393d;
            if (eVar.f57389c) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return gVar.f57375a.get(eVar) != null;
        }

        public final void h() {
            this.f57384a.g();
        }

        /* JADX WARN: Code duplicated, block: B:4:0x001d  */
        public final boolean i(p109ej.d dVar, p109ej.e eVar, p109ej.f fVar, int i10) throws IOException {
            boolean z10;
            boolean z11;
            Object objBuild;
            p pVar;
            p defaultInstanceForType = getDefaultInstanceForType();
            int i11 = i10 & 7;
            fVar.getClass();
            f<?, ?> fVar2 = fVar.f57371a.get(new ej.f.a(i10 >>> 3, defaultInstanceForType));
            if (fVar2 == null) {
                z11 = false;
                z10 = true;
            } else {
                e eVar2 = fVar2.f57393d;
                x xVar = eVar2.f57388b;
                g gVar = g.f57374d;
                if (i11 == xVar.e()) {
                    z10 = false;
                    z11 = false;
                } else if (eVar2.f57389c && eVar2.f57388b.g() && i11 == 2) {
                    z10 = false;
                    z11 = true;
                } else {
                    z11 = false;
                    z10 = true;
                }
            }
            if (z10) {
                return dVar.q(i10, eVar);
            }
            p.a aVarNewBuilderForType = null;
            g<e> gVar2 = this.f57384a;
            if (z11) {
                int iD = dVar.d(dVar.k());
                e eVar3 = fVar2.f57393d;
                if (eVar3.f57388b != x.ENUM) {
                    while (dVar.b() > 0) {
                        gVar2.a(eVar3, g.i(dVar, eVar3.f57388b));
                    }
                } else if (dVar.b() > 0) {
                    dVar.k();
                    throw null;
                }
                dVar.c(iD);
                return true;
            }
            int i12 = a.f57380a[fVar2.f57393d.f57388b.a().ordinal()];
            e eVar4 = fVar2.f57393d;
            if (i12 == 1) {
                if (!eVar4.f57389c && (pVar = (p) gVar2.e(eVar4)) != null) {
                    aVarNewBuilderForType = pVar.toBuilder();
                }
                if (aVarNewBuilderForType == null) {
                    aVarNewBuilderForType = fVar2.f57392c.newBuilderForType();
                }
                if (eVar4.f57388b == x.GROUP) {
                    int i13 = dVar.f57365i;
                    if (i13 >= 64) {
                        throw new j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    dVar.f57365i = i13 + 1;
                    aVarNewBuilderForType.d0(dVar, fVar);
                    dVar.a((eVar4.f57387a << 3) | 4);
                    dVar.f57365i--;
                } else {
                    int iK = dVar.k();
                    if (dVar.f57365i >= 64) {
                        throw new j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    int iD2 = dVar.d(iK);
                    dVar.f57365i++;
                    aVarNewBuilderForType.d0(dVar, fVar);
                    dVar.a(0);
                    dVar.f57365i--;
                    dVar.c(iD2);
                }
                objBuild = aVarNewBuilderForType.build();
            } else {
                if (i12 == 2) {
                    dVar.k();
                    eVar4.getClass();
                    throw null;
                }
                objBuild = g.i(dVar, eVar4.f57388b);
            }
            if (eVar4.f57389c) {
                gVar2.a(eVar4, fVar2.b(objBuild));
                return true;
            }
            gVar2.j(eVar4, fVar2.b(objBuild));
            return true;
        }

        public final void j(f<MessageType, ?> fVar) {
            if (fVar.f57390a != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public d(c<MessageType, ?> cVar) {
            cVar.f57382b.g();
            cVar.f57383c = false;
            this.f57384a = cVar.f57382b;
        }
    }
}
