package com.apple.android.music.utils;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p149Gj.C1708A;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.utils.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppUtil$zipFiles$3", m24904f = "AppUtil.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15583r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52780a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f52781b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15583r(String str, String str2, Continuation<? super C15583r> continuation) {
        super(2, continuation);
        this.f52780a = str;
        this.f52781b = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15583r(this.f52780a, this.f52781b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C15583r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        String separator = File.separator;
        C19981l.m26524f(separator, "separator");
        String str = this.f52780a;
        String strSubstring = str.substring(C1708A.m2862S(str, separator, 0, 6) + 1);
        C19981l.m26524f(strSubstring, "substring(...)");
        C15564i c15564i = C15564i.f52666a;
        if (C1708A.m2849F(strSubstring, ".", false)) {
            strSubstring = strSubstring.substring(0, C1708A.m2861R(strSubstring, '.', 0, 6));
            C19981l.m26524f(strSubstring, "substring(...)");
        }
        String strM2299c = C1365k.m2299c(new StringBuilder(), this.f52781b, separator, strSubstring.concat(".zip"));
        File file = new File(strM2299c);
        file.exists();
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(file.exists() ? new FileOutputStream(file) : new FileOutputStream(strM2299c)));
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
                return strM2299c;
            }
            zipOutputStream.write(bArr, 0, i10);
        }
    }
}
