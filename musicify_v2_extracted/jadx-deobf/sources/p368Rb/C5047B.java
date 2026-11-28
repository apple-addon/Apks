package p368Rb;

import ai.C8541r;
import android.content.Context;
import android.os.Build;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p035Bd.C0354c;
import p149Gj.C1711b;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rb.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.UtilsKt$captureLogsToZip$2", m24904f = "Utils.kt", m24905l = {512}, m24906m = "invokeSuspend")
public final class C5047B extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f17181a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f17182b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5047B(Context context, Continuation<? super C5047B> continuation) {
        super(2, continuation);
        this.f17182b = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5047B(this.f17182b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C5047B) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f17181a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        List<String> list = C5054I.f17205a;
        Context context = this.f17182b;
        File file = new File(context.getFilesDir(), "logcat.txt");
        try {
            Charset charset = C1711b.f5563b;
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), C16311C.ROLE_FLAG_EASY_TO_READ);
            try {
                C20306a c20306aM6770h = C4446c.m6770h();
                String str = Build.BRAND;
                String str2 = Build.MANUFACTURER;
                if (str == null) {
                    C19981l.m26522d(str2);
                    str = str2;
                }
                bufferedWriter.append((CharSequence) ("Issue found on: " + str + " " + c20306aM6770h.m26778c() + " " + Build.VERSION.RELEASE)).append('\n');
                bufferedWriter.append('\n');
                Process processStart = new ProcessBuilder(C5054I.f17205a).redirectErrorStream(true).start();
                try {
                    InputStream inputStream = processStart.getInputStream();
                    C19981l.m26524f(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), C16311C.ROLE_FLAG_EASY_TO_READ);
                    try {
                        C13018p.m16742e(bufferedReader, bufferedWriter);
                        bufferedReader.close();
                        processStart.destroy();
                        bufferedWriter.close();
                        if (file == null) {
                            return null;
                        }
                        String absolutePath = file.getAbsolutePath();
                        C19981l.m26524f(absolutePath, "getAbsolutePath(...)");
                        File file2 = new File(context.getFilesDir(), "AppleMusic");
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        String absolutePath2 = file2.getAbsolutePath();
                        C19981l.m26524f(absolutePath2, "getAbsolutePath(...)");
                        this.f17181a = 1;
                        Object objM19417F = C15564i.m19417F(absolutePath, absolutePath2, this);
                        return objM19417F == enumC18475a ? enumC18475a : objM19417F;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(bufferedReader, th2);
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
                    C0354c.m563g(bufferedWriter, th5);
                    throw th6;
                }
            }
        } catch (IOException unused) {
            file = null;
        }
    }
}
