package p920w0;

import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;

/* JADX INFO: renamed from: w0.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23894E1<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23960N4 f79865a;

    /* JADX INFO: renamed from: b */
    public final C1852h f79866b;

    public C23894E1(InterfaceC23960N4 interfaceC23960N4, C1852h c1852h) {
        this.f79865a = interfaceC23960N4;
        this.f79866b = c1852h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23894E1)) {
            return false;
        }
        C23894E1 c23894e1 = (C23894E1) obj;
        return C19981l.m26521c(this.f79865a, c23894e1.f79865a) && this.f79866b.equals(c23894e1.f79866b);
    }

    public final int hashCode() {
        InterfaceC23960N4 interfaceC23960N4 = this.f79865a;
        return this.f79866b.hashCode() + ((interfaceC23960N4 == null ? 0 : interfaceC23960N4.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f79865a + ", transition=" + this.f79866b + ')';
    }
}
