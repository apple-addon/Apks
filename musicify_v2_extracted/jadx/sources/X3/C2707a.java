package X3;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: renamed from: X3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2707a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f25576a = ByteBuffer.allocateDirect(500);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D3.h.d f25577b;

    public final void a(ArrayList arrayList) {
        D3.h.d dVar;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (((D3.h.c) arrayList.get(i10)).f2624a == 1) {
                try {
                    dVar = new D3.h.d((D3.h.c) arrayList.get(i10));
                } catch (D3.h.b unused) {
                    dVar = null;
                }
                this.f25577b = dVar;
            }
        }
    }
}
