package Tf;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f21486a;

    static {
        Charset.forName(C.ASCII_NAME);
        Charset.forName(C.ISO88591_NAME);
        f21486a = Charset.forName(C.UTF8_NAME);
        Charset.forName("UTF-16BE");
        Charset.forName(C.UTF16LE_NAME);
        Charset.forName(C.UTF16_NAME);
    }
}
