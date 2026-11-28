package p225Kc;

import com.bumptech.glide.C16269e;
import com.bumptech.glide.C16272h;
import com.bumptech.glide.EnumC16271g;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p108F.C1199a;
import p163Hd.C1938a;
import p183Ic.C2364i;
import p183Ic.InterfaceC2359d;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2368m;
import p306Oc.InterfaceC4461r;
import p348Qc.C4785b;
import p530Zc.C8268a;
import p622ed.C18269b;

/* JADX INFO: renamed from: Kc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3268i<Transcode> {

    /* JADX INFO: renamed from: a */
    public final ArrayList f10905a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f10906b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public C16269e f10907c;

    /* JADX INFO: renamed from: d */
    public Object f10908d;

    /* JADX INFO: renamed from: e */
    public int f10909e;

    /* JADX INFO: renamed from: f */
    public int f10910f;

    /* JADX INFO: renamed from: g */
    public Class<?> f10911g;

    /* JADX INFO: renamed from: h */
    public C3272m.c f10912h;

    /* JADX INFO: renamed from: i */
    public C2364i f10913i;

    /* JADX INFO: renamed from: j */
    public C18269b f10914j;

    /* JADX INFO: renamed from: k */
    public Class<Transcode> f10915k;

    /* JADX INFO: renamed from: l */
    public boolean f10916l;

    /* JADX INFO: renamed from: m */
    public boolean f10917m;

    /* JADX INFO: renamed from: n */
    public InterfaceC2361f f10918n;

    /* JADX INFO: renamed from: o */
    public EnumC16271g f10919o;

    /* JADX INFO: renamed from: p */
    public AbstractC3271l f10920p;

    /* JADX INFO: renamed from: q */
    public boolean f10921q;

    /* JADX INFO: renamed from: r */
    public boolean f10922r;

    /* JADX INFO: renamed from: a */
    public final ArrayList m5122a() {
        boolean z10 = this.f10917m;
        ArrayList arrayList = this.f10906b;
        if (!z10) {
            this.f10917m = true;
            arrayList.clear();
            ArrayList arrayListM5123b = m5123b();
            int size = arrayListM5123b.size();
            for (int i10 = 0; i10 < size; i10++) {
                InterfaceC4461r.a aVar = (InterfaceC4461r.a) arrayListM5123b.get(i10);
                if (!arrayList.contains(aVar.f15162a)) {
                    arrayList.add(aVar.f15162a);
                }
                int i11 = 0;
                while (true) {
                    List<InterfaceC2361f> list = aVar.f15163b;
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

    /* JADX INFO: renamed from: b */
    public final ArrayList m5123b() {
        boolean z10 = this.f10916l;
        ArrayList arrayList = this.f10905a;
        if (!z10) {
            this.f10916l = true;
            arrayList.clear();
            List listM20102f = this.f10907c.m20096a().m20102f(this.f10908d);
            int size = listM20102f.size();
            for (int i10 = 0; i10 < size; i10++) {
                InterfaceC4461r.a aVarMo6760b = ((InterfaceC4461r) listM20102f.get(i10)).mo6760b(this.f10908d, this.f10909e, this.f10910f, this.f10913i);
                if (aVarMo6760b != null) {
                    arrayList.add(aVarMo6760b);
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
    /* JADX INFO: renamed from: c */
    public final <Data> p225Kc.C3279t<Data, ?, Transcode> m5124c(java.lang.Class<Data> r17) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p225Kc.C3268i.m5124c(java.lang.Class):Kc.t");
    }

    /* JADX INFO: renamed from: d */
    public final <X> InterfaceC2359d<X> m5125d(X x10) throws C16272h.e {
        InterfaceC2359d<X> interfaceC2359d;
        C8268a c8268a = this.f10907c.m20096a().f53795b;
        Class<?> cls = x10.getClass();
        synchronized (c8268a) {
            for (C8268a.a aVar : c8268a.f28718a) {
                if (aVar.f28719a.isAssignableFrom(cls)) {
                    interfaceC2359d = (InterfaceC2359d<X>) aVar.f28720b;
                }
            }
            interfaceC2359d = null;
        }
        if (interfaceC2359d != null) {
            return interfaceC2359d;
        }
        throw new C16272h.e(C1938a.m3233c(x10.getClass(), "Failed to find source encoder for data class: "));
    }

    /* JADX INFO: renamed from: e */
    public final <Z> InterfaceC2368m<Z> m5126e(Class<Z> cls) {
        InterfaceC2368m<Z> interfaceC2368m = (InterfaceC2368m) this.f10914j.get(cls);
        if (interfaceC2368m == null) {
            for (Map.Entry entry : (C1199a.a) this.f10914j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    interfaceC2368m = (InterfaceC2368m) entry.getValue();
                    break;
                }
            }
        }
        if (interfaceC2368m != null) {
            return interfaceC2368m;
        }
        if (!this.f10914j.isEmpty() || !this.f10921q) {
            return C4785b.f16015b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
