package p545a6;

import android.os.StatFs;
import java.io.Closeable;
import java.io.File;
import p292Nj.C4087Y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p902ui.C23539j;
import p939wk.AbstractC24748l;
import p939wk.C24756t;
import p939wk.C24762z;

/* JADX INFO: renamed from: a6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8422a {

    /* JADX INFO: renamed from: a6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C24762z f29183a;

        /* JADX INFO: renamed from: b */
        public final C24756t f29184b = AbstractC24748l.f84279a;

        /* JADX INFO: renamed from: c */
        public final double f29185c = 0.02d;

        /* JADX INFO: renamed from: d */
        public final long f29186d = 10485760;

        /* JADX INFO: renamed from: e */
        public final long f29187e = 262144000;

        /* JADX INFO: renamed from: f */
        public final ExecutorC7857b f29188f;

        public a() {
            C7858c c7858c = C4087Y.f13770a;
            this.f29188f = ExecutorC7857b.f26834b;
        }

        /* JADX INFO: renamed from: a */
        public final C8427f m10934a() {
            long jM29862j;
            C24762z c24762z = this.f29183a;
            if (c24762z == null) {
                throw new IllegalStateException("directory == null");
            }
            double d10 = this.f29185c;
            if (d10 > 0.0d) {
                try {
                    File fileM30845o = c24762z.m30845o();
                    fileM30845o.mkdir();
                    StatFs statFs = new StatFs(fileM30845o.getAbsolutePath());
                    jM29862j = C23539j.m29862j((long) (d10 * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f29186d, this.f29187e);
                } catch (Exception unused) {
                    jM29862j = this.f29186d;
                }
            } else {
                jM29862j = 0;
            }
            return new C8427f(jM29862j, this.f29188f, this.f29184b, c24762z);
        }
    }

    /* JADX INFO: renamed from: a6.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b extends Closeable {
        C24762z getData();

        C24762z getMetadata();

        /* JADX INFO: renamed from: r0 */
        C8427f.a mo10935r0();
    }

    /* JADX INFO: renamed from: a */
    C8427f.a mo10931a(String str);

    /* JADX INFO: renamed from: b */
    C8427f.b mo10932b(String str);

    /* JADX INFO: renamed from: c */
    AbstractC24748l mo10933c();
}
