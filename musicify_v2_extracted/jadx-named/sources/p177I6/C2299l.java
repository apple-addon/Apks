package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import org.bytedeco.javacpp.BytePointer;
import p1000zh.InterfaceC25929o;
import p911v6.C23671b;

/* JADX INFO: renamed from: I6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2299l extends AbstractC2287V<C23671b> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7400f;

    /* JADX INFO: renamed from: g */
    public byte[] f7401g;

    /* JADX INFO: renamed from: h */
    public ContextCheckCallback f7402h;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C23671b> interfaceC25929o) {
        this.f7402h = new ContextCheckCallback(interfaceC25929o, this.f7347d, this.f7346c);
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f7400f.get();
        byte[] bArr = this.f7401g;
        sVMediaLibraryNative.checkContext(0, new BytePointer(bArr), bArr.length, this.f7402h);
        this.f7402h.deallocate();
        this.f7402h = null;
    }
}
