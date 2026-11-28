package Oc;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Oc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1816b<Data> implements r<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0155b<Data> f14925a;

    /* JADX INFO: renamed from: Oc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: Oc.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0154a implements InterfaceC0155b<ByteBuffer> {
            @Override // Oc.C1816b.InterfaceC0155b
            public final Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // Oc.C1816b.InterfaceC0155b
            public final ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // Oc.s
        public final r<byte[], ByteBuffer> c(v vVar) {
            return new C1816b(new C0154a());
        }
    }

    /* JADX INFO: renamed from: Oc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0155b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    /* JADX INFO: renamed from: Oc.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements s<byte[], InputStream> {

        /* JADX INFO: renamed from: Oc.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements InterfaceC0155b<InputStream> {
            @Override // Oc.C1816b.InterfaceC0155b
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // Oc.C1816b.InterfaceC0155b
            public final InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // Oc.s
        public final r<byte[], InputStream> c(v vVar) {
            return new C1816b(new a());
        }
    }

    public C1816b(InterfaceC0155b<Data> interfaceC0155b) {
        this.f14925a = interfaceC0155b;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(byte[] bArr) {
        return true;
    }

    @Override // Oc.r
    public final r.a b(byte[] bArr, int i10, int i11, Ic.i iVar) {
        byte[] bArr2 = bArr;
        return new r.a(new p081dd.d(bArr2), new c(bArr2, this.f14925a));
    }

    /* JADX INFO: renamed from: Oc.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f14926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC0155b<Data> f14927b;

        public c(byte[] bArr, InterfaceC0155b<Data> interfaceC0155b) {
            this.f14926a = bArr;
            this.f14927b = interfaceC0155b;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return this.f14927b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.f(this.f14927b.b(this.f14926a));
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
