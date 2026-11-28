package com.apple.android.music.utils;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p496yb.d, Unit> f51188a;

    public U(p308oi.l lVar) {
        this.f51188a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u9 = (U) obj;
        u9.getClass();
        return this.f51188a.equals(u9.f51188a);
    }

    public final int hashCode() {
        return this.f51188a.hashCode() + 1676984807;
    }

    public final String toString() {
        return "Show(linkType=detail_page_privacy_apple_id, dialogActionCallback=" + this.f51188a + ")";
    }
}
