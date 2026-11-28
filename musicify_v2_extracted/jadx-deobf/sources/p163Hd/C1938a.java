package p163Hd;

import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.crypto.tink.shaded.protobuf.AbstractC17752k;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0875g;
import p112F3.C1255m;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p249Lg.C3533a;
import p360R3.C4994q;
import p360R3.C4997t;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6770J;
import p434Uf.AbstractC6800h;
import p434Uf.C6803i0;
import p434Uf.C6813n0;
import p434Uf.InterfaceC6797f0;
import p883tb.C23313f;
import p910v5.AbstractC23659p;

/* JADX INFO: renamed from: Hd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1938a implements C0549w.a, InterfaceC0540o, InterfaceC6463e, InterfaceC0875g, AbstractC23659p.e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6279a;

    public /* synthetic */ C1938a(int i10) {
        this.f6279a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static int m3231a(int i10, int i11, int i12, int i13) {
        return AbstractC17752k.m22867t1(i10) + i11 + i12 + i13;
    }

    /* JADX INFO: renamed from: b */
    public static Gson m3232b(C23313f c23313f, String str) {
        C19981l.m26525g(c23313f, str);
        return new Gson();
    }

    /* JADX INFO: renamed from: c */
    public static String m3233c(Class cls, String str) {
        return str + cls;
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m3234d(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static HashMap m3235f(Class cls, C3533a.a aVar) {
        HashMap map = new HashMap();
        map.put(cls, aVar);
        return map;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).mo4109g0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        switch (this.f6279a) {
            case 3:
                Collection collection = (Collection) obj;
                int i10 = AbstractC6770J.f22987d;
                if (collection instanceof AbstractC6770J) {
                    AbstractC6770J abstractC6770J = (AbstractC6770J) collection;
                    if (!abstractC6770J.mo9109q()) {
                        return abstractC6770J;
                    }
                }
                boolean z10 = collection instanceof InterfaceC6797f0;
                int size = z10 ? ((InterfaceC6797f0) collection).mo9145e0().size() : 11;
                AbstractC6770J.b bVar = new AbstractC6770J.b();
                bVar.f22994b = false;
                C6803i0<E> c6803i0 = new C6803i0<>();
                c6803i0.m9193e(size);
                bVar.f22993a = c6803i0;
                Objects.requireNonNull(c6803i0);
                if (z10) {
                    InterfaceC6797f0 interfaceC6797f0 = (InterfaceC6797f0) collection;
                    C6803i0 c6803i1 = interfaceC6797f0 instanceof C6813n0 ? ((C6813n0) interfaceC6797f0).f23132e : interfaceC6797f0 instanceof AbstractC6800h ? ((AbstractC6800h) interfaceC6797f0).f23078c : null;
                    if (c6803i1 != null) {
                        C6803i0<E> c6803i2 = bVar.f22993a;
                        c6803i2.m9189a(Math.max(c6803i2.f23087c, c6803i1.f23087c));
                        int i11 = c6803i1.f23087c == 0 ? -1 : 0;
                        while (i11 >= 0) {
                            C1255m.m2205s(i11, c6803i1.f23087c);
                            bVar.m9149c(c6803i1.m9191c(i11), c6803i1.f23085a[i11]);
                            i11++;
                            if (i11 >= c6803i1.f23087c) {
                                i11 = -1;
                            }
                        }
                    } else {
                        Set setEntrySet = interfaceC6797f0.entrySet();
                        C6803i0<E> c6803i3 = bVar.f22993a;
                        c6803i3.m9189a(Math.max(c6803i3.f23087c, setEntrySet.size()));
                        for (InterfaceC6797f0.a aVar : interfaceC6797f0.entrySet()) {
                            bVar.m9149c(aVar.getCount(), aVar.mo9183a());
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        bVar.mo9116a(it.next());
                    }
                }
                Objects.requireNonNull(bVar.f22993a);
                if (bVar.f22993a.f23087c == 0) {
                    int i12 = AbstractC6770J.f22987d;
                    return C6813n0.f23131h;
                }
                bVar.f22994b = true;
                return new C6813n0(bVar.f22993a);
            default:
                return LibraryPrimaryViewModel.lambda$loadEntirePageContent$7((Throwable) obj);
        }
    }

    @Override // p910v5.AbstractC23659p.e
    /* JADX INFO: renamed from: e */
    public void mo136e(AbstractC23659p.d dVar, AbstractC23659p abstractC23659p) {
        dVar.mo29992d();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C1938a(InterfaceC2489b.a aVar, C4994q c4994q, C4997t c4997t) {
        this.f6279a = 1;
    }
}
