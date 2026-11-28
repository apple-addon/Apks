package p106Ei;

import bi.C10056H;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Map;
import p960xj.InterfaceC25196g;

/* JADX INFO: renamed from: Ei.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1109E<Type extends InterfaceC25196g> extends AbstractC1153l0<Type> {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3407a;

    /* JADX INFO: renamed from: b */
    public final Map<C18167f, Type> f3408b;

    public C1109E(ArrayList arrayList) {
        this.f3407a = arrayList;
        Map<C18167f, Type> mapM14330y = C10056H.m14330y(arrayList);
        if (mapM14330y.size() != arrayList.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f3408b = mapM14330y;
    }

    @Override // p106Ei.AbstractC1153l0
    /* JADX INFO: renamed from: a */
    public final boolean mo1821a(C18167f c18167f) {
        return this.f3408b.containsKey(c18167f);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f3407a + ')';
    }
}
