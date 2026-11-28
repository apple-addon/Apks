package p758m2;

import java.io.Serializable;
import java.util.ArrayList;
import p151H0.C1845a;
import p151H0.C1846b;
import p984z0.InterfaceC25580f;

/* JADX INFO: renamed from: m2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20564f implements InterfaceC25580f {

    /* JADX INFO: renamed from: a */
    public final Object f66706a;

    /* JADX INFO: renamed from: b */
    public final Serializable f66707b;

    public C20564f(C1846b c1846b) {
        this.f66706a = c1846b;
        this.f66707b = new C1845a(0);
    }

    @Override // p984z0.InterfaceC25580f
    public void cancel() {
        if (((C1845a) this.f66707b).compareAndSet(1, 1)) {
            return;
        }
        ((C1846b) this.f66706a).invoke();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [float[], java.io.Serializable] */
    public C20564f(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f66706a = new int[size];
        this.f66707b = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            ((int[]) this.f66706a)[i10] = ((Integer) arrayList.get(i10)).intValue();
            ((float[]) this.f66707b)[i10] = ((Float) arrayList2.get(i10)).floatValue();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [float[], java.io.Serializable] */
    public C20564f(int i10, int i11) {
        this.f66706a = new int[]{i10, i11};
        this.f66707b = new float[]{0.0f, 1.0f};
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [float[], java.io.Serializable] */
    public C20564f(int i10, int i11, int i12) {
        this.f66706a = new int[]{i10, i11, i12};
        this.f66707b = new float[]{0.0f, 0.5f, 1.0f};
    }
}
