package p654g6;

import android.graphics.Bitmap;
import bi.C10083v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: g6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18680f implements InterfaceC18682h {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap<InterfaceC18676b.a, ArrayList<a>> f60200a = new LinkedHashMap<>();

    /* JADX INFO: renamed from: b */
    public int f60201b;

    /* JADX INFO: renamed from: g6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f60202a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<Bitmap> f60203b;

        /* JADX INFO: renamed from: c */
        public final Map<String, Object> f60204c;

        /* JADX INFO: renamed from: d */
        public final int f60205d;

        public a(int i10, WeakReference<Bitmap> weakReference, Map<String, ? extends Object> map, int i11) {
            this.f60202a = i10;
            this.f60203b = weakReference;
            this.f60204c = map;
            this.f60205d = i11;
        }
    }

    @Override // p654g6.InterfaceC18682h
    /* JADX INFO: renamed from: a */
    public final synchronized void mo24809a(int i10) {
        if (i10 >= 10 && i10 != 20) {
            m24812d();
        }
    }

    @Override // p654g6.InterfaceC18682h
    /* JADX INFO: renamed from: b */
    public final synchronized InterfaceC18676b.b mo24810b(InterfaceC18676b.a aVar) {
        try {
            ArrayList<a> arrayList = this.f60200a.get(aVar);
            InterfaceC18676b.b bVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = arrayList.get(i10);
                Bitmap bitmap = aVar2.f60203b.get();
                InterfaceC18676b.b bVar2 = bitmap != null ? new InterfaceC18676b.b(bitmap, aVar2.f60204c) : null;
                if (bVar2 != null) {
                    bVar = bVar2;
                    break;
                }
            }
            int i11 = this.f60201b;
            this.f60201b = i11 + 1;
            if (i11 >= 10) {
                m24812d();
            }
            return bVar;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p654g6.InterfaceC18682h
    /* JADX INFO: renamed from: c */
    public final synchronized void mo24811c(InterfaceC18676b.a aVar, Bitmap bitmap, Map<String, ? extends Object> map, int i10) {
        try {
            LinkedHashMap<InterfaceC18676b.a, ArrayList<a>> linkedHashMap = this.f60200a;
            ArrayList<a> arrayList = linkedHashMap.get(aVar);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(aVar, arrayList);
            }
            ArrayList<a> arrayList2 = arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            a aVar2 = new a(iIdentityHashCode, new WeakReference(bitmap), map, i10);
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    arrayList2.add(aVar2);
                    break;
                }
                a aVar3 = arrayList2.get(i11);
                if (i10 >= aVar3.f60205d) {
                    if (aVar3.f60202a != iIdentityHashCode || aVar3.f60203b.get() != bitmap) {
                        arrayList2.add(i11, aVar2);
                        break;
                    } else {
                        arrayList2.set(i11, aVar2);
                        break;
                    }
                }
                i11++;
            }
            int i12 = this.f60201b;
            this.f60201b = i12 + 1;
            if (i12 >= 10) {
                m24812d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m24812d() {
        WeakReference<Bitmap> weakReference;
        this.f60201b = 0;
        Iterator<ArrayList<a>> it = this.f60200a.values().iterator();
        while (it.hasNext()) {
            ArrayList<a> next = it.next();
            if (next.size() <= 1) {
                a aVar = (a) C10083v.m14448d0(next);
                if (((aVar == null || (weakReference = aVar.f60203b) == null) ? null : weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = next.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (next.get(i12).f60203b.get() == null) {
                        next.remove(i12);
                        i10++;
                    }
                }
                if (next.isEmpty()) {
                    it.remove();
                }
            }
        }
    }
}
