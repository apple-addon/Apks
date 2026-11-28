package p248lh;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f64509d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f64510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f64511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f64512c;

    public static g a(l lVar, Object obj) {
        ArrayList arrayList = f64509d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    g gVar = new g();
                    gVar.f64510a = obj;
                    gVar.f64511b = lVar;
                    return gVar;
                }
                g gVar2 = (g) arrayList.remove(size - 1);
                gVar2.f64510a = obj;
                gVar2.f64511b = lVar;
                gVar2.f64512c = null;
                return gVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
