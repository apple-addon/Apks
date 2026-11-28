package p832qd;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: qd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC22800e {

    /* JADX INFO: renamed from: qd.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC22800e implements Serializable {

        /* JADX INFO: renamed from: c */
        public static final a f75989c;

        /* JADX INFO: renamed from: d */
        public static final Object f75990d;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final Map<?, ?> f75991a;

        /* JADX INFO: renamed from: b */
        public final transient HashMap f75992b;

        static {
            Map map = Collections.EMPTY_MAP;
            f75989c = new a();
            f75990d = new Object();
        }

        public a() {
            this.f75991a = Collections.EMPTY_MAP;
            this.f75992b = null;
        }

        public a(HashMap map) {
            this.f75991a = Collections.EMPTY_MAP;
            this.f75992b = map;
        }
    }
}
