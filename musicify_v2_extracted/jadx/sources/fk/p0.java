package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 extends d0<p020ai.w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f58343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58344b;

    @Override // fk.d0
    public final p020ai.w a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f58343a, this.f58344b);
        kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
        return new p020ai.w(bArrCopyOf);
    }

    @Override // fk.d0
    public final void b(int i10) {
        byte[] bArr = this.f58343a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10);
            kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(...)");
            this.f58343a = bArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58344b;
    }
}
