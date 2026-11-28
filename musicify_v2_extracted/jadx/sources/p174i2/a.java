package p174i2;

import F.b0;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import p448w2.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f59551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f59552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f59553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f59554d;

    public a() {
        this.f59551a = new c(10);
        this.f59552b = new b0();
        this.f59553c = new ArrayList();
        this.f59554d = new HashSet();
    }

    public void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((b0) this.f59552b).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                a(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public void b(byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f59553c;
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw new IllegalArgumentException("Trying to release buffer smaller than original");
        }
        this.f59553c = null;
        ((p282nd.a) this.f59551a).f65858a[3] = bArr;
    }

    public a(p282nd.a aVar, OutputStream outputStream) {
        this.f59551a = aVar;
    }
}
