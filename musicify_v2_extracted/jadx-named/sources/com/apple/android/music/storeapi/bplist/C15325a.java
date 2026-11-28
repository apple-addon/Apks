package com.apple.android.music.storeapi.bplist;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15325a {

    /* JADX INFO: renamed from: b */
    public static final c f51925b = new c();

    /* JADX INFO: renamed from: c */
    public static final d f51926c = new d();

    /* JADX INFO: renamed from: a */
    public final ArrayList f51927a;

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int[] f51928a;

        public a(int i10) {
            this.f51928a = new int[i10];
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArrayMarker\n{");
            int i10 = 0;
            while (true) {
                int[] iArr = this.f51928a;
                if (i10 >= iArr.length) {
                    sb2.append("}");
                    return sb2.toString();
                }
                sb2.append(iArr[i10] + " ");
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int[] f51929a;

        /* JADX INFO: renamed from: b */
        public final int[] f51930b;

        public b(int i10) {
            this.f51929a = new int[i10];
            this.f51930b = new int[i10];
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DictionaryMarker\n{");
            int i10 = 0;
            while (true) {
                int[] iArr = this.f51929a;
                if (i10 >= iArr.length) {
                    sb2.append("}");
                    return sb2.toString();
                }
                sb2.append("[" + iArr[i10] + ":" + this.f51930b[i10] + "], ");
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final int[] f51931a;

        public e(int i10) {
            this.f51931a = new int[i10];
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SetMarker\n{");
            int i10 = 0;
            while (true) {
                int[] iArr = this.f51931a;
                if (i10 >= iArr.length) {
                    sb2.append("}");
                    return sb2.toString();
                }
                sb2.append(iArr[i10] + " ");
                i10++;
            }
        }
    }

    public C15325a() {
        this.f51927a = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public static void m19186b(int i10, Object obj, String str, StringBuilder sb2) {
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
                m19186b(i10 + 1, list.get(i11), i11 + ": ", sb2);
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
                m19186b(i10 + 1, array[i11], i11 + ": ", sb2);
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
            m19186b(i13, entry.getKey(), "key: ", sb2);
            m19186b(i13, entry.getValue(), "value: ", sb2);
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m19187a(Object obj) {
        this.f51927a.add(obj);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("bplist\n");
        ArrayList arrayList = this.f51927a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            m19186b(0, arrayList.get(i10), null, sb2);
        }
        return sb2.toString();
    }

    public C15325a(int i10) {
        this.f51927a = new ArrayList(1);
    }
}
