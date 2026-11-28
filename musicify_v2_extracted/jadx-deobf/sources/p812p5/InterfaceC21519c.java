package p812p5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;
import java.io.File;
import kotlin.jvm.internal.C19981l;
import p826q5.C21850d;

/* JADX INFO: renamed from: p5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21519c extends Closeable {

    /* JADX INFO: renamed from: p5.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public final int f69784a;

        public a(int i10) {
            this.f69784a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static void m28221a(String str) {
            if (str.equalsIgnoreCase(":memory:")) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = C19981l.m26526h(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo13859b(C21850d c21850d);

        /* JADX INFO: renamed from: c */
        public abstract void mo13860c(C21850d c21850d, int i10, int i11);

        /* JADX INFO: renamed from: d */
        public abstract void mo13861d(C21850d c21850d);

        /* JADX INFO: renamed from: e */
        public abstract void mo13862e(C21850d c21850d, int i10, int i11);
    }

    /* JADX INFO: renamed from: p5.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Context f69785a;

        /* JADX INFO: renamed from: b */
        public final String f69786b;

        /* JADX INFO: renamed from: c */
        public final a f69787c;

        /* JADX INFO: renamed from: d */
        public final boolean f69788d;

        /* JADX INFO: renamed from: e */
        public final boolean f69789e;

        public b(Context context, String str, a callback, boolean z10, boolean z11) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(callback, "callback");
            this.f69785a = context;
            this.f69786b = str;
            this.f69787c = callback;
            this.f69788d = z10;
            this.f69789e = z11;
        }
    }

    /* JADX INFO: renamed from: p5.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC21519c mo4239a(b bVar);
    }

    String getDatabaseName();

    InterfaceC21518b getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z10);
}
