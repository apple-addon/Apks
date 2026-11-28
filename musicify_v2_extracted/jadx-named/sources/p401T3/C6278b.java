package p401T3;

import java.nio.ByteBuffer;
import p112F3.C1255m;
import p154H3.AbstractC1891g;
import p154H3.AbstractC1892h;
import p154H3.C1889e;
import p154H3.C1890f;
import p924w4.AbstractC24307m;
import p924w4.C24301g;
import p924w4.C24304j;
import p924w4.C24306l;
import p924w4.InterfaceC24302h;
import p924w4.InterfaceC24303i;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: T3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6278b extends AbstractC1892h implements InterfaceC24303i {

    /* JADX INFO: renamed from: n */
    public final InterfaceC24308n f21076n;

    public C6278b(InterfaceC24308n interfaceC24308n) {
        super(new C24306l[2], new AbstractC24307m[2]);
        int i10 = this.f6131g;
        C1890f[] c1890fArr = this.f6129e;
        C1255m.m2211y(i10 == c1890fArr.length);
        for (C1890f c1890f : c1890fArr) {
            c1890f.m3182o(1024);
        }
        this.f21076n = interfaceC24308n;
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: c */
    public final C1890f mo3186c() {
        return new C24306l();
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: d */
    public final AbstractC1891g mo3187d() {
        return new C24301g(this);
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: e */
    public final C1889e mo3188e(Throwable th2) {
        return new C24304j("Unexpected decode error", th2);
    }

    @Override // p154H3.AbstractC1892h
    /* JADX INFO: renamed from: f */
    public final C1889e mo3189f(C1890f c1890f, AbstractC1891g abstractC1891g, boolean z10) {
        C24306l c24306l = (C24306l) c1890f;
        AbstractC24307m abstractC24307m = (AbstractC24307m) abstractC1891g;
        try {
            ByteBuffer byteBuffer = c24306l.f6118d;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            InterfaceC24308n interfaceC24308n = this.f21076n;
            if (z10) {
                interfaceC24308n.reset();
            }
            InterfaceC24302h interfaceC24302hMo1087a = interfaceC24308n.mo1087a(bArrArray, 0, iLimit);
            long j10 = c24306l.f6120f;
            long j11 = c24306l.f82057j;
            abstractC24307m.f6123b = j10;
            abstractC24307m.f82058d = interfaceC24302hMo1087a;
            if (j11 != Long.MAX_VALUE) {
                j10 = j11;
            }
            abstractC24307m.f82059e = j10;
            abstractC24307m.f6124c = false;
            return null;
        } catch (C24304j e10) {
            return e10;
        }
    }

    @Override // p924w4.InterfaceC24303i
    public final void setPositionUs(long j10) {
    }
}
