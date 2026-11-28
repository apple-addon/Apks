package p753lh;

import java.util.ArrayList;

/* JADX INFO: renamed from: lh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20395g {

    /* JADX INFO: renamed from: d */
    public static final ArrayList f66155d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public Object f66156a;

    /* JADX INFO: renamed from: b */
    public C20400l f66157b;

    /* JADX INFO: renamed from: c */
    public C20395g f66158c;

    /* JADX INFO: renamed from: a */
    public static C20395g m26874a(C20400l c20400l, Object obj) {
        ArrayList arrayList = f66155d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size <= 0) {
                    C20395g c20395g = new C20395g();
                    c20395g.f66156a = obj;
                    c20395g.f66157b = c20400l;
                    return c20395g;
                }
                C20395g c20395g2 = (C20395g) arrayList.remove(size - 1);
                c20395g2.f66156a = obj;
                c20395g2.f66157b = c20400l;
                c20395g2.f66158c = null;
                return c20395g2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
