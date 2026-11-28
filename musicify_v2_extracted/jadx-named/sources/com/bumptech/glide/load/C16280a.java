package com.bumptech.glide.load;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p245Lc.C3498g;
import p369Rc.C5109x;
import p622ed.C18268a;

/* JADX INFO: renamed from: com.bumptech.glide.load.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16280a {
    /* JADX INFO: renamed from: a */
    public static int m20117a(ArrayList arrayList, InputStream inputStream, C3498g c3498g) throws IOException {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new C5109x(inputStream, c3498g);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    int iMo7386d = ((ImageHeaderParser) arrayList.get(i10)).mo7386d(inputStream, c3498g);
                    inputStream.reset();
                    if (iMo7386d != -1) {
                        return iMo7386d;
                    }
                } catch (Throwable th2) {
                    inputStream.reset();
                    throw th2;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static ImageHeaderParser.ImageType m20118b(ArrayList arrayList, InputStream inputStream, C3498g c3498g) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C5109x(inputStream, c3498g);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ImageHeaderParser.ImageType imageTypeMo7385c = ((ImageHeaderParser) arrayList.get(i10)).mo7385c(inputStream);
                inputStream.reset();
                if (imageTypeMo7385c != ImageHeaderParser.ImageType.UNKNOWN) {
                    return imageTypeMo7385c;
                }
            } catch (Throwable th2) {
                inputStream.reset();
                throw th2;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* JADX INFO: renamed from: c */
    public static ImageHeaderParser.ImageType m20119c(ArrayList arrayList, ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ImageHeaderParser.ImageType imageTypeMo7384b = ((ImageHeaderParser) arrayList.get(i10)).mo7384b(byteBuffer);
                AtomicReference<byte[]> atomicReference = C18268a.f58733a;
                if (imageTypeMo7384b != ImageHeaderParser.ImageType.UNKNOWN) {
                    return imageTypeMo7384b;
                }
            } catch (Throwable th2) {
                AtomicReference<byte[]> atomicReference2 = C18268a.f58733a;
                throw th2;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
