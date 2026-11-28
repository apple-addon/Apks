package p170I;

import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: I.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2075R0<T> implements InterfaceC2041A<T> {

    /* JADX INFO: renamed from: a */
    public final int f6734a;

    /* JADX INFO: renamed from: b */
    public final int f6735b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2043B f6736c;

    public C2075R0() {
        this(0, (InterfaceC2043B) null, 7);
    }

    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2121j1 mo3389a(InterfaceC2077S0 interfaceC2077S0) {
        return new C2160w1(this.f6734a, this.f6735b, this.f6736c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2075R0) {
            C2075R0 c2075r0 = (C2075R0) obj;
            if (c2075r0.f6734a == this.f6734a && c2075r0.f6735b == this.f6735b && C19981l.m26521c(c2075r0.f6736c, this.f6736c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f6736c.hashCode() + (this.f6734a * 31)) * 31) + this.f6735b;
    }

    public C2075R0(int i10, InterfaceC2043B interfaceC2043B, int i11) {
        this((i11 & 1) != 0 ? C13449BR.negativeOptionDrawable : i10, 0, (i11 & 4) != 0 ? C2047D.f6659a : interfaceC2043B);
    }

    @Override // p170I.InterfaceC2041A, p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final InterfaceC2133n1 mo3389a(InterfaceC2077S0 interfaceC2077S0) {
        return new C2160w1(this.f6734a, this.f6735b, this.f6736c);
    }

    public C2075R0(int i10, int i11, InterfaceC2043B interfaceC2043B) {
        this.f6734a = i10;
        this.f6735b = i11;
        this.f6736c = interfaceC2043B;
    }
}
