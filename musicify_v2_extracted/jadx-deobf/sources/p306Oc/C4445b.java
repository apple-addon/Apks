package p306Oc;

import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4445b<Data> implements InterfaceC4461r<byte[], Data> {

    /* JADX INFO: renamed from: a */
    public final b<Data> f15114a;

    /* JADX INFO: renamed from: Oc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: Oc.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26002a implements b<ByteBuffer> {
            @Override // p306Oc.C4445b.b
            /* JADX INFO: renamed from: a */
            public final Class<ByteBuffer> mo6764a() {
                return ByteBuffer.class;
            }

            @Override // p306Oc.C4445b.b
            /* JADX INFO: renamed from: b */
            public final ByteBuffer mo6765b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<byte[], ByteBuffer> mo6762c(C4465v c4465v) {
            return new C4445b(new C26002a());
        }
    }

    /* JADX INFO: renamed from: Oc.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<Data> {
        /* JADX INFO: renamed from: a */
        Class<Data> mo6764a();

        /* JADX INFO: renamed from: b */
        Data mo6765b(byte[] bArr);
    }

    /* JADX INFO: renamed from: Oc.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements InterfaceC4462s<byte[], InputStream> {

        /* JADX INFO: renamed from: Oc.b$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements b<InputStream> {
            @Override // p306Oc.C4445b.b
            /* JADX INFO: renamed from: a */
            public final Class<InputStream> mo6764a() {
                return InputStream.class;
            }

            @Override // p306Oc.C4445b.b
            /* JADX INFO: renamed from: b */
            public final InputStream mo6765b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<byte[], InputStream> mo6762c(C4465v c4465v) {
            return new C4445b(new a());
        }
    }

    public C4445b(b<Data> bVar) {
        this.f15114a = bVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(byte[] bArr) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(byte[] bArr, int i10, int i11, C2364i c2364i) {
        byte[] bArr2 = bArr;
        return new InterfaceC4461r.a(new C18096d(bArr2), new c(bArr2, this.f15114a));
    }

    /* JADX INFO: renamed from: Oc.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<Data> implements InterfaceC16285d<Data> {

        /* JADX INFO: renamed from: a */
        public final byte[] f15115a;

        /* JADX INFO: renamed from: b */
        public final b<Data> f15116b;

        public c(byte[] bArr, b<Data> bVar) {
            this.f15115a = bArr;
            this.f15116b = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<Data> mo3227a() {
            return this.f15116b.mo6764a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super Data> aVar) {
            aVar.mo5121f(this.f15116b.mo6765b(this.f15115a));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
        }
    }
}
