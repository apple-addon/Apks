package p133G3;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: G3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1498m implements InterfaceC1496k {

    /* JADX INFO: renamed from: c */
    public static final C1498m f4633c = new C1498m(Collections.EMPTY_MAP);

    /* JADX INFO: renamed from: a */
    public int f4634a;

    /* JADX INFO: renamed from: b */
    public final Map<String, byte[]> f4635b;

    public C1498m() {
        this(Collections.EMPTY_MAP);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2580c(Map<String, byte[]> map, Map<String, byte[]> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final C1498m m2581b(C1497l c1497l) {
        byte[] bytes;
        Map<String, byte[]> map = this.f4635b;
        HashMap map2 = new HashMap(map);
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(c1497l.f4632b));
        for (int i10 = 0; i10 < listUnmodifiableList.size(); i10++) {
            map2.remove(listUnmodifiableList.get(i10));
        }
        HashMap map3 = new HashMap(c1497l.f4631a);
        for (Map.Entry entry : map3.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        for (Map.Entry entry2 : Collections.unmodifiableMap(map3).entrySet()) {
            String str = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 instanceof Long) {
                bytes = ByteBuffer.allocate(8).putLong(((Long) value2).longValue()).array();
            } else if (value2 instanceof String) {
                bytes = ((String) value2).getBytes(StandardCharsets.UTF_8);
            } else {
                if (!(value2 instanceof byte[])) {
                    throw new IllegalArgumentException();
                }
                bytes = (byte[]) value2;
            }
            map2.put(str, bytes);
        }
        return m2580c(map, map2) ? this : new C1498m(map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1498m.class != obj.getClass()) {
            return false;
        }
        return m2580c(this.f4635b, ((C1498m) obj).f4635b);
    }

    public final int hashCode() {
        if (this.f4634a == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.f4635b.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.f4634a = iHashCode;
        }
        return this.f4634a;
    }

    public C1498m(Map<String, byte[]> map) {
        this.f4635b = Collections.unmodifiableMap(map);
    }
}
