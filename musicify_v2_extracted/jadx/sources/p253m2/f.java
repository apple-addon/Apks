package p253m2;

import H0.a;
import H0.b;
import java.io.Serializable;
import java.util.ArrayList;
import p506z0.InterfaceC6968f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC6968f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f65055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f65056b;

    public f(b bVar) {
        this.f65055a = bVar;
        this.f65056b = new a(0);
    }

    @Override // p506z0.InterfaceC6968f
    public void cancel() {
        if (((a) this.f65056b).compareAndSet(1, 1)) {
            return;
        }
        ((b) this.f65055a).invoke();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [float[], java.io.Serializable] */
    public f(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f65055a = new int[size];
        this.f65056b = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            ((int[]) this.f65055a)[i10] = ((Integer) arrayList.get(i10)).intValue();
            ((float[]) this.f65056b)[i10] = ((Float) arrayList2.get(i10)).floatValue();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [float[], java.io.Serializable] */
    public f(int i10, int i11) {
        this.f65055a = new int[]{i10, i11};
        this.f65056b = new float[]{0.0f, 1.0f};
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [float[], java.io.Serializable] */
    public f(int i10, int i11, int i12) {
        this.f65055a = new int[]{i10, i11, i12};
        this.f65056b = new float[]{0.0f, 0.5f, 1.0f};
    }
}
