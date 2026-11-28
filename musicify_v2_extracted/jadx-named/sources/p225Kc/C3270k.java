package p225Kc;

import android.util.Log;
import com.bumptech.glide.C16272h;
import com.bumptech.glide.load.data.InterfaceC16286e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p183Ic.EnumC2358c;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2366k;
import p183Ic.InterfaceC2367l;
import p183Ic.InterfaceC2368m;
import p306Oc.InterfaceC4461r;
import p470Wc.InterfaceC7466c;
import p642fd.C18455a;

/* JADX INFO: renamed from: Kc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3270k<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a */
    public final Class<DataType> f10965a;

    /* JADX INFO: renamed from: b */
    public final List<? extends InterfaceC2366k<DataType, ResourceType>> f10966b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7466c<ResourceType, Transcode> f10967c;

    /* JADX INFO: renamed from: d */
    public final C18455a.c f10968d;

    /* JADX INFO: renamed from: e */
    public final String f10969e;

    public C3270k(Class cls, Class cls2, Class cls3, List list, InterfaceC7466c interfaceC7466c, C18455a.c cVar) {
        this.f10965a = cls;
        this.f10966b = list;
        this.f10967c = interfaceC7466c;
        this.f10968d = cVar;
        this.f10969e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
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
    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v m5140a(int i10, int i11, C2364i c2364i, RunnableC3269j.b bVar, InterfaceC16286e interfaceC16286e) throws C3276q {
        InterfaceC3281v interfaceC3281vMo3730a;
        InterfaceC2368m interfaceC2368m;
        EnumC2358c enumC2358cMo2929b;
        boolean z10;
        InterfaceC2361f c3265f;
        C18455a.c cVar = this.f10968d;
        List<Throwable> list = (List) cVar.m24594a();
        try {
            InterfaceC3281v<ResourceType> interfaceC3281vM5141b = m5141b(interfaceC16286e, i10, i11, c2364i, list);
            cVar.m24595b(list);
            RunnableC3269j runnableC3269j = RunnableC3269j.this;
            runnableC3269j.getClass();
            Class<?> cls = interfaceC3281vM5141b.get().getClass();
            EnumC2356a enumC2356a = EnumC2356a.RESOURCE_DISK_CACHE;
            EnumC2356a enumC2356a2 = bVar.f10957a;
            C3268i<R> c3268i = runnableC3269j.f10934a;
            InterfaceC2367l interfaceC2367lM10810a = null;
            if (enumC2356a2 != enumC2356a) {
                InterfaceC2368m interfaceC2368mM5126e = c3268i.m5126e((Class<Z>) cls);
                interfaceC2368m = interfaceC2368mM5126e;
                interfaceC3281vMo3730a = interfaceC2368mM5126e.mo3730a(runnableC3269j.f10948h, interfaceC3281vM5141b, runnableC3269j.f10952x, runnableC3269j.f10953y);
            } else {
                interfaceC3281vMo3730a = interfaceC3281vM5141b;
                interfaceC2368m = null;
            }
            if (!interfaceC3281vM5141b.equals(interfaceC3281vMo3730a)) {
                interfaceC3281vM5141b.mo5162b();
            }
            if (c3268i.f10907c.m20096a().f53797d.m10810a(interfaceC3281vMo3730a.mo5163c()) != null) {
                C16272h c16272hM20096a = c3268i.f10907c.m20096a();
                c16272hM20096a.getClass();
                interfaceC2367lM10810a = c16272hM20096a.f53797d.m10810a(interfaceC3281vMo3730a.mo5163c());
                if (interfaceC2367lM10810a == null) {
                    throw new C16272h.d(interfaceC3281vMo3730a.mo5163c());
                }
                enumC2358cMo2929b = interfaceC2367lM10810a.mo2929b(runnableC3269j.f10924L);
            } else {
                enumC2358cMo2929b = EnumC2358c.NONE;
            }
            InterfaceC2367l interfaceC2367l = interfaceC2367lM10810a;
            InterfaceC2361f interfaceC2361f = runnableC3269j.f10932Y;
            ArrayList arrayListM5123b = c3268i.m5123b();
            int size = arrayListM5123b.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    z10 = false;
                    break;
                }
                if (((InterfaceC4461r.a) arrayListM5123b.get(i12)).f15162a.equals(interfaceC2361f)) {
                    z10 = true;
                    break;
                }
                i12++;
            }
            Object obj = interfaceC3281vMo3730a;
            if (runnableC3269j.f10923H.mo5145d(!z10, enumC2356a2, enumC2358cMo2929b)) {
                if (interfaceC2367l == null) {
                    throw new C16272h.d(interfaceC3281vMo3730a.get().getClass());
                }
                int i13 = RunnableC3269j.a.f10956c[enumC2358cMo2929b.ordinal()];
                if (i13 == 1) {
                    c3265f = new C3265f(runnableC3269j.f10932Y, runnableC3269j.f10949j);
                } else {
                    if (i13 != 2) {
                        throw new IllegalArgumentException("Unknown strategy: " + enumC2358cMo2929b);
                    }
                    c3265f = new C3283x(c3268i.f10907c.f53782a, runnableC3269j.f10932Y, runnableC3269j.f10949j, runnableC3269j.f10952x, runnableC3269j.f10953y, interfaceC2368m, cls, runnableC3269j.f10924L);
                }
                C3280u<Z> c3280u = (C3280u) C3280u.f11058e.m24594a();
                c3280u.f11062d = false;
                c3280u.f11061c = true;
                c3280u.f11060b = interfaceC3281vMo3730a;
                RunnableC3269j.c<?> cVar2 = runnableC3269j.f10944f;
                cVar2.f10959a = c3265f;
                cVar2.f10960b = interfaceC2367l;
                cVar2.f10961c = c3280u;
                obj = c3280u;
            }
            return this.f10967c.mo2675b(obj, c2364i);
        } catch (Throwable th2) {
            cVar.m24595b(list);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<ResourceType> m5141b(InterfaceC16286e<DataType> interfaceC16286e, int i10, int i11, C2364i c2364i, List<Throwable> list) throws C3276q {
        List<? extends InterfaceC2366k<DataType, ResourceType>> list2 = this.f10966b;
        int size = list2.size();
        InterfaceC3281v<ResourceType> interfaceC3281vMo3735b = null;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC2366k<DataType, ResourceType> interfaceC2366k = list2.get(i12);
            try {
                if (interfaceC2366k.mo3734a(interfaceC16286e.mo8458a(), c2364i)) {
                    interfaceC3281vMo3735b = interfaceC2366k.mo3735b(interfaceC16286e.mo8458a(), i10, i11, c2364i);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(interfaceC2366k);
                }
                list.add(e10);
            }
            if (interfaceC3281vMo3735b != null) {
                break;
            }
        }
        if (interfaceC3281vMo3735b != null) {
            return interfaceC3281vMo3735b;
        }
        throw new C3276q(this.f10969e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f10965a + ", decoders=" + this.f10966b + ", transcoder=" + this.f10967c + '}';
    }
}
