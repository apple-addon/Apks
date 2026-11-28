package com.apple.android.music.player;

import android.util.LruCache;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;

/* JADX INFO: renamed from: com.apple.android.music.player.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13900w0 {

    /* JADX INFO: renamed from: a */
    public static final C13900w0 f48432a = new C13900w0();

    /* JADX INFO: renamed from: b */
    public static final long f48433b;

    /* JADX INFO: renamed from: c */
    public static final LruCache<String, a> f48434c;

    /* JADX INFO: renamed from: com.apple.android.music.player.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Map<String, ? extends Object> f48435a;

        /* JADX INFO: renamed from: b */
        public boolean f48436b;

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
            return C19981l.m26521c(this.f48435a, aVar.f48435a) && this.f48436b == aVar.f48436b;
        }

        public final int hashCode() {
            Map<String, ? extends Object> map = this.f48435a;
            return Boolean.hashCode(this.f48436b) + ((map == null ? 0 : map.hashCode()) * 31);
        }

        public final String toString() {
            return "EditorialVideoHolder(editorialVideo=" + this.f48435a + ", inFlight=" + this.f48436b + ")";
        }

        public a(boolean z10) {
            this.f48435a = null;
            this.f48436b = z10;
        }
    }

    static {
        int i10 = C2035a.f6615d;
        f48433b = C1710a.m2907u(500, EnumC2037c.MILLISECONDS);
        f48434c = new LruCache<>(100);
    }
}
