package p684i2;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import p108F.C1202b0;
import p780nd.C20797a;
import p922w2.C24288c;

/* JADX INFO: renamed from: i2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19084a {

    /* JADX INFO: renamed from: a */
    public final Object f61114a;

    /* JADX INFO: renamed from: b */
    public Object f61115b;

    /* JADX INFO: renamed from: c */
    public Object f61116c;

    /* JADX INFO: renamed from: d */
    public Object f61117d;

    public C19084a() {
        this.f61114a = new C24288c(10);
        this.f61115b = new C1202b0();
        this.f61116c = new ArrayList();
        this.f61117d = new HashSet();
    }

    /* JADX INFO: renamed from: a */
    public void m25300a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((C1202b0) this.f61115b).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                m25300a(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m25301b(byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f61116c;
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw new IllegalArgumentException("Trying to release buffer smaller than original");
        }
        this.f61116c = null;
        ((C20797a) this.f61114a).f67514a[3] = bArr;
    }

    public C19084a(C20797a c20797a, OutputStream outputStream) {
        this.f61114a = c20797a;
    }
}
