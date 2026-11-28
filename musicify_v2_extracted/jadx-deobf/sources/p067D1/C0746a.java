package p067D1;

import p195J3.C2533x;

/* JADX INFO: renamed from: D1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0746a implements InterfaceC0766u {

    /* JADX INFO: renamed from: a */
    public final int f2493a;

    public C0746a(int i10) {
        this.f2493a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0746a) && this.f2493a == ((C0746a) obj).f2493a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2493a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f2493a, ')');
    }
}
