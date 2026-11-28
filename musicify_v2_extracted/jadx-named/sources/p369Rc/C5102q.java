package p369Rc;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import p245Lc.C3498g;
import p421U2.C6582a;
import p622ed.C18268a;

/* JADX INFO: renamed from: Rc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5102q implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: a */
    public final int mo7383a(ByteBuffer byteBuffer, C3498g c3498g) throws IOException {
        AtomicReference<byte[]> atomicReference = C18268a.f58733a;
        return mo7386d(new C18268a.a(byteBuffer), c3498g);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: b */
    public final ImageHeaderParser.ImageType mo7384b(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: c */
    public final ImageHeaderParser.ImageType mo7385c(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: d */
    public final int mo7386d(InputStream inputStream, C3498g c3498g) throws IOException {
        int iM8881c = new C6582a(inputStream).m8881c();
        if (iM8881c == 0) {
            return -1;
        }
        return iM8881c;
    }
}
