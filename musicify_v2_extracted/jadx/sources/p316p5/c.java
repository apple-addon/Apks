package p316p5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;
import java.io.File;
import kotlin.jvm.internal.l;
import p335q5.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c extends Closeable {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f68097a;

        public a(int i10) {
            this.f68097a = i10;
        }

        public static void a(String str) {
            if (str.equalsIgnoreCase(":memory:")) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = l.h(str.charAt(!z10 ? i10 : length), 32) <= 0;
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

        public abstract void b(d dVar);

        public abstract void c(d dVar, int i10, int i11);

        public abstract void d(d dVar);

        public abstract void e(d dVar, int i10, int i11);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f68098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f68099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f68100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f68101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f68102e;

        public b(Context context, String str, a callback, boolean z10, boolean z11) {
            l.g(context, "context");
            l.g(callback, "callback");
            this.f68098a = context;
            this.f68099b = str;
            this.f68100c = callback;
            this.f68101d = z10;
            this.f68102e = z11;
        }
    }

    /* JADX INFO: renamed from: p5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0799c {
        c a(b bVar);
    }

    String getDatabaseName();

    p316p5.b getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z10);
}
