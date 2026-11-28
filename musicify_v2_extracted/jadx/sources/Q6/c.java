package Q6;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15695a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(Context context) {
            l.g(context, "context");
            File cacheDir = context.getCacheDir();
            if (cacheDir != null && cacheDir.exists() && cacheDir.isDirectory()) {
                C5258b c5258bS = D1.c.s(cacheDir.listFiles(new b()));
                while (c5258bS.hasNext()) {
                    File file = (File) c5258bS.next();
                    file.getName();
                    try {
                        H1.a.h(file);
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                }
            }
        }
    }
}
