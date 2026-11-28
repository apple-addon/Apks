package p152h;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p171i.a;
import p215k2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f58963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f58964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Object, Object> f58965c;

    public g(e eVar, String str, a<Object, Object> aVar) {
        this.f58963a = eVar;
        this.f58964b = str;
        this.f58965c = aVar;
    }

    @Override // p152h.c
    public final void a(Object obj, d.a aVar) {
        e eVar = this.f58963a;
        LinkedHashMap linkedHashMap = eVar.f58952b;
        String str = this.f58964b;
        Object obj2 = linkedHashMap.get(str);
        a<Object, Object> aVar2 = this.f58965c;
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
}
