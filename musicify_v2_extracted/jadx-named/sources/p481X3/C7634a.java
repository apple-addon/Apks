package p481X3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p069D3.C0780h;

/* JADX INFO: renamed from: X3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7634a {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f25921a = ByteBuffer.allocateDirect(500);

    /* JADX INFO: renamed from: b */
    public C0780h.d f25922b;

    /* JADX INFO: renamed from: a */
    public final void m10137a(ArrayList arrayList) {
        C0780h.d dVar;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((C0780h.c) arrayList.get(i10)).f2625a == 1) {
                try {
                    dVar = new C0780h.d((C0780h.c) arrayList.get(i10));
                } catch (C0780h.b unused) {
                    dVar = null;
                }
                this.f25922b = dVar;
            }
        }
    }
}
