package p003A3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import p112F3.C1255m;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: A3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0056k {

    /* JADX INFO: renamed from: a */
    public final C6809l0 f158a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f159b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public ByteBuffer[] f160c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d */
    public boolean f161d;

    public C0056k(C6809l0 c6809l0) {
        this.f158a = c6809l0;
        InterfaceC0057l.a aVar = InterfaceC0057l.a.f163e;
        this.f161d = false;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC0057l.a m142a(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        if (aVar.equals(InterfaceC0057l.a.f163e)) {
            throw new InterfaceC0057l.c(aVar);
        }
        int i10 = 0;
        while (true) {
            C6809l0 c6809l0 = this.f158a;
            if (i10 >= c6809l0.f23114d) {
                return aVar;
            }
            InterfaceC0057l interfaceC0057l = (InterfaceC0057l) c6809l0.get(i10);
            InterfaceC0057l.a aVarMo148a = interfaceC0057l.mo148a(aVar);
            if (interfaceC0057l.isActive()) {
                C1255m.m2211y(!aVarMo148a.equals(InterfaceC0057l.a.f163e));
                aVar = aVarMo148a;
            }
            i10++;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final void m143b() {
        InterfaceC0057l.b bVar = InterfaceC0057l.b.f168b;
        ArrayList arrayList = this.f159b;
        arrayList.clear();
        this.f161d = false;
        long jMo149b = bVar.f169a;
        int i10 = 0;
        while (true) {
            C6809l0 c6809l0 = this.f158a;
            if (i10 >= c6809l0.f23114d) {
                break;
            }
            InterfaceC0057l interfaceC0057l = (InterfaceC0057l) c6809l0.get(i10);
            interfaceC0057l.mo150c(new InterfaceC0057l.b(jMo149b));
            if (interfaceC0057l.isActive()) {
                jMo149b = interfaceC0057l.mo149b(jMo149b);
                C1255m.m2211y(jMo149b >= 0);
                arrayList.add(interfaceC0057l);
            }
            i10++;
        }
        this.f160c = new ByteBuffer[arrayList.size()];
        for (int i11 = 0; i11 <= m144c(); i11++) {
            this.f160c[i11] = ((InterfaceC0057l) arrayList.get(i11)).getOutput();
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m144c() {
        return this.f160c.length - 1;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m145d() {
        return this.f161d && ((InterfaceC0057l) this.f159b.get(m144c())).isEnded() && !this.f160c[m144c()].hasRemaining();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m146e() {
        return !this.f159b.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0056k) {
            C0056k c0056k = (C0056k) obj;
            C6809l0 c6809l0 = this.f158a;
            if (c6809l0.f23114d == c0056k.f158a.f23114d) {
                for (int i10 = 0; i10 < c6809l0.f23114d; i10++) {
                    if (c6809l0.get(i10) == c0056k.f158a.get(i10)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m147f(ByteBuffer byteBuffer) {
        boolean z10;
        for (boolean z11 = true; z11; z11 = z10) {
            z10 = false;
            for (int i10 = 0; i10 <= m144c(); i10++) {
                if (!this.f160c[i10].hasRemaining()) {
                    ArrayList arrayList = this.f159b;
                    InterfaceC0057l interfaceC0057l = (InterfaceC0057l) arrayList.get(i10);
                    if (!interfaceC0057l.isEnded()) {
                        ByteBuffer byteBuffer2 = i10 > 0 ? this.f160c[i10 - 1] : byteBuffer.hasRemaining() ? byteBuffer : InterfaceC0057l.f162a;
                        long jRemaining = byteBuffer2.remaining();
                        interfaceC0057l.queueInput(byteBuffer2);
                        this.f160c[i10] = interfaceC0057l.getOutput();
                        z10 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f160c[i10].hasRemaining();
                    } else if (!this.f160c[i10].hasRemaining() && i10 < m144c()) {
                        ((InterfaceC0057l) arrayList.get(i10 + 1)).queueEndOfStream();
                    }
                }
            }
        }
    }

    public final int hashCode() {
        return this.f158a.hashCode();
    }
}
