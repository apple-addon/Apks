package p352r2;

import android.os.LocaleList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f74671a;

    public h(LocaleList localeList) {
        this.f74671a = localeList;
    }

    @Override // p352r2.g
    public final Object a() {
        return this.f74671a;
    }

    public final boolean equals(Object obj) {
        return this.f74671a.equals(((g) obj).a());
    }

    public final int hashCode() {
        return this.f74671a.hashCode();
    }

    public final String toString() {
        return this.f74671a.toString();
    }
}
