package p518Z0;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.C4299m;
import p438V0.C7018z;
import p438V0.InterfaceC6969O;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: Z0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8039a extends AbstractC8041c {

    /* JADX INFO: renamed from: f */
    public final InterfaceC6969O f27885f;

    /* JADX INFO: renamed from: g */
    public final long f27886g;

    /* JADX INFO: renamed from: h */
    public int f27887h;

    /* JADX INFO: renamed from: j */
    public final long f27888j;

    /* JADX INFO: renamed from: k */
    public float f27889k;

    /* JADX INFO: renamed from: l */
    public C7018z f27890l;

    public C8039a(InterfaceC6969O interfaceC6969O, long j10) {
        int i10;
        int i11;
        this.f27885f = interfaceC6969O;
        this.f27886g = j10;
        this.f27887h = 1;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i10 = (int) (j10 >> 32)) < 0 || (i11 = (int) (4294967295L & j10)) < 0 || i10 > interfaceC6969O.mo9361g() || i11 > interfaceC6969O.mo9360e()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f27888j = j10;
        this.f27889k = 1.0f;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: a */
    public final boolean mo1179a(float f10) {
        this.f27889k = f10;
        return true;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: b */
    public final boolean mo1180b(C7018z c7018z) {
        this.f27890l = c7018z;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8039a)) {
            return false;
        }
        C8039a c8039a = (C8039a) obj;
        return C19981l.m26521c(this.f27885f, c8039a.f27885f) && C4296j.m6482b(0L, 0L) && C4298l.m6491b(this.f27886g, c8039a.f27886g) && this.f27887h == c8039a.f27887h;
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: h */
    public final long mo1185h() {
        return C4299m.m6495c(this.f27888j);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27887h) + C1362h.m2292b(C1362h.m2292b(this.f27885f.hashCode() * 31, 31, 0L), 31, this.f27886g);
    }

    @Override // p518Z0.AbstractC8041c
    /* JADX INFO: renamed from: i */
    public final void mo1186i(InterfaceC7568e interfaceC7568e) {
        InterfaceC7568e.m10042b1(interfaceC7568e, this.f27885f, 0L, this.f27886g, 0L, (((long) Math.round(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() & 4294967295L)))) & 4294967295L), this.f27889k, null, this.f27890l, 0, this.f27887h, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.f27885f);
        sb2.append(", srcOffset=");
        sb2.append((Object) C4296j.m6485e(0L));
        sb2.append(", srcSize=");
        sb2.append((Object) C4298l.m6492c(this.f27886g));
        sb2.append(", filterQuality=");
        int i10 = this.f27887h;
        if (i10 == 0) {
            str = "None";
        } else if (i10 == 1) {
            str = "Low";
        } else if (i10 == 2) {
            str = "Medium";
        } else {
            str = i10 == 3 ? "High" : "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }

    public C8039a(InterfaceC6969O interfaceC6969O) {
        this(interfaceC6969O, (((long) interfaceC6969O.mo9360e()) & 4294967295L) | (((long) interfaceC6969O.mo9361g()) << 32));
    }
}
