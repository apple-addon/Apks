package p342Q6;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p152H1.C1865a;

/* JADX INFO: renamed from: Q6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4741c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f15891a = 0;

    /* JADX INFO: renamed from: Q6.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m7030a(Context context) {
            C19981l.m26525g(context, "context");
            File cacheDir = context.getCacheDir();
            if (cacheDir != null && cacheDir.exists() && cacheDir.isDirectory()) {
                C19971b c19971bM1378s = C0748c.m1378s(cacheDir.listFiles(new C4740b()));
                while (c19971bM1378s.hasNext()) {
                    File file = (File) c19971bM1378s.next();
                    file.getName();
                    try {
                        C1865a.m3092h(file);
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
            }
        }
    }
}
