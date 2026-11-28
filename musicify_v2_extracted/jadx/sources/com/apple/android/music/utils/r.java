package com.apple.android.music.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$zipFiles$3", f = "AppUtil.kt", l = {}, m = "invokeSuspend")
public final class r extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f51397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51398b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, String str2, Continuation<? super r> continuation) {
        super(2, continuation);
        this.f51397a = str;
        this.f51398b = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r(this.f51397a, this.f51398b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
        return ((r) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        String separator = File.separator;
        kotlin.jvm.internal.l.f(separator, "separator");
        String str = this.f51397a;
        String strSubstring = str.substring(Gj.A.S(str, separator, 0, 6) + 1);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        C4153i c4153i = C4153i.f51285a;
        if (Gj.A.F(strSubstring, ".", false)) {
            strSubstring = strSubstring.substring(0, Gj.A.R(strSubstring, '.', 0, 6));
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        }
        String strC = F9.k.c(new StringBuilder(), this.f51398b, separator, strSubstring.concat(".zip"));
        File file = new File(strC);
        file.exists();
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(file.exists() ? new FileOutputStream(file) : new FileOutputStream(strC)));
        byte[] bArr = new byte[80000];
        FileInputStream fileInputStream = new FileInputStream(str);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, 80000);
        zipOutputStream.putNextEntry(new ZipEntry(strSubstring));
        while (true) {
            int i10 = bufferedInputStream.read(bArr, 0, 80000);
            if (i10 == -1) {
                bufferedInputStream.close();
                zipOutputStream.close();
                fileInputStream.close();
                return strC;
            }
            zipOutputStream.write(bArr, 0, i10);
        }
    }
}
