package p084Di;

import android.graphics.Bitmap;
import dj.C18164c;
import dj.C18166e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p291Ni.C4006E;
import p438V0.C6992g;
import p478X0.InterfaceC7568e;
import p659gj.C18789h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Di.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0895r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2952a;

    /* JADX INFO: renamed from: b */
    public final Object f2953b;

    public /* synthetic */ C0895r(Object obj, int i10) {
        this.f2952a = i10;
        this.f2953b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, java.util.Map] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        Object next;
        Object obj2 = this.f2953b;
        switch (this.f2952a) {
            case 0:
                InterfaceC1132b interfaceC1132b = (InterfaceC1132b) obj;
                if (interfaceC1132b.getKind() == InterfaceC1132b.a.DECLARATION) {
                    ((C0897t) obj2).getClass();
                    InterfaceC1150k interfaceC1150kMo1223d = interfaceC1132b.mo1223d();
                    C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    String str = C0880c.f2903a;
                    if (C0880c.f2912j.containsKey(C18789h.m24931g((InterfaceC1138e) interfaceC1150kMo1223d))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                C18164c c18164c = (C18164c) obj;
                C19981l.m26522d(c18164c);
                ?? r11 = ((C4006E) obj2).f13660b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : r11.entrySet()) {
                    C18164c packageName = (C18164c) entry.getKey();
                    if (!c18164c.equals(packageName)) {
                        C19981l.m26525g(packageName, "packageName");
                        if (C19981l.m26521c(c18164c.f58406a.m24175c() ? null : c18164c.m24169b(), packageName)) {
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
                        int length = C18166e.m24179a((C18164c) ((Map.Entry) next).getKey(), c18164c).f58406a.f58409a.length();
                        do {
                            Object next2 = it.next();
                            int length2 = C18166e.m24179a((C18164c) ((Map.Entry) next2).getKey(), c18164c).f58406a.f58409a.length();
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
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                InterfaceC7568e.m10041U0(record, new C6992g((Bitmap) obj2), 0L, 0.0f, null, 0, 62);
                return Unit.f64582a;
        }
    }
}
