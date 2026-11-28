package p661h;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p681i.AbstractC19021a;
import p725k2.C19644d;

/* JADX INFO: renamed from: h.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18838g extends AbstractC18834c<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18836e f60523a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f60524b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC19021a<Object, Object> f60525c;

    public C18838g(AbstractC18836e abstractC18836e, String str, AbstractC19021a<Object, Object> abstractC19021a) {
        this.f60523a = abstractC18836e;
        this.f60524b = str;
        this.f60525c = abstractC19021a;
    }

    @Override // p661h.AbstractC18834c
    /* JADX INFO: renamed from: a */
    public final void mo12333a(Object obj, C19644d.a aVar) {
        AbstractC18836e abstractC18836e = this.f60523a;
        LinkedHashMap linkedHashMap = abstractC18836e.f60512b;
        String str = this.f60524b;
        Object obj2 = linkedHashMap.get(str);
        AbstractC19021a<Object, Object> abstractC19021a = this.f60525c;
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
}
