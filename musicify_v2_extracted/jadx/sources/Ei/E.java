package Ei;

import java.util.ArrayList;
import java.util.Map;
import p484xj.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E<Type extends p484xj.g> extends l0<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<p087dj.f, Type> f3400b;

    public E(ArrayList arrayList) {
        this.f3399a = arrayList;
        Map<p087dj.f, Type> mapY = p042bi.H.y(arrayList);
        if (mapY.size() != arrayList.size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f3400b = mapY;
    }

    @Override // Ei.l0
    public final boolean a(p087dj.f fVar) {
        return this.f3400b.containsKey(fVar);
    }

    public final String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f3399a + ')';
    }
}
