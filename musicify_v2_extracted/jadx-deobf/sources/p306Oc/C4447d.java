package p306Oc;

import android.util.Log;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p604dd.C18096d;
import p622ed.C18268a;

/* JADX INFO: renamed from: Oc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4447d implements InterfaceC4461r<File, ByteBuffer> {

    /* JADX INFO: renamed from: Oc.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC4462s<File, ByteBuffer> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<File, ByteBuffer> mo6762c(C4465v c4465v) {
            return new C4447d();
        }
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(File file) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<ByteBuffer> mo6760b(File file, int i10, int i11, C2364i c2364i) {
        File file2 = file;
        return new InterfaceC4461r.a<>(new C18096d(file2), new a(file2));
    }

    /* JADX INFO: renamed from: Oc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC16285d<ByteBuffer> {

        /* JADX INFO: renamed from: a */
        public final File f15119a;

        public a(File file) {
            this.f15119a = file;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<ByteBuffer> mo3227a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super ByteBuffer> aVar) {
            try {
                aVar.mo5121f(C18268a.m24278a(this.f15119a));
            } catch (IOException e10) {
                Log.isLoggable("ByteBufferFileLoader", 3);
                aVar.mo5120c(e10);
            }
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
