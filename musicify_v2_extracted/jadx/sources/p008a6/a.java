package p008a6;

import Nj.Y;
import Xj.c;
import android.os.StatFs;
import java.io.Closeable;
import java.io.File;
import p425ui.j;
import wk.l;
import wk.t;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0330a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z f28774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final t f28775b = l.f82434a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final double f28776c = 0.02d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f28777d = 10485760;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f28778e = 262144000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Xj.b f28779f;

        public C0330a() {
            c cVar = Y.f13596a;
            this.f28779f = Xj.b.f26480b;
        }

        public final f a() {
            long j10;
            z zVar = this.f28774a;
            if (zVar == null) {
                throw new IllegalStateException("directory == null");
            }
            double d10 = this.f28776c;
            if (d10 > 0.0d) {
                try {
                    File fileO = zVar.o();
                    fileO.mkdir();
                    StatFs statFs = new StatFs(fileO.getAbsolutePath());
                    j10 = j.j((long) (d10 * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f28777d, this.f28778e);
                } catch (Exception unused) {
                    j10 = this.f28777d;
                }
            } else {
                j10 = 0;
            }
            return new f(j10, this.f28779f, this.f28775b, zVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends Closeable {
        z getData();

        z getMetadata();

        f.a r0();
    }

    f.a a(String str);

    f.b b(String str);

    l c();
}
