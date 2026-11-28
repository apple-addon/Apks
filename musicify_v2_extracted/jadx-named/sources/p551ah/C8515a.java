package p551ah;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p537Zj.C8348c;
import vg.C23793l;

/* JADX INFO: renamed from: ah.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8515a {

    /* JADX INFO: renamed from: a */
    public static final C8515a f29489a = new C8515a();

    /* JADX INFO: renamed from: b */
    public static final Map<InterfaceC8517c.a, a> f29490b = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: ah.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8348c f29491a;

        /* JADX INFO: renamed from: b */
        public C23793l f29492b = null;

        public a(C8348c c8348c) {
            this.f29491a = c8348c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f29491a.equals(aVar.f29491a) && C19981l.m26521c(this.f29492b, aVar.f29492b);
        }

        public final int hashCode() {
            int iHashCode = this.f29491a.hashCode() * 31;
            C23793l c23793l = this.f29492b;
            return iHashCode + (c23793l == null ? 0 : c23793l.hashCode());
        }

        public final String toString() {
            return "Dependency(mutex=" + this.f29491a + ", subscriber=" + this.f29492b + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m11024a(InterfaceC8517c.a aVar) {
        Map<InterfaceC8517c.a, a> dependencies = f29490b;
        C19981l.m26524f(dependencies, "dependencies");
        a aVar2 = dependencies.get(aVar);
        if (aVar2 != null) {
            return aVar2;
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
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m11025b(gi.AbstractC18775c r10) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p551ah.C8515a.m11025b(gi.c):java.lang.Object");
    }
}
