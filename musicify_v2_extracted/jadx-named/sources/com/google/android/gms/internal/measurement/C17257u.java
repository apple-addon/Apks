package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17257u implements Iterator<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public int f55334a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17243s f55335b;

    public C17257u(C17243s c17243s) {
        this.f55335b = c17243s;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55334a < this.f55335b.f55318a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC17229q next() {
        int i10 = this.f55334a;
        C17243s c17243s = this.f55335b;
        if (i10 >= c17243s.f55318a.length()) {
            throw new NoSuchElementException();
        }
        String str = c17243s.f55318a;
        int i11 = this.f55334a;
        this.f55334a = i11 + 1;
        return new C17243s(String.valueOf(str.charAt(i11)));
    }
}
