package p196J4;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.Arrays;
import p047C3.InterfaceC0524g;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25746y;

/* JADX INFO: renamed from: J4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2692e implements InterfaceC0524g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0524g f8577a;

    /* JADX INFO: renamed from: b */
    public a f8578b;

    public C2692e(InterfaceC0524g interfaceC0524g) {
        this.f8577a = interfaceC0524g;
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC8297q<Bitmap> mo1016a(C25746y c25746y) {
        Uri uri;
        byte[] bArr;
        a aVar = this.f8578b;
        if (aVar != null && (((uri = aVar.f8580b) != null && uri.equals(c25746y.f89123n)) || ((bArr = aVar.f8579a) != null && Arrays.equals(bArr, c25746y.f89120k)))) {
            InterfaceFutureC8297q<Bitmap> interfaceFutureC8297q = this.f8578b.f8581c;
            interfaceFutureC8297q.getClass();
            return interfaceFutureC8297q;
        }
        InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1016a = this.f8577a.mo1016a(c25746y);
        if (interfaceFutureC8297qMo1016a == null) {
            return null;
        }
        this.f8578b = new a(c25746y, interfaceFutureC8297qMo1016a);
        return interfaceFutureC8297qMo1016a;
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC8297q<Bitmap> mo1017b(Uri uri) {
        Uri uri2;
        a aVar = this.f8578b;
        if (aVar == null || (uri2 = aVar.f8580b) == null || !uri2.equals(uri)) {
            InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1017b = this.f8577a.mo1017b(uri);
            this.f8578b = new a(uri, interfaceFutureC8297qMo1017b);
            return interfaceFutureC8297qMo1017b;
        }
        InterfaceFutureC8297q<Bitmap> interfaceFutureC8297q = this.f8578b.f8581c;
        interfaceFutureC8297q.getClass();
        return interfaceFutureC8297q;
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC8297q<Bitmap> mo1018c(byte[] bArr) {
        byte[] bArr2;
        a aVar = this.f8578b;
        if (aVar == null || (bArr2 = aVar.f8579a) == null || !Arrays.equals(bArr2, bArr)) {
            InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1018c = this.f8577a.mo1018c(bArr);
            this.f8578b = new a(bArr, interfaceFutureC8297qMo1018c);
            return interfaceFutureC8297qMo1018c;
        }
        InterfaceFutureC8297q<Bitmap> interfaceFutureC8297q = this.f8578b.f8581c;
        interfaceFutureC8297q.getClass();
        return interfaceFutureC8297q;
    }

    /* JADX INFO: renamed from: J4.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f8579a;

        /* JADX INFO: renamed from: b */
        public final Uri f8580b;

        /* JADX INFO: renamed from: c */
        public final InterfaceFutureC8297q<Bitmap> f8581c;

        public a(byte[] bArr, InterfaceFutureC8297q interfaceFutureC8297q) {
            this.f8579a = bArr;
            this.f8580b = null;
            this.f8581c = interfaceFutureC8297q;
        }

        public a(Uri uri, InterfaceFutureC8297q interfaceFutureC8297q) {
            this.f8579a = null;
            this.f8580b = uri;
            this.f8581c = interfaceFutureC8297q;
        }

        public a(C25746y c25746y, InterfaceFutureC8297q interfaceFutureC8297q) {
            this.f8579a = c25746y.f89120k;
            this.f8580b = c25746y.f89123n;
            this.f8581c = interfaceFutureC8297q;
        }
    }
}
