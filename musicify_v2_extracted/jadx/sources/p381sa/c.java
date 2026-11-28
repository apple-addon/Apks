package p381sa;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.v;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Iterator<byte[]>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f75502a;

    public c(d dVar) {
        this.f75502a = dVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        d dVar = this.f75502a;
        Pair pairB = dVar.b();
        int iIntValue = ((Number) pairB.getSecond()).intValue() + ((Number) pairB.getFirst()).intValue();
        boolean z10 = iIntValue != 0 && ((ArrayList) dVar.f75504b).size() >= iIntValue;
        Object first = pairB.getFirst();
        Object second = pairB.getSecond();
        ((ArrayList) dVar.f75504b).size();
        Objects.toString(first);
        Objects.toString(second);
        return z10;
    }

    @Override // java.util.Iterator
    public final byte[] next() {
        byte[] bArr;
        d dVar = this.f75502a;
        Pair pairB = dVar.b();
        int iIntValue = ((Number) pairB.getFirst()).intValue();
        int iIntValue2 = ((Number) pairB.getSecond()).intValue();
        int i10 = iIntValue + iIntValue2;
        ((ArrayList) dVar.f75504b).size();
        if (i10 == 0 || ((ArrayList) dVar.f75504b).size() < i10) {
            bArr = null;
        } else {
            List listSubList = ((ArrayList) dVar.f75504b).subList(iIntValue2, i10);
            dVar.f75504b = v.O0(v.V((ArrayList) dVar.f75504b, i10));
            List list = listSubList;
            l.g(list, "<this>");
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
