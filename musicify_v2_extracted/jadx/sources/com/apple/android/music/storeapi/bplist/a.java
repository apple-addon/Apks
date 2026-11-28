package com.apple.android.music.storeapi.bplist;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f50554b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f50555c = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f50556a;

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0612a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f50557a;

        public C0612a(int i10) {
            this.f50557a = new int[i10];
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArrayMarker\n{");
            int i10 = 0;
            while (true) {
                int[] iArr = this.f50557a;
                if (i10 >= iArr.length) {
                    sb2.append("}");
                    return sb2.toString();
                }
                sb2.append(iArr[i10] + " ");
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f50558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f50559b;

        public b(int i10) {
            this.f50558a = new int[i10];
            this.f50559b = new int[i10];
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DictionaryMarker\n{");
            int i10 = 0;
            while (true) {
                int[] iArr = this.f50558a;
                if (i10 >= iArr.length) {
                    sb2.append("}");
                    return sb2.toString();
                }
                sb2.append("[" + iArr[i10] + ":" + this.f50559b[i10] + "], ");
                i10++;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f50560a;

        public e(int i10) {
            this.f50560a = new int[i10];
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SetMarker\n{");
            int i10 = 0;
            while (true) {
                int[] iArr = this.f50560a;
                if (i10 >= iArr.length) {
                    sb2.append("}");
                    return sb2.toString();
                }
                sb2.append(iArr[i10] + " ");
                i10++;
            }
        }
    }

    public a() {
        this.f50556a = new ArrayList();
    }

    public static void b(int i10, Object obj, String str, StringBuilder sb2) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append("  ");
        }
        if (str != null && !str.isEmpty()) {
            sb2.append(str);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            sb2.append("List[" + size + "]\n");
            while (i11 < size) {
                b(i10 + 1, list.get(i11), i11 + ": ", sb2);
                i11++;
            }
            return;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            int size2 = set.size();
            sb2.append("Set[" + size2 + "]\n");
            Object[] array = set.toArray();
            while (i11 < size2) {
                b(i10 + 1, array[i11], i11 + ": ", sb2);
                i11++;
            }
            return;
        }
        if (!(obj instanceof Map)) {
            sb2.append(obj.toString());
            sb2.append("\n");
            return;
        }
        Map map = (Map) obj;
        int size3 = map.size();
        sb2.append("Map[" + size3 + "]\n");
        Object[] array2 = map.entrySet().toArray();
        while (i11 < size3) {
            Map.Entry entry = (Map.Entry) array2[i11];
            int i13 = i10 + 1;
            b(i13, entry.getKey(), "key: ", sb2);
            b(i13, entry.getValue(), "value: ", sb2);
            i11++;
        }
    }

    public final void a(Object obj) {
        this.f50556a.add(obj);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("bplist\n");
        ArrayList arrayList = this.f50556a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(0, arrayList.get(i10), null, sb2);
        }
        return sb2.toString();
    }

    public a(int i10) {
        this.f50556a = new ArrayList(1);
    }
}
