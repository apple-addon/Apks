package p569bk;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10055G;
import bi.C10056H;
import bi.C10075n;
import bi.C10085x;
import dk.InterfaceC18177e;
import fk.AbstractC18539b;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p212K.C2962K0;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18341d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: bk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10095g<T> extends AbstractC18539b<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23815d<T> f36914a;

    /* JADX INFO: renamed from: b */
    public final List<? extends Annotation> f36915b;

    /* JADX INFO: renamed from: c */
    public final Object f36916c;

    /* JADX INFO: renamed from: d */
    public final Map<InterfaceC23815d<? extends T>, InterfaceC10091c<? extends T>> f36917d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f36918e;

    public C10095g() {
        throw null;
    }

    public C10095g(InterfaceC23815d baseClass, InterfaceC23815d[] interfaceC23815dArr, InterfaceC10091c[] interfaceC10091cArr, Annotation[] annotationArr) {
        C19981l.m26525g(baseClass, "baseClass");
        this.f36914a = baseClass;
        this.f36915b = C10085x.f36819a;
        this.f36916c = C8535l.m11030a(EnumC8536m.PUBLICATION, new C2962K0(this, 2));
        if (interfaceC23815dArr.length != interfaceC10091cArr.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + baseClass.mo26515i() + " should be marked @Serializable");
        }
        Map<InterfaceC23815d<? extends T>, InterfaceC10091c<? extends T>> mapM14330y = C10056H.m14330y(C10075n.m14385s0(interfaceC23815dArr, interfaceC10091cArr));
        this.f36917d = mapM14330y;
        Set<Map.Entry<InterfaceC23815d<? extends T>, InterfaceC10091c<? extends T>>> setEntrySet = mapM14330y.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String strMo24201h = ((InterfaceC10091c) entry.getValue()).getDescriptor().mo24201h();
            Object obj = linkedHashMap.get(strMo24201h);
            if (obj == null) {
                linkedHashMap.containsKey(strMo24201h);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + this.f36914a + "' have the same serial name '" + strMo24201h + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(strMo24201h, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C10055G.m14317n(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (InterfaceC10091c) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.f36918e = linkedHashMap2;
        this.f36915b = C20236f0.m26722d(annotationArr);
    }

    @Override // fk.AbstractC18539b
    /* JADX INFO: renamed from: a */
    public final InterfaceC10090b<T> mo14488a(InterfaceC18338a interfaceC18338a, String str) {
        InterfaceC10091c interfaceC10091c = (InterfaceC10091c) this.f36918e.get(str);
        return interfaceC10091c != null ? interfaceC10091c : interfaceC18338a.mo24450a().mo24112R0(str, mo14487c());
    }

    @Override // fk.AbstractC18539b
    /* JADX INFO: renamed from: b */
    public final InterfaceC10098j<T> mo14489b(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC10091c<? extends T> interfaceC10091cMo14489b = this.f36917d.get(C19965G.f64588a.mo26494b(value.getClass()));
        if (interfaceC10091cMo14489b == null) {
            interfaceC10091cMo14489b = super.mo14489b(encoder, value);
        }
        if (interfaceC10091cMo14489b != null) {
            return interfaceC10091cMo14489b;
        }
        return null;
    }

    @Override // fk.AbstractC18539b
    /* JADX INFO: renamed from: c */
    public final InterfaceC23815d<T> mo14487c() {
        return this.f36914a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return (InterfaceC18177e) this.f36916c.getValue();
    }
}
