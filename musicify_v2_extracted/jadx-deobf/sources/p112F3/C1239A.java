package p112F3;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: F3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1239A implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1248f f3714a;

    /* JADX INFO: renamed from: b */
    public long f3715b;

    /* JADX INFO: renamed from: c */
    public Uri f3716c;

    /* JADX INFO: renamed from: d */
    public Map<String, List<String>> f3717d;

    public C1239A(InterfaceC1248f interfaceC1248f) {
        interfaceC1248f.getClass();
        this.f3714a = interfaceC1248f;
        this.f3716c = Uri.EMPTY;
        this.f3717d = Collections.EMPTY_MAP;
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        this.f3714a.mo2165a(interfaceC1241C);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws IOException {
        InterfaceC1248f interfaceC1248f = this.f3714a;
        this.f3716c = c1256n.f3770a;
        this.f3717d = Collections.EMPTY_MAP;
        try {
            return interfaceC1248f.mo2166b(c1256n);
        } finally {
            Uri uri = interfaceC1248f.getUri();
            if (uri != null) {
                this.f3716c = uri;
            }
            this.f3717d = interfaceC1248f.getResponseHeaders();
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws IOException {
        this.f3714a.close();
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f3714a.getResponseHeaders();
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f3714a.getUri();
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f3714a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f3715b += (long) i12;
        }
        return i12;
    }
}
