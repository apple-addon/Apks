package Gj;

import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Gj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1150b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1150b f5516a = new C1150b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f5517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Charset f5518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Charset f5519d;

    static {
        Charset charsetForName = Charset.forName(C.UTF8_NAME);
        kotlin.jvm.internal.l.f(charsetForName, "forName(...)");
        f5517b = charsetForName;
        kotlin.jvm.internal.l.f(Charset.forName(C.UTF16_NAME), "forName(...)");
        kotlin.jvm.internal.l.f(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.l.f(Charset.forName(C.UTF16LE_NAME), "forName(...)");
        kotlin.jvm.internal.l.f(Charset.forName(C.ASCII_NAME), "forName(...)");
        kotlin.jvm.internal.l.f(Charset.forName(C.ISO88591_NAME), "forName(...)");
    }
}
