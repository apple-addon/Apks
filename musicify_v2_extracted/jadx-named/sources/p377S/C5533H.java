package p377S;

import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: S.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5533H implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5631t1 f18822a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5631t1 f18823b;

    public C5533H(InterfaceC5631t1 interfaceC5631t1, InterfaceC5631t1 interfaceC5631t2) {
        this.f18822a = interfaceC5631t1;
        this.f18823b = interfaceC5631t2;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        int iMo8132a = this.f18822a.mo8132a(interfaceC4289c) - this.f18823b.mo8132a(interfaceC4289c);
        if (iMo8132a < 0) {
            return 0;
        }
        return iMo8132a;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        int iMo8133b = this.f18822a.mo8133b(interfaceC4289c, enumC4300n) - this.f18823b.mo8133b(interfaceC4289c, enumC4300n);
        if (iMo8133b < 0) {
            return 0;
        }
        return iMo8133b;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        int iMo8134c = this.f18822a.mo8134c(interfaceC4289c, enumC4300n) - this.f18823b.mo8134c(interfaceC4289c, enumC4300n);
        if (iMo8134c < 0) {
            return 0;
        }
        return iMo8134c;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        int iMo8135d = this.f18822a.mo8135d(interfaceC4289c) - this.f18823b.mo8135d(interfaceC4289c);
        if (iMo8135d < 0) {
            return 0;
        }
        return iMo8135d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5533H)) {
            return false;
        }
        C5533H c5533h = (C5533H) obj;
        return C19981l.m26521c(c5533h.f18822a, this.f18822a) && C19981l.m26521c(c5533h.f18823b, this.f18823b);
    }

    public final int hashCode() {
        return this.f18823b.hashCode() + (this.f18822a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f18822a + " - " + this.f18823b + ')';
    }
}
