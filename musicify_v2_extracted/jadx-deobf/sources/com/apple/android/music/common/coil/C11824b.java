package com.apple.android.music.common.coil;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p195J3.C2495e;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p688i6.AbstractC19103h;
import p688i6.C19100e;
import p688i6.C19110o;
import p787o2.C21041b;

/* JADX INFO: renamed from: com.apple.android.music.common.coil.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11824b {

    /* JADX INFO: renamed from: a */
    public static final C11824b f42556a = new C11824b();

    /* JADX INFO: renamed from: com.apple.android.music.common.coil.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42557a;

        static {
            int[] iArr = new int[EnumC11823a.values().length];
            try {
                iArr[EnumC11823a.JPG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11823a.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42557a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX INFO: renamed from: a */
    public final Object m16012a(Context context, String str, int i10, int i11, EnumC11823a enumC11823a, String str2, AbstractC18775c abstractC18775c) {
        C11825c c11825c;
        EnumC11823a enumC11823a2;
        String str3;
        Throwable th2;
        Exception exc;
        FileOutputStream fileOutputStream;
        Bitmap.CompressFormat compressFormat;
        if (abstractC18775c instanceof C11825c) {
            c11825c = (C11825c) abstractC18775c;
            int i12 = c11825c.f42564g;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c11825c.f42564g = i12 - Integer.MIN_VALUE;
            } else {
                c11825c = new C11825c(this, abstractC18775c);
            }
        } else {
            c11825c = new C11825c(this, abstractC18775c);
        }
        Object objM6224f = c11825c.f42562e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c11825c.f42564g;
        if (i13 == 0) {
            C8541r.m11034b(objM6224f);
            System.currentTimeMillis();
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            enumC11823a2 = enumC11823a;
            C11826d c11826d = new C11826d(context, str, i10, i11, enumC11823a2, null);
            c11825c.f42558a = this;
            c11825c.f42559b = context;
            c11825c.f42560c = enumC11823a2;
            str3 = str2;
            c11825c.f42561d = str3;
            c11825c.f42564g = 1;
            objM6224f = C4101g.m6224f(executorC7857b, c11826d, c11825c);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = c11825c.f42561d;
            EnumC11823a enumC11823a3 = c11825c.f42560c;
            Context context2 = c11825c.f42559b;
            C11824b c11824b = c11825c.f42558a;
            C8541r.m11034b(objM6224f);
            enumC11823a2 = enumC11823a3;
            context = context2;
            str3 = str4;
            this = c11824b;
        }
        AbstractC19103h abstractC19103h = (AbstractC19103h) objM6224f;
        System.currentTimeMillis();
        ?? r10 = 0;
        if (!(abstractC19103h instanceof C19110o)) {
            if (!(abstractC19103h instanceof C19100e)) {
                throw new C8537n();
            }
            C19100e c19100e = (C19100e) abstractC19103h;
            Throwable cause = c19100e.f61145c.getCause();
            Throwable th3 = c19100e.f61145c;
            th3.getMessage();
            Objects.toString(cause);
            th3.printStackTrace();
            return null;
        }
        Bitmap bitmapM27806b = C21041b.m27806b(((C19110o) abstractC19103h).f61225a, 0, 0, 7);
        this.getClass();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        String strM3980a = C2495e.m3980a(externalFilesDir.getAbsolutePath(), "/", str3);
        File file = new File(strM3980a);
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    int i14 = a.f42557a[enumC11823a2.ordinal()];
                    if (i14 == 1) {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    } else {
                        if (i14 != 2) {
                            throw new C8537n();
                        }
                        compressFormat = Bitmap.CompressFormat.PNG;
                    }
                    bitmapM27806b.compress(compressFormat, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    try {
                        fileOutputStream.close();
                        return file;
                    } catch (IOException e10) {
                        e10.getMessage();
                        return file;
                    }
                } catch (Exception e11) {
                    exc = e11;
                    exc.getMessage();
                    if (fileOutputStream == null) {
                        return null;
                    }
                    try {
                        fileOutputStream.close();
                        return null;
                    } catch (IOException e12) {
                        e12.getMessage();
                        return null;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                r10 = strM3980a;
                if (r10 != 0) {
                    throw th2;
                }
                try {
                    r10.close();
                    throw th2;
                } catch (IOException e13) {
                    e13.getMessage();
                    throw th2;
                }
            }
        } catch (Exception e14) {
            exc = e14;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th2 = th5;
            if (r10 != 0) {
                throw th2;
            }
            r10.close();
            throw th2;
        }
    }
}
