package U6;

import R6.b;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f22210b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerC0231a f22211a;

    /* JADX INFO: renamed from: U6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class HandlerC0231a extends Handler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static boolean f22212d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static R6.a f22213e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f22216c;

        public HandlerC0231a(Context context, Looper looper) {
            super(looper);
            this.f22214a = "apple_music_logcat.txt";
            this.f22215b = 4194304L;
            this.f22216c = context;
        }

        public final synchronized void a(String str, boolean z10) {
            try {
                try {
                    long j10 = this.f22215b;
                    R6.a aVar = f22213e;
                    if (aVar == null || (aVar.f16944a > j10 && !b.f16947d)) {
                        c();
                    }
                    R6.a aVar2 = f22213e;
                    if (aVar2 != null) {
                        aVar2.f16944a += str == null ? "null".getBytes().length : str.getBytes().length;
                        aVar2.append((CharSequence) str);
                        f22213e.newLine();
                        if (z10) {
                            f22213e.flush();
                        }
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final void b() {
            R6.a aVar = f22213e;
            if (aVar != null) {
                try {
                    aVar.close();
                    f22213e = null;
                } catch (IOException unused) {
                }
            }
            File file = new File(this.f22216c.getFilesDir(), this.f22214a);
            if (file.exists()) {
                file.delete();
            }
        }

        public final synchronized void c() {
            try {
                File file = new File(this.f22216c.getFilesDir(), this.f22214a);
                file.length();
                if (file.exists() && file.length() > this.f22215b && !b.f16947d) {
                    file.delete();
                }
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                        f22212d = true;
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                try {
                    if (f22213e == null) {
                        R6.a aVar = new R6.a(new FileWriter(file, true), 32768);
                        aVar.f16944a = 0;
                        f22213e = aVar;
                        if (f22212d) {
                            String str = "Issue found on: " + b.f16946c + "\n\n";
                            R6.a aVar2 = f22213e;
                            aVar2.f16944a += str.getBytes().length;
                            aVar2.append((CharSequence) str);
                            f22212d = false;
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
                a((String) message.obj, message.arg1 > 0);
                return;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                b();
            } else {
                R6.a aVar = f22213e;
                if (aVar != null) {
                    try {
                        aVar.flush();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    public a(HandlerC0231a handlerC0231a) {
        this.f22211a = handlerC0231a;
    }
}
