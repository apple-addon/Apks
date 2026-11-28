package p311Oh;

import p039Bh.C0404b;

/* JADX INFO: renamed from: Oh.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4517n {

    /* JADX INFO: renamed from: a */
    public static final boolean f15327a;

    static {
        boolean zEquals = true;
        try {
            String property = System.getProperty("rx3.purge-enabled");
            if (property != null) {
                zEquals = "true".equals(property);
            }
        } catch (Throwable th2) {
            C0404b.m729j(th2);
        }
        f15327a = zEquals;
    }
}
