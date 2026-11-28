package p149Gj;

import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Gj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1711b {

    /* JADX INFO: renamed from: a */
    public static final C1711b f5562a = new C1711b();

    /* JADX INFO: renamed from: b */
    public static final Charset f5563b;

    /* JADX INFO: renamed from: c */
    public static volatile Charset f5564c;

    /* JADX INFO: renamed from: d */
    public static volatile Charset f5565d;

    static {
        Charset charsetForName = Charset.forName(C16311C.UTF8_NAME);
        C19981l.m26524f(charsetForName, "forName(...)");
        f5563b = charsetForName;
        C19981l.m26524f(Charset.forName(C16311C.UTF16_NAME), "forName(...)");
        C19981l.m26524f(Charset.forName("UTF-16BE"), "forName(...)");
        C19981l.m26524f(Charset.forName(C16311C.UTF16LE_NAME), "forName(...)");
        C19981l.m26524f(Charset.forName(C16311C.ASCII_NAME), "forName(...)");
        C19981l.m26524f(Charset.forName(C16311C.ISO88591_NAME), "forName(...)");
    }
}
