package p029B7;

import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0798d;
import p118F9.C1364j;

/* JADX INFO: renamed from: B7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0264i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0262g f941a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0263h f942b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0263h f943c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0798d f944d;

    /* JADX INFO: renamed from: e */
    public final boolean f945e;

    /* JADX INFO: renamed from: f */
    public final boolean f946f;

    public C0264i() {
        this(0);
    }

    /* JADX INFO: renamed from: a */
    public static C0264i m520a(C0264i c0264i, InterfaceC0262g interfaceC0262g, InterfaceC0263h interfaceC0263h, InterfaceC0263h interfaceC0263h2, InterfaceC0798d interfaceC0798d, boolean z10, boolean z11, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC0262g = c0264i.f941a;
        }
        InterfaceC0262g downloadState = interfaceC0262g;
        if ((i10 & 2) != 0) {
            interfaceC0263h = c0264i.f942b;
        }
        InterfaceC0263h libraryState = interfaceC0263h;
        if ((i10 & 4) != 0) {
            interfaceC0263h2 = c0264i.f943c;
        }
        InterfaceC0263h interfaceC0263h3 = interfaceC0263h2;
        if ((i10 & 8) != 0) {
            interfaceC0798d = c0264i.f944d;
        }
        InterfaceC0798d interfaceC0798d2 = interfaceC0798d;
        if ((i10 & 16) != 0) {
            z10 = c0264i.f945e;
        }
        boolean z12 = z10;
        if ((i10 & 32) != 0) {
            z11 = c0264i.f946f;
        }
        c0264i.getClass();
        C19981l.m26525g(downloadState, "downloadState");
        C19981l.m26525g(libraryState, "libraryState");
        return new C0264i(downloadState, libraryState, interfaceC0263h3, interfaceC0798d2, z12, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0264i)) {
            return false;
        }
        C0264i c0264i = (C0264i) obj;
        return C19981l.m26521c(this.f941a, c0264i.f941a) && C19981l.m26521c(this.f942b, c0264i.f942b) && C19981l.m26521c(this.f943c, c0264i.f943c) && C19981l.m26521c(this.f944d, c0264i.f944d) && this.f945e == c0264i.f945e && this.f946f == c0264i.f946f;
    }

    public final int hashCode() {
        int iHashCode = (this.f942b.hashCode() + (this.f941a.hashCode() * 31)) * 31;
        InterfaceC0263h interfaceC0263h = this.f943c;
        int iHashCode2 = (iHashCode + (interfaceC0263h == null ? 0 : interfaceC0263h.hashCode())) * 31;
        InterfaceC0798d interfaceC0798d = this.f944d;
        return Boolean.hashCode(this.f946f) + C1364j.m2296b((iHashCode2 + (interfaceC0798d != null ? interfaceC0798d.hashCode() : 0)) * 31, 31, this.f945e);
    }

    public final String toString() {
        return "ContainerState(downloadState=" + this.f941a + ", libraryState=" + this.f942b + ", optimisticLibraryState=" + this.f943c + ", pendingAction=" + this.f944d + ", isFavorite=" + this.f945e + ", pendingLibraryAddFloor=" + this.f946f + ")";
    }

    public C0264i(InterfaceC0262g downloadState, InterfaceC0263h libraryState, InterfaceC0263h interfaceC0263h, InterfaceC0798d interfaceC0798d, boolean z10, boolean z11) {
        C19981l.m26525g(downloadState, "downloadState");
        C19981l.m26525g(libraryState, "libraryState");
        this.f941a = downloadState;
        this.f942b = libraryState;
        this.f943c = interfaceC0263h;
        this.f944d = interfaceC0798d;
        this.f945e = z10;
        this.f946f = z11;
    }

    public /* synthetic */ C0264i(int i10) {
        this(InterfaceC0262g.e.f935a, InterfaceC0263h.e.f940a, null, null, false, false);
    }
}
