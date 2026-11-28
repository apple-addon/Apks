package p019ah;

import Zj.c;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import p443vg.C6357l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29075a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<c.a, C0335a> f29076b = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: ah.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0335a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f29077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C6357l f29078b = null;

        public C0335a(c cVar) {
            this.f29077a = cVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0335a)) {
                return false;
            }
            C0335a c0335a = (C0335a) obj;
            return this.f29077a.equals(c0335a.f29077a) && l.c(this.f29078b, c0335a.f29078b);
        }

        public final int hashCode() {
            int iHashCode = this.f29077a.hashCode() * 31;
            C6357l c6357l = this.f29078b;
            return iHashCode + (c6357l == null ? 0 : c6357l.hashCode());
        }

        public final String toString() {
            return "Dependency(mutex=" + this.f29077a + ", subscriber=" + this.f29078b + ')';
        }
    }

    public static C0335a a(c.a aVar) {
        Map<c.a, C0335a> dependencies = f29076b;
        l.f(dependencies, "dependencies");
        C0335a c0335a = dependencies.get(aVar);
        if (c0335a != null) {
            return c0335a;
        }
        throw new IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(p150gi.c r10) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p019ah.a.b(gi.c):java.lang.Object");
    }
}
