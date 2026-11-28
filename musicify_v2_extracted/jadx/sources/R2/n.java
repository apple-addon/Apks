package R2;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<S2.a> f16473d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f16475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f16476c = 0;

    public n(l lVar, int i10) {
        this.f16475b = lVar;
        this.f16474a = i10;
    }

    public final int a(int i10) {
        S2.a aVarB = b();
        int iA = aVarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = aVarB.f19099b;
        int i11 = iA + aVarB.f19098a;
        return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
    }

    public final S2.a b() {
        ThreadLocal<S2.a> threadLocal = f16473d;
        S2.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new S2.a();
            threadLocal.set(aVar);
        }
        S2.b bVar = this.f16475b.f16463a;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i10 = iA + bVar.f19098a;
            int i11 = (this.f16474a * 4) + bVar.f19099b.getInt(i10) + i10 + 4;
            int i12 = bVar.f19099b.getInt(i11) + i11;
            ByteBuffer byteBuffer = bVar.f19099b;
            aVar.f19099b = byteBuffer;
            if (byteBuffer != null) {
                aVar.f19098a = i12;
                int i13 = i12 - byteBuffer.getInt(i12);
                aVar.f19100c = i13;
                aVar.f19101d = aVar.f19099b.getShort(i13);
                return aVar;
            }
            aVar.f19098a = 0;
            aVar.f19100c = 0;
            aVar.f19101d = 0;
        }
        return aVar;
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        S2.a aVarB = b();
        int iA = aVarB.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? aVarB.f19099b.getInt(iA + aVarB.f19098a) : 0));
        sb2.append(", codepoints:");
        S2.a aVarB2 = b();
        int iA2 = aVarB2.a(16);
        if (iA2 != 0) {
            int i11 = iA2 + aVarB2.f19098a;
            i10 = aVarB2.f19099b.getInt(aVarB2.f19099b.getInt(i11) + i11);
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(Integer.toHexString(a(i12)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
