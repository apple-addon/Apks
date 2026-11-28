package p661h;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p681i.AbstractC19021a;
import p725k2.C19644d;

/* JADX INFO: renamed from: h.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18839h extends AbstractC18834c<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18836e f60526a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f60527b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC19021a<Object, Object> f60528c;

    public C18839h(AbstractC18836e abstractC18836e, String str, AbstractC19021a<Object, Object> abstractC19021a) {
        this.f60526a = abstractC18836e;
        this.f60527b = str;
        this.f60528c = abstractC19021a;
    }

    @Override // p661h.AbstractC18834c
    /* JADX INFO: renamed from: a */
    public final void mo12333a(Object obj, C19644d.a aVar) {
        AbstractC18836e abstractC18836e = this.f60526a;
        LinkedHashMap linkedHashMap = abstractC18836e.f60512b;
        String str = this.f60527b;
        Object obj2 = linkedHashMap.get(str);
        AbstractC19021a<Object, Object> abstractC19021a = this.f60528c;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC19021a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        ArrayList arrayList = abstractC18836e.f60514d;
        arrayList.add(str);
        try {
            abstractC18836e.mo24218b(iIntValue, abstractC19021a, obj, aVar);
        } catch (Exception e10) {
            arrayList.remove(str);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m25086b() {
        this.f60526a.m25085f(this.f60527b);
    }
}
