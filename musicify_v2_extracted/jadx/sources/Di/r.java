package Di;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ni.E;
import V0.C2541g;
import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2950b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f2949a = i10;
        this.f2950b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, java.util.Map] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10;
        Object next;
        Object obj2 = this.f2950b;
        switch (this.f2949a) {
            case 0:
                InterfaceC1069b interfaceC1069b = (InterfaceC1069b) obj;
                if (interfaceC1069b.getKind() == InterfaceC1069b.a.DECLARATION) {
                    ((t) obj2).getClass();
                    InterfaceC1078k interfaceC1078kD = interfaceC1069b.d();
                    kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String str = c.f2901a;
                    if (c.f2910j.containsKey(p151gj.h.g((InterfaceC1072e) interfaceC1078kD))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                p087dj.c cVar = (p087dj.c) obj;
                kotlin.jvm.internal.l.d(cVar);
                ?? r11 = ((E) obj2).f13488b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : r11.entrySet()) {
                    p087dj.c packageName = (p087dj.c) entry.getKey();
                    if (!cVar.equals(packageName)) {
                        kotlin.jvm.internal.l.g(packageName, "packageName");
                        if (kotlin.jvm.internal.l.c(cVar.f56897a.c() ? null : cVar.b(), packageName)) {
                        }
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                if (linkedHashMap.isEmpty()) {
                    linkedHashMap = null;
                }
                if (linkedHashMap == null) {
                    return null;
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int length = p087dj.e.a((p087dj.c) ((Map.Entry) next).getKey(), cVar).f56897a.f56900a.length();
                        do {
                            Object next2 = it.next();
                            int length2 = p087dj.e.a((p087dj.c) ((Map.Entry) next2).getKey(), cVar).f56897a.f56900a.length();
                            if (length > length2) {
                                next = next2;
                                length = length2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry2 = (Map.Entry) next;
                if (entry2 != null) {
                    return entry2.getValue();
                }
                return null;
            case 2:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                X0.e.U0(record, new C2541g((Bitmap) obj2), 0L, 0.0f, null, 0, 62);
                return Unit.f62964a;
        }
    }
}
