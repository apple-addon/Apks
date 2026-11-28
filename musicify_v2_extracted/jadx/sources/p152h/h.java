package p152h;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p171i.a;
import p215k2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f58966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f58967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Object, Object> f58968c;

    public h(e eVar, String str, a<Object, Object> aVar) {
        this.f58966a = eVar;
        this.f58967b = str;
        this.f58968c = aVar;
    }

    @Override // p152h.c
    public final void a(Object obj, d.a aVar) {
        e eVar = this.f58966a;
        LinkedHashMap linkedHashMap = eVar.f58952b;
        String str = this.f58967b;
        Object obj2 = linkedHashMap.get(str);
        a<Object, Object> aVar2 = this.f58968c;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int iIntValue = ((Number) obj2).intValue();
        ArrayList arrayList = eVar.f58954d;
        arrayList.add(str);
        try {
            eVar.b(iIntValue, aVar2, obj, aVar);
        } catch (Exception e10) {
            arrayList.remove(str);
            throw e10;
        }
    }

    public final void b() {
        this.f58966a.f(this.f58967b);
    }
}
