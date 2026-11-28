package p377S;

import p138G8.C1592m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: S.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5543L implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final int f18851a;

    public C5543L(int i10) {
        this.f18851a = i10;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        return 0;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return 0;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return 0;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        return this.f18851a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5543L)) {
            return false;
        }
        C5543L c5543l = (C5543L) obj;
        c5543l.getClass();
        return this.f18851a == c5543l.f18851a;
    }

    public final int hashCode() {
        return this.f18851a * 961;
    }

    public final String toString() {
        return C1592m.m2677b(this.f18851a, ", right=0, bottom=0)", new StringBuilder("Insets(left=0, top="));
    }
}
