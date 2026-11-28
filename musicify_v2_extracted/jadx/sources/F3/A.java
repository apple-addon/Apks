package F3;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f3706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<String, List<String>> f3707d;

    public A(f fVar) {
        fVar.getClass();
        this.f3704a = fVar;
        this.f3706c = Uri.EMPTY;
        this.f3707d = Collections.EMPTY_MAP;
    }

    @Override // F3.f
    public final void a(C c10) {
        c10.getClass();
        this.f3704a.a(c10);
    }

    @Override // F3.f
    public final long b(n nVar) throws IOException {
        f fVar = this.f3704a;
        this.f3706c = nVar.f3759a;
        this.f3707d = Collections.EMPTY_MAP;
        try {
            return fVar.b(nVar);
        } finally {
            Uri uri = fVar.getUri();
            if (uri != null) {
                this.f3706c = uri;
            }
            this.f3707d = fVar.getResponseHeaders();
        }
    }

    @Override // F3.f
    public final void close() throws IOException {
        this.f3704a.close();
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f3704a.getResponseHeaders();
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f3704a.getUri();
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f3704a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f3705b += (long) i12;
        }
        return i12;
    }
}
