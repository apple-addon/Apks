package Kc;

import F.C1093a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10783a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10784b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.e f10785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class<?> f10789g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m.c f10790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ic.i f10791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p103ed.b f10792j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Class<Transcode> f10793k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Ic.f f10795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.g f10796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l f10797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f10798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10799r;

    public final ArrayList a() {
        boolean z10 = this.f10794m;
        ArrayList arrayList = this.f10784b;
        if (!z10) {
            this.f10794m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i10 = 0; i10 < size; i10++) {
                Oc.r.a aVar = (Oc.r.a) arrayListB.get(i10);
                if (!arrayList.contains(aVar.f14973a)) {
                    arrayList.add(aVar.f14973a);
                }
                int i11 = 0;
                while (true) {
                    List<Ic.f> list = aVar.f14974b;
                    if (i11 < list.size()) {
                        if (!arrayList.contains(list.get(i11))) {
                            arrayList.add(list.get(i11));
                        }
                        i11++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z10 = this.l;
        ArrayList arrayList = this.f10783a;
        if (!z10) {
            this.l = true;
            arrayList.clear();
            List listF = this.f10785c.a().f(this.f10786d);
            int size = listF.size();
            for (int i10 = 0; i10 < size; i10++) {
                Oc.r.a aVarB = ((Oc.r) listF.get(i10)).b(this.f10786d, this.f10787e, this.f10788f, this.f10791i);
                if (aVarB != null) {
                    arrayList.add(aVarB);
                }
            }
        }
        return arrayList;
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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v16 Kc.t<?, ?, ?>
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final <Data> Kc.t<Data, ?, Transcode> c(java.lang.Class<Data> r17) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Kc.i.c(java.lang.Class):Kc.t");
    }

    public final <X> Ic.d<X> d(X x10) throws com.bumptech.glide.h.e {
        Ic.d<X> dVar;
        Zc.a aVar = this.f10785c.a().f52380b;
        Class<?> cls = x10.getClass();
        synchronized (aVar) {
            for (Zc.a.C0320a c0320a : aVar.f28315a) {
                if (c0320a.f28316a.isAssignableFrom(cls)) {
                    dVar = (Ic.d<X>) c0320a.f28317b;
                }
            }
            dVar = null;
        }
        if (dVar != null) {
            return dVar;
        }
        throw new com.bumptech.glide.h.e(Hd.a.c(x10.getClass(), "Failed to find source encoder for data class: "));
    }

    public final <Z> Ic.m<Z> e(Class<Z> cls) {
        Ic.m<Z> mVar = (Ic.m) this.f10792j.get(cls);
        if (mVar == null) {
            for (Map.Entry entry : (C1093a.C0045a) this.f10792j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (Ic.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f10792j.isEmpty() || !this.f10798q) {
            return Qc.b.f15819b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
