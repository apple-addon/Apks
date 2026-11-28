package Hd;

import C3.C1004w;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J4.n4;
import R3.C1867q;
import R3.C1869t;
import Uf.AbstractC2482h;
import Uf.J;
import Uf.f0;
import Uf.i0;
import Uf.n0;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.google.crypto.tink.shaded.protobuf.AbstractC4860k;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements C1004w.a, InterfaceC0997o, Tf.e, Dh.g, v5.p.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6225a;

    public /* synthetic */ a(int i10) {
        this.f6225a = i10;
    }

    public static int a(int i10, int i11, int i12, int i13) {
        return AbstractC4860k.t1(i10) + i11 + i12 + i13;
    }

    public static Gson b(p400tb.f fVar, String str) {
        kotlin.jvm.internal.l.g(fVar, str);
        return new Gson();
    }

    public static String c(Class cls, String str) {
        return str + cls;
    }

    public static ArrayList d(JsonReader jsonReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        return arrayList;
    }

    public static HashMap f(Class cls, Lg.a.C0103a c0103a) {
        HashMap map = new HashMap();
        map.put(cls, c0103a);
        return map;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).g0();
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
    @Override // Tf.e
    public Object apply(Object obj) {
        switch (this.f6225a) {
            case 3:
                Collection collection = (Collection) obj;
                int i10 = J.f22695d;
                if (collection instanceof J) {
                    J j10 = (J) collection;
                    if (!j10.q()) {
                        return j10;
                    }
                }
                boolean z10 = collection instanceof f0;
                int size = z10 ? ((f0) collection).e0().size() : 11;
                J.b bVar = new J.b();
                bVar.f22702b = false;
                i0<E> i0Var = new i0<>();
                i0Var.e(size);
                bVar.f22701a = i0Var;
                Objects.requireNonNull(i0Var);
                if (z10) {
                    f0 f0Var = (f0) collection;
                    i0 i0Var2 = f0Var instanceof n0 ? ((n0) f0Var).f22840e : f0Var instanceof AbstractC2482h ? ((AbstractC2482h) f0Var).f22786c : null;
                    if (i0Var2 != null) {
                        i0<E> i0Var3 = bVar.f22701a;
                        i0Var3.a(Math.max(i0Var3.f22795c, i0Var2.f22795c));
                        int i11 = i0Var2.f22795c == 0 ? -1 : 0;
                        while (i11 >= 0) {
                            F3.m.s(i11, i0Var2.f22795c);
                            bVar.c(i0Var2.c(i11), i0Var2.f22793a[i11]);
                            i11++;
                            if (i11 >= i0Var2.f22795c) {
                                i11 = -1;
                            }
                        }
                    } else {
                        Set setEntrySet = f0Var.entrySet();
                        i0<E> i0Var4 = bVar.f22701a;
                        i0Var4.a(Math.max(i0Var4.f22795c, setEntrySet.size()));
                        for (f0.a aVar : f0Var.entrySet()) {
                            bVar.c(aVar.getCount(), aVar.a());
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        bVar.a(it.next());
                    }
                }
                Objects.requireNonNull(bVar.f22701a);
                if (bVar.f22701a.f22795c == 0) {
                    int i12 = J.f22695d;
                    return n0.f22839h;
                }
                bVar.f22702b = true;
                return new n0(bVar.f22701a);
            default:
                return LibraryPrimaryViewModel.lambda$loadEntirePageContent$7((Throwable) obj);
        }
    }

    @Override // v5.p.e
    public void e(v5.p.d dVar, p433v5.p pVar) {
        dVar.d();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ a(InterfaceC1328b.a aVar, C1867q c1867q, C1869t c1869t) {
        this.f6225a = 1;
    }
}
