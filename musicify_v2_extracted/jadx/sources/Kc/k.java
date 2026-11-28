package Kc;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<DataType> f10841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends Ic.k<DataType, ResourceType>> f10842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Wc.c<ResourceType, Transcode> f10843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fd.a.c f10844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10845e;

    public k(Class cls, Class cls2, Class cls3, List list, Wc.c cVar, fd.a.c cVar2) {
        this.f10841a = cls;
        this.f10842b = list;
        this.f10843c = cVar;
        this.f10844d = cVar2;
        this.f10845e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final v a(int i10, int i11, Ic.i iVar, j.b bVar, com.bumptech.glide.load.data.e eVar) throws q {
        v vVarA;
        Ic.m mVar;
        Ic.c cVarB;
        boolean z10;
        Ic.f fVar;
        fd.a.c cVar = this.f10844d;
        List<Throwable> list = (List) cVar.a();
        try {
            v<ResourceType> vVarB = b(eVar, i10, i11, iVar, list);
            cVar.b(list);
            j jVar = j.this;
            jVar.getClass();
            Class<?> cls = vVarB.get().getClass();
            Ic.a aVar = Ic.a.RESOURCE_DISK_CACHE;
            Ic.a aVar2 = bVar.f10833a;
            i<R> iVar2 = jVar.f10811a;
            Ic.l lVarA = null;
            if (aVar2 != aVar) {
                Ic.m mVarE = iVar2.e((Class<Z>) cls);
                mVar = mVarE;
                vVarA = mVarE.a(jVar.f10825h, vVarB, jVar.f10828x, jVar.f10829y);
            } else {
                vVarA = vVarB;
                mVar = null;
            }
            if (!vVarB.equals(vVarA)) {
                vVarB.b();
            }
            if (iVar2.f10785c.a().f52382d.a(vVarA.c()) != null) {
                com.bumptech.glide.h hVarA = iVar2.f10785c.a();
                hVarA.getClass();
                lVarA = hVarA.f52382d.a(vVarA.c());
                if (lVarA == null) {
                    throw new com.bumptech.glide.h.d(vVarA.c());
                }
                cVarB = lVarA.b(jVar.f10801L);
            } else {
                cVarB = Ic.c.NONE;
            }
            Ic.l lVar = lVarA;
            Ic.f fVar2 = jVar.f10809Y;
            ArrayList arrayListB = iVar2.b();
            int size = arrayListB.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    z10 = false;
                    break;
                }
                if (((Oc.r.a) arrayListB.get(i12)).f14973a.equals(fVar2)) {
                    z10 = true;
                    break;
                }
                i12++;
            }
            Object obj = vVarA;
            if (jVar.f10800H.d(!z10, aVar2, cVarB)) {
                if (lVar == null) {
                    throw new com.bumptech.glide.h.d(vVarA.get().getClass());
                }
                int i13 = j.a.f10832c[cVarB.ordinal()];
                if (i13 == 1) {
                    fVar = new f(jVar.f10809Y, jVar.f10826j);
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Unknown strategy: " + cVarB);
                    }
                    fVar = new x(iVar2.f10785c.f52367a, jVar.f10809Y, jVar.f10826j, jVar.f10828x, jVar.f10829y, mVar, cls, jVar.f10801L);
                }
                u<Z> uVar = (u) u.f10933e.a();
                uVar.f10937d = false;
                uVar.f10936c = true;
                uVar.f10935b = vVarA;
                j.c<?> cVar2 = jVar.f10821f;
                cVar2.f10835a = fVar;
                cVar2.f10836b = lVar;
                cVar2.f10837c = uVar;
                obj = uVar;
            }
            return this.f10843c.b(obj, iVar);
        } catch (Throwable th2) {
            cVar.b(list);
            throw th2;
        }
    }

    public final v<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, Ic.i iVar, List<Throwable> list) throws q {
        List<? extends Ic.k<DataType, ResourceType>> list2 = this.f10842b;
        int size = list2.size();
        v<ResourceType> vVarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            Ic.k<DataType, ResourceType> kVar = list2.get(i12);
            try {
                if (kVar.a(eVar.a(), iVar)) {
                    vVarB = kVar.b(eVar.a(), i10, i11, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(kVar);
                }
                list.add(e10);
            }
            if (vVarB != null) {
                break;
            }
        }
        if (vVarB != null) {
            return vVarB;
        }
        throw new q(this.f10845e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f10841a + ", decoders=" + this.f10842b + ", transcoder=" + this.f10843c + '}';
    }
}
