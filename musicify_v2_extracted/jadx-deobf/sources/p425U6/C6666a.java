package p425U6;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import p363R6.C5032a;
import p363R6.C5033b;

/* JADX INFO: renamed from: U6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6666a {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f22496b = 0;

    /* JADX INFO: renamed from: a */
    public final a f22497a;

    /* JADX INFO: renamed from: U6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Handler {

        /* JADX INFO: renamed from: d */
        public static boolean f22498d = false;

        /* JADX INFO: renamed from: e */
        public static C5032a f22499e;

        /* JADX INFO: renamed from: a */
        public final String f22500a;

        /* JADX INFO: renamed from: b */
        public final long f22501b;

        /* JADX INFO: renamed from: c */
        public final Context f22502c;

        public a(Context context, Looper looper) {
            super(looper);
            this.f22500a = "apple_music_logcat.txt";
            this.f22501b = 4194304L;
            this.f22502c = context;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m9026a(String str, boolean z10) {
            try {
                try {
                    long j10 = this.f22501b;
                    C5032a c5032a = f22499e;
                    if (c5032a == null || (c5032a.f17160a > j10 && !C5033b.f17163d)) {
                        m9028c();
                    }
                    C5032a c5032a2 = f22499e;
                    if (c5032a2 != null) {
                        c5032a2.f17160a += str == null ? "null".getBytes().length : str.getBytes().length;
                        c5032a2.append((CharSequence) str);
                        f22499e.newLine();
                        if (z10) {
                            f22499e.flush();
                        }
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m9027b() {
            C5032a c5032a = f22499e;
            if (c5032a != null) {
                try {
                    c5032a.close();
                    f22499e = null;
                } catch (IOException unused) {
                }
            }
            File file = new File(this.f22502c.getFilesDir(), this.f22500a);
            if (file.exists()) {
                file.delete();
            }
        }

        /* JADX INFO: renamed from: c */
        public final synchronized void m9028c() {
            try {
                File file = new File(this.f22502c.getFilesDir(), this.f22500a);
                file.length();
                if (file.exists() && file.length() > this.f22501b && !C5033b.f17163d) {
                    file.delete();
                }
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                        f22498d = true;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                try {
                    if (f22499e == null) {
                        C5032a c5032a = new C5032a(new FileWriter(file, true), 32768);
                        c5032a.f17160a = 0;
                        f22499e = c5032a;
                        if (f22498d) {
                            String str = "Issue found on: " + C5033b.f17162c + "\n\n";
                            C5032a c5032a2 = f22499e;
                            c5032a2.f17160a += str.getBytes().length;
                            c5032a2.append((CharSequence) str);
                            f22498d = false;
                        }
                    }
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            message.toString();
            int i10 = message.what;
            if (i10 == 0) {
                m9026a((String) message.obj, message.arg1 > 0);
                return;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                m9027b();
            } else {
                C5032a c5032a = f22499e;
                if (c5032a != null) {
                    try {
                        c5032a.flush();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    public C6666a(a aVar) {
        this.f22497a = aVar;
    }
}
