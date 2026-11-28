package com.apple.android.music.player;

import Gj.C1149a;
import android.util.LruCache;
import java.util.Map;

/* JADX INFO: renamed from: com.apple.android.music.player.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3973w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3973w0 f47153a = new C3973w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f47154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LruCache<String, a> f47155c;

    /* JADX INFO: renamed from: com.apple.android.music.player.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map<String, ? extends Object> f47156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47157b;

        public a() {
            this(false);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f47156a, aVar.f47156a) && this.f47157b == aVar.f47157b;
        }

        public final int hashCode() {
            Map<String, ? extends Object> map = this.f47156a;
            return Boolean.hashCode(this.f47157b) + ((map == null ? 0 : map.hashCode()) * 31);
        }

        public final String toString() {
            return "EditorialVideoHolder(editorialVideo=" + this.f47156a + ", inFlight=" + this.f47157b + ")";
        }

        public a(boolean z10) {
            this.f47156a = null;
            this.f47157b = z10;
        }
    }

    static {
        int i10 = Hj.a.f6551d;
        f47154b = C1149a.u(500, Hj.c.MILLISECONDS);
        f47155c = new LruCache<>(100);
    }
}
