package Rb;

import Gj.C1150b;
import android.content.Context;
import android.os.Build;
import com.apple.android.music.utils.C4153i;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$captureLogsToZip$2", f = "Utils.kt", l = {512}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f16966b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Context context, Continuation<? super B> continuation) {
        super(2, continuation);
        this.f16966b = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B(this.f16966b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
        return ((B) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16965a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        List<String> list = I.f16989a;
        Context context = this.f16966b;
        File file = new File(context.getFilesDir(), "logcat.txt");
        try {
            Charset charset = C1150b.f5517b;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
            try {
                p243lb.a aVarH = Oc.c.h();
                String str = Build.BRAND;
                String str2 = Build.MANUFACTURER;
                if (str == null) {
                    kotlin.jvm.internal.l.d(str2);
                    str = str2;
                }
                bufferedWriter.append((CharSequence) ("Issue found on: " + str + " " + aVarH.c() + " " + Build.VERSION.RELEASE)).append('\n');
                bufferedWriter.append('\n');
                Process processStart = new ProcessBuilder(I.f16989a).redirectErrorStream(true).start();
                try {
                    InputStream inputStream = processStart.getInputStream();
                    kotlin.jvm.internal.l.f(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
                    try {
                        com.apple.android.music.library3.librarypin.p.e(bufferedReader, bufferedWriter);
                        bufferedReader.close();
                        processStart.destroy();
                        bufferedWriter.close();
                        if (file == null) {
                            return null;
                        }
                        String absolutePath = file.getAbsolutePath();
                        kotlin.jvm.internal.l.f(absolutePath, "getAbsolutePath(...)");
                        File file2 = new File(context.getFilesDir(), "AppleMusic");
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        String absolutePath2 = file2.getAbsolutePath();
                        kotlin.jvm.internal.l.f(absolutePath2, "getAbsolutePath(...)");
                        this.f16965a = 1;
                        Object objF = C4153i.F(absolutePath, absolutePath2, this);
                        return objF == aVar ? aVar : objF;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(bufferedReader, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    processStart.destroy();
                    throw th4;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    Bd.c.g(bufferedWriter, th5);
                    throw th6;
                }
            }
        } catch (IOException unused) {
            file = null;
        }
    }
}
