package J4;

import C3.InterfaceC0989g;
import android.graphics.Bitmap;
import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: J4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1389e implements InterfaceC0989g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0989g f8482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f8483b;

    public C1389e(InterfaceC0989g interfaceC0989g) {
        this.f8482a = interfaceC0989g;
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> a(p509z3.y yVar) {
        Uri uri;
        byte[] bArr;
        a aVar = this.f8483b;
        if (aVar != null && (((uri = aVar.f8485b) != null && uri.equals(yVar.f87181n)) || ((bArr = aVar.f8484a) != null && Arrays.equals(bArr, yVar.f87179k)))) {
            Zf.q<Bitmap> qVar = this.f8483b.f8486c;
            qVar.getClass();
            return qVar;
        }
        Zf.q<Bitmap> qVarA = this.f8482a.a(yVar);
        if (qVarA == null) {
            return null;
        }
        this.f8483b = new a(yVar, qVarA);
        return qVarA;
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> b(Uri uri) {
        Uri uri2;
        a aVar = this.f8483b;
        if (aVar == null || (uri2 = aVar.f8485b) == null || !uri2.equals(uri)) {
            Zf.q<Bitmap> qVarB = this.f8482a.b(uri);
            this.f8483b = new a(uri, qVarB);
            return qVarB;
        }
        Zf.q<Bitmap> qVar = this.f8483b.f8486c;
        qVar.getClass();
        return qVar;
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> c(byte[] bArr) {
        byte[] bArr2;
        a aVar = this.f8483b;
        if (aVar == null || (bArr2 = aVar.f8484a) == null || !Arrays.equals(bArr2, bArr)) {
            Zf.q<Bitmap> qVarC = this.f8482a.c(bArr);
            this.f8483b = new a(bArr, qVarC);
            return qVarC;
        }
        Zf.q<Bitmap> qVar = this.f8483b.f8486c;
        qVar.getClass();
        return qVar;
    }

    /* JADX INFO: renamed from: J4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f8484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f8485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Zf.q<Bitmap> f8486c;

        public a(byte[] bArr, Zf.q qVar) {
            this.f8484a = bArr;
            this.f8485b = null;
            this.f8486c = qVar;
        }

        public a(Uri uri, Zf.q qVar) {
            this.f8484a = null;
            this.f8485b = uri;
            this.f8486c = qVar;
        }

        public a(p509z3.y yVar, Zf.q qVar) {
            this.f8484a = yVar.f87179k;
            this.f8485b = yVar.f87181n;
            this.f8486c = qVar;
        }
    }
}
