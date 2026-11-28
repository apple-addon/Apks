package androidx.fragment.app;

import android.view.View;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p108F.C1199a;
import p910v5.C23651h;

/* JADX INFO: renamed from: androidx.fragment.app.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9001T {

    /* JADX INFO: renamed from: a */
    public static final C9002U f31465a = new C9002U();

    /* JADX INFO: renamed from: b */
    public static final AbstractC9006Y f31466b;

    static {
        AbstractC9006Y abstractC9006Y;
        try {
            abstractC9006Y = (AbstractC9006Y) C23651h.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            abstractC9006Y = null;
        }
        f31466b = abstractC9006Y;
    }

    /* JADX INFO: renamed from: a */
    public static final void m12271a(ComponentCallbacksC9028o inFragment, ComponentCallbacksC9028o outFragment, boolean z10, C1199a c1199a) {
        C19981l.m26525g(inFragment, "inFragment");
        C19981l.m26525g(outFragment, "outFragment");
        if ((z10 ? outFragment.getEnterTransitionCallback() : inFragment.getEnterTransitionCallback()) != null) {
            ArrayList arrayList = new ArrayList(c1199a.f3600c);
            Iterator it = ((C1199a.a) c1199a.entrySet()).iterator();
            while (it.hasNext()) {
                arrayList.add((View) ((Map.Entry) it.next()).getValue());
            }
            ArrayList arrayList2 = new ArrayList(c1199a.f3600c);
            Iterator it2 = ((C1199a.a) c1199a.entrySet()).iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it2.next()).getKey());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m12272b(C1199a<String, String> c1199a, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : (C1199a.a) c1199a.entrySet()) {
            if (C19981l.m26521c(entry.getValue(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) C10083v.m14448d0(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static final void m12273c(int i10, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i10);
        }
    }
}
