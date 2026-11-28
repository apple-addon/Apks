package p503Y5;

import kotlin.jvm.internal.C19981l;
import p483X5.InterfaceC7668g;

/* JADX INFO: renamed from: Y5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7924g {

    /* JADX INFO: renamed from: a */
    public final Object f27111a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7930m f27112b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7668g f27113c;

    public C7924g(Object obj, InterfaceC7930m interfaceC7930m, InterfaceC7668g interfaceC7668g) {
        this.f27111a = obj;
        this.f27112b = interfaceC7930m;
        this.f27113c = interfaceC7668g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7924g)) {
            return false;
        }
        C7924g c7924g = (C7924g) obj;
        return this.f27112b.mo10396b(this.f27111a, c7924g.f27111a) && C19981l.m26521c(this.f27113c, c7924g.f27113c);
    }

    public final int hashCode() {
        return this.f27113c.hashCode() + (this.f27112b.mo10395a(this.f27111a) * 31);
    }
}
