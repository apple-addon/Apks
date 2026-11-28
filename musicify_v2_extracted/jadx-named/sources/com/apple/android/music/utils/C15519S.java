package com.apple.android.music.utils;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p974yb.C25372d;

/* JADX INFO: renamed from: com.apple.android.music.utils.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15519S implements InterfaceC15530V {

    /* JADX INFO: renamed from: a */
    public final String f52548a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<C25372d, Unit> f52549b;

    /* JADX WARN: Multi-variable type inference failed */
    public C15519S(String str, InterfaceC21233l<? super C25372d, Unit> interfaceC21233l) {
        this.f52548a = str;
        this.f52549b = interfaceC21233l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15519S)) {
            return false;
        }
        C15519S c15519s = (C15519S) obj;
        return C19981l.m26521c(this.f52548a, c15519s.f52548a) && C19981l.m26521c(this.f52549b, c15519s.f52549b);
    }

    public final int hashCode() {
        return this.f52549b.hashCode() + (this.f52548a.hashCode() * 31);
    }

    public final String toString() {
        return "Show(url=" + this.f52548a + ", dialogActionCallback=" + this.f52549b + ")";
    }
}
