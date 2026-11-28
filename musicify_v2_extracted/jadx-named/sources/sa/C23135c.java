package sa;

import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: sa.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23135c implements Iterator<byte[]>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23136d f77234a;

    public C23135c(C23136d c23136d) {
        this.f77234a = c23136d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C23136d c23136d = this.f77234a;
        Pair pairM29439b = c23136d.m29439b();
        int iIntValue = ((Number) pairM29439b.getSecond()).intValue() + ((Number) pairM29439b.getFirst()).intValue();
        boolean z10 = iIntValue != 0 && ((ArrayList) c23136d.f77236b).size() >= iIntValue;
        Object first = pairM29439b.getFirst();
        Object second = pairM29439b.getSecond();
        ((ArrayList) c23136d.f77236b).size();
        Objects.toString(first);
        Objects.toString(second);
        return z10;
    }

    @Override // java.util.Iterator
    public final byte[] next() {
        byte[] bArr;
        C23136d c23136d = this.f77234a;
        Pair pairM29439b = c23136d.m29439b();
        int iIntValue = ((Number) pairM29439b.getFirst()).intValue();
        int iIntValue2 = ((Number) pairM29439b.getSecond()).intValue();
        int i10 = iIntValue + iIntValue2;
        ((ArrayList) c23136d.f77236b).size();
        if (i10 == 0 || ((ArrayList) c23136d.f77236b).size() < i10) {
            bArr = null;
        } else {
            List listSubList = ((ArrayList) c23136d.f77236b).subList(iIntValue2, i10);
            c23136d.f77236b = C10083v.m14428O0(C10083v.m14440V((ArrayList) c23136d.f77236b, i10));
            List list = listSubList;
            C19981l.m26525g(list, "<this>");
            bArr = new byte[list.size()];
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                bArr[i11] = ((Number) it.next()).byteValue();
                i11++;
            }
        }
        if (bArr != null) {
            return bArr;
        }
        throw new RuntimeException("Out of bounds");
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
