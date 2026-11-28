package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import org.bytedeco.javacpp.BytePointer;

/* JADX INFO: renamed from: I6.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1316l extends V<p434v6.b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f7325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ContextCheckCallback f7326h;

    @Override // I6.V
    public final void u(p522zh.o<? super p434v6.b> oVar) {
        this.f7326h = new ContextCheckCallback(oVar, this.f7272d, this.f7271c);
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f7324f.get();
        byte[] bArr = this.f7325g;
        sVMediaLibraryNative.checkContext(0, new BytePointer(bArr), bArr.length, this.f7326h);
        this.f7326h.deallocate();
        this.f7326h = null;
    }
}
