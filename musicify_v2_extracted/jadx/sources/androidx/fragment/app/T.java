package androidx.fragment.app;

import F.C1093a;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U f31004a = new U();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y f31005b;

    static {
        Y y10;
        try {
            y10 = (Y) p433v5.h.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            y10 = null;
        }
        f31005b = y10;
    }

    public static final void a(ComponentCallbacksC2867o inFragment, ComponentCallbacksC2867o outFragment, boolean z10, C1093a c1093a) {
        kotlin.jvm.internal.l.g(inFragment, "inFragment");
        kotlin.jvm.internal.l.g(outFragment, "outFragment");
        if ((z10 ? outFragment.getEnterTransitionCallback() : inFragment.getEnterTransitionCallback()) != null) {
            ArrayList arrayList = new ArrayList(c1093a.f3590c);
            Iterator it = ((C1093a.C0045a) c1093a.entrySet()).iterator();
            while (it.hasNext()) {
                arrayList.add((View) ((Map.Entry) it.next()).getValue());
            }
            ArrayList arrayList2 = new ArrayList(c1093a.f3590c);
            Iterator it2 = ((C1093a.C0045a) c1093a.entrySet()).iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
            }
        }
    }

    public static final String b(C1093a<String, String> c1093a, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : (C1093a.C0045a) c1093a.entrySet()) {
            if (kotlin.jvm.internal.l.c(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) p042bi.v.d0(arrayList);
    }

    public static final void c(int i10, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }
}
