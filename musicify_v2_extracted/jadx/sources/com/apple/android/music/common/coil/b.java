package com.apple.android.music.common.coil;

import J3.C1334e;
import Nj.C1699g;
import Nj.Y;
import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p020ai.n;
import p020ai.r;
import p178i6.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f41364a = new b();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41365a;

        static {
            int[] iArr = new int[com.apple.android.music.common.coil.a.values().length];
            try {
                iArr[com.apple.android.music.common.coil.a.JPG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.common.coil.a.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41365a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final Object a(Context context, String str, int i10, int i11, com.apple.android.music.common.coil.a aVar, String str2, p150gi.c cVar) {
        c cVar2;
        com.apple.android.music.common.coil.a aVar2;
        String str3;
        Throwable th2;
        Exception exc;
        FileOutputStream fileOutputStream;
        Bitmap.CompressFormat compressFormat;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i12 = cVar2.f41372g;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                cVar2.f41372g = i12 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objF = cVar2.f41370e;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = cVar2.f41372g;
        if (i13 == 0) {
            r.b(objF);
            System.currentTimeMillis();
            Xj.c cVar3 = Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            aVar2 = aVar;
            d dVar = new d(context, str, i10, i11, aVar2, null);
            cVar2.f41366a = this;
            cVar2.f41367b = context;
            cVar2.f41368c = aVar2;
            str3 = str2;
            cVar2.f41369d = str3;
            cVar2.f41372g = 1;
            objF = C1699g.f(bVar, dVar, cVar2);
            if (objF == aVar3) {
                return aVar3;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = cVar2.f41369d;
            com.apple.android.music.common.coil.a aVar4 = cVar2.f41368c;
            Context context2 = cVar2.f41367b;
            b bVar2 = cVar2.f41366a;
            r.b(objF);
            aVar2 = aVar4;
            context = context2;
            str3 = str4;
            this = bVar2;
        }
        p178i6.h hVar = (p178i6.h) objF;
        System.currentTimeMillis();
        ?? r10 = 0;
        if (!(hVar instanceof o)) {
            if (!(hVar instanceof p178i6.e)) {
                throw new n();
            }
            p178i6.e eVar = (p178i6.e) hVar;
            Throwable cause = eVar.f59582c.getCause();
            Throwable th3 = eVar.f59582c;
            th3.getMessage();
            Objects.toString(cause);
            th3.printStackTrace();
            return null;
        }
        Bitmap bitmapB = p292o2.b.b(((o) hVar).f59657a, 0, 0, 7);
        this.getClass();
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        String strA = C1334e.a(externalFilesDir.getAbsolutePath(), "/", str3);
        File file = new File(strA);
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    int i14 = a.f41365a[aVar2.ordinal()];
                    if (i14 == 1) {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    } else {
                        if (i14 != 2) {
                            throw new n();
                        }
                        compressFormat = Bitmap.CompressFormat.PNG;
                    }
                    bitmapB.compress(compressFormat, 100, fileOutputStream);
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
                r10 = strA;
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
