package hk;

import ai.C8540q;
import ai.C8541r;
import p149Gj.C1731v;

/* JADX INFO: renamed from: hk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19001g {

    /* JADX INFO: renamed from: a */
    public static final int f60912a;

    static {
        Object objM11033a;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objM11033a = property != null ? C1731v.m2967q(property) : null;
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Integer num = (Integer) (objM11033a instanceof C8540q.a ? null : objM11033a);
        f60912a = num != null ? num.intValue() : 2097152;
    }
}
