package p450Vc;

import android.util.Log;
import com.bumptech.glide.load.C16280a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.C3498g;

/* JADX INFO: renamed from: Vc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7181i implements InterfaceC2366k<InputStream, C7175c> {

    /* JADX INFO: renamed from: a */
    public final ArrayList f24474a;

    /* JADX INFO: renamed from: b */
    public final C7173a f24475b;

    /* JADX INFO: renamed from: c */
    public final C3498g f24476c;

    public C7181i(ArrayList arrayList, C7173a c7173a, C3498g c3498g) {
        this.f24474a = arrayList;
        this.f24475b = c7173a;
        this.f24476c = c3498g;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(InputStream inputStream, C2364i c2364i) throws IOException {
        return !((Boolean) c2364i.m3733c(C7180h.f24473b)).booleanValue() && C16280a.m20118b(this.f24474a, inputStream, this.f24476c) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<C7175c> mo3735b(InputStream inputStream, int i10, int i11, C2364i c2364i) throws IOException {
        byte[] byteArray;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        try {
            byte[] bArr = new byte[C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK];
            while (true) {
                int i12 = inputStream2.read(bArr);
                if (i12 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i12);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f24475b.mo3735b(ByteBuffer.wrap(byteArray), i10, i11, c2364i);
    }
}
