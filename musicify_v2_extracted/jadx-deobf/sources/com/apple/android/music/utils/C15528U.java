package com.apple.android.music.utils;

import kotlin.Unit;
import p803oi.InterfaceC21233l;
import p974yb.C25372d;

/* JADX INFO: renamed from: com.apple.android.music.utils.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15528U implements InterfaceC15530V {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C25372d, Unit> f52569a;

    public C15528U(InterfaceC21233l interfaceC21233l) {
        this.f52569a = interfaceC21233l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15528U)) {
            return false;
        }
        C15528U c15528u = (C15528U) obj;
        c15528u.getClass();
        return this.f52569a.equals(c15528u.f52569a);
    }

    public final int hashCode() {
        return this.f52569a.hashCode() + 1676984807;
    }

    public final String toString() {
        return "Show(linkType=detail_page_privacy_apple_id, dialogActionCallback=" + this.f52569a + ")";
    }
}
