package Vc;

import Ic.k;
import Kc.v;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements k<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f24155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f24156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.g f24157c;

    public i(ArrayList arrayList, a aVar, Lc.g gVar) {
        this.f24155a = arrayList;
        this.f24156b = aVar;
        this.f24157c = gVar;
    }

    @Override // Ic.k
    public final boolean a(InputStream inputStream, Ic.i iVar) throws IOException {
        return !((Boolean) iVar.c(h.f24154b)).booleanValue() && com.bumptech.glide.load.a.b(this.f24155a, inputStream, this.f24157c) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // Ic.k
    public final v<c> b(InputStream inputStream, int i10, int i11, Ic.i iVar) throws IOException {
        byte[] byteArray;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(C.ROLE_FLAG_HAS_CHAPTER_TRACK);
        try {
            byte[] bArr = new byte[C.ROLE_FLAG_HAS_CHAPTER_TRACK];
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
        return this.f24156b.b(ByteBuffer.wrap(byteArray), i10, i11, iVar);
    }
}
