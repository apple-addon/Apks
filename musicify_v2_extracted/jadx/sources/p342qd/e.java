package p342qd;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends e implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f74277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Object f74278d;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<?, ?> f74279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final transient HashMap f74280b;

        static {
            Map map = Collections.EMPTY_MAP;
            f74277c = new a();
            f74278d = new Object();
        }

        public a() {
            this.f74279a = Collections.EMPTY_MAP;
            this.f74280b = null;
        }

        public a(HashMap map) {
            this.f74279a = Collections.EMPTY_MAP;
            this.f74280b = map;
        }
    }
}
