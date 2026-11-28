package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4698u implements Iterator<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53889a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4684s f53890b;

    public C4698u(C4684s c4684s) {
        this.f53890b = c4684s;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53889a < this.f53890b.f53873a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC4671q next() {
        int i10 = this.f53889a;
        C4684s c4684s = this.f53890b;
        if (i10 >= c4684s.f53873a.length()) {
            throw new NoSuchElementException();
        }
        String str = c4684s.f53873a;
        int i11 = this.f53889a;
        this.f53889a = i11 + 1;
        return new C4684s(String.valueOf(str.charAt(i11)));
    }
}
