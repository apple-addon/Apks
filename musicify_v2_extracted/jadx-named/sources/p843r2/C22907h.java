package p843r2;

import android.os.LocaleList;

/* JADX INFO: renamed from: r2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22907h implements InterfaceC22906g {

    /* JADX INFO: renamed from: a */
    public final LocaleList f76389a;

    public C22907h(LocaleList localeList) {
        this.f76389a = localeList;
    }

    @Override // p843r2.InterfaceC22906g
    /* JADX INFO: renamed from: a */
    public final Object mo29233a() {
        return this.f76389a;
    }

    public final boolean equals(Object obj) {
        return this.f76389a.equals(((InterfaceC22906g) obj).mo29233a());
    }

    public final int hashCode() {
        return this.f76389a.hashCode();
    }

    public final String toString() {
        return this.f76389a.toString();
    }
}
