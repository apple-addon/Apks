package androidx.work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3633l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Landroidx/work/OverwritingInputMerger;", "LM5/l;", "<init>", "()V", "work-runtime_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OverwritingInputMerger extends AbstractC3633l {
    @Override // p258M5.AbstractC3633l
    /* JADX INFO: renamed from: a */
    public final C9553b mo5640a(ArrayList arrayList) {
        C9553b.a aVar = new C9553b.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map mapUnmodifiableMap = Collections.unmodifiableMap(((C9553b) it.next()).f34584a);
            C19981l.m26524f(mapUnmodifiableMap, "unmodifiableMap(...)");
            linkedHashMap.putAll(mapUnmodifiableMap);
        }
        aVar.m13929b(linkedHashMap);
        C9553b c9553b = new C9553b(aVar.f34585a);
        C9553b.b.m13932c(c9553b);
        return c9553b;
    }
}
