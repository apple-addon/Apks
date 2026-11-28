package p138g6;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<b.a, ArrayList<a>> f58645a = new LinkedHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58646b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<Bitmap> f58648b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<String, Object> f58649c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58650d;

        public a(int i10, WeakReference<Bitmap> weakReference, Map<String, ? extends Object> map, int i11) {
            this.f58647a = i10;
            this.f58648b = weakReference;
            this.f58649c = map;
            this.f58650d = i11;
        }
    }

    @Override // p138g6.h
    public final synchronized void a(int i10) {
        if (i10 >= 10 && i10 != 20) {
            d();
        }
    }

    @Override // p138g6.h
    public final synchronized b.C0694b b(b.a aVar) {
        try {
            ArrayList<a> arrayList = this.f58645a.get(aVar);
            b.C0694b c0694b = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = arrayList.get(i10);
                Bitmap bitmap = aVar2.f58648b.get();
                b.C0694b c0694b2 = bitmap != null ? new b.C0694b(bitmap, aVar2.f58649c) : null;
                if (c0694b2 != null) {
                    c0694b = c0694b2;
                    break;
                }
            }
            int i11 = this.f58646b;
            this.f58646b = i11 + 1;
            if (i11 >= 10) {
                d();
            }
            return c0694b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p138g6.h
    public final synchronized void c(b.a aVar, Bitmap bitmap, Map<String, ? extends Object> map, int i10) {
        try {
            LinkedHashMap<b.a, ArrayList<a>> linkedHashMap = this.f58645a;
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
                if (i10 >= aVar3.f58650d) {
                    if (aVar3.f58647a != iIdentityHashCode || aVar3.f58648b.get() != bitmap) {
                        arrayList2.add(i11, aVar2);
                        break;
                    } else {
                        arrayList2.set(i11, aVar2);
                        break;
                    }
                }
                i11++;
            }
            int i12 = this.f58646b;
            this.f58646b = i12 + 1;
            if (i12 >= 10) {
                d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void d() {
        WeakReference<Bitmap> weakReference;
        this.f58646b = 0;
        Iterator<ArrayList<a>> it = this.f58645a.values().iterator();
        while (it.hasNext()) {
            ArrayList<a> next = it.next();
            if (next.size() <= 1) {
                a aVar = (a) v.d0(next);
                if (((aVar == null || (weakReference = aVar.f58648b) == null) ? null : weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = next.size();
                int i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    int i12 = i11 - i10;
                    if (next.get(i12).f58648b.get() == null) {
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
