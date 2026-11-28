package p359R2;

import java.nio.ByteBuffer;
import p380S2.C5724a;
import p380S2.C5725b;

/* JADX INFO: renamed from: R2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4954n {

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<C5724a> f16674d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public final int f16675a;

    /* JADX INFO: renamed from: b */
    public final C4952l f16676b;

    /* JADX INFO: renamed from: c */
    public volatile int f16677c = 0;

    public C4954n(C4952l c4952l, int i10) {
        this.f16676b = c4952l;
        this.f16675a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m7195a(int i10) {
        C5724a c5724aM7196b = m7196b();
        int iM8292a = c5724aM7196b.m8292a(16);
        if (iM8292a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = c5724aM7196b.f19344b;
        int i11 = iM8292a + c5724aM7196b.f19343a;
        return byteBuffer.getInt((i10 * 4) + byteBuffer.getInt(i11) + i11 + 4);
    }

    /* JADX INFO: renamed from: b */
    public final C5724a m7196b() {
        ThreadLocal<C5724a> threadLocal = f16674d;
        C5724a c5724a = threadLocal.get();
        if (c5724a == null) {
            c5724a = new C5724a();
            threadLocal.set(c5724a);
        }
        C5725b c5725b = this.f16676b.f16664a;
        int iM8292a = c5725b.m8292a(6);
        if (iM8292a != 0) {
            int i10 = iM8292a + c5725b.f19343a;
            int i11 = (this.f16675a * 4) + c5725b.f19344b.getInt(i10) + i10 + 4;
            int i12 = c5725b.f19344b.getInt(i11) + i11;
            ByteBuffer byteBuffer = c5725b.f19344b;
            c5724a.f19344b = byteBuffer;
            if (byteBuffer != null) {
                c5724a.f19343a = i12;
                int i13 = i12 - byteBuffer.getInt(i12);
                c5724a.f19345c = i13;
                c5724a.f19346d = c5724a.f19344b.getShort(i13);
                return c5724a;
            }
            c5724a.f19343a = 0;
            c5724a.f19345c = 0;
            c5724a.f19346d = 0;
        }
        return c5724a;
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        C5724a c5724aM7196b = m7196b();
        int iM8292a = c5724aM7196b.m8292a(4);
        sb2.append(Integer.toHexString(iM8292a != 0 ? c5724aM7196b.f19344b.getInt(iM8292a + c5724aM7196b.f19343a) : 0));
        sb2.append(", codepoints:");
        C5724a c5724aM7196b2 = m7196b();
        int iM8292a2 = c5724aM7196b2.m8292a(16);
        if (iM8292a2 != 0) {
            int i11 = iM8292a2 + c5724aM7196b2.f19343a;
            i10 = c5724aM7196b2.f19344b.getInt(c5724aM7196b2.f19344b.getInt(i11) + i11);
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(Integer.toHexString(m7195a(i12)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
