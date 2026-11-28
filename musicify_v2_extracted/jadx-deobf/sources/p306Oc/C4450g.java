package p306Oc;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4450g<Data> implements InterfaceC4461r<File, Data> {

    /* JADX INFO: renamed from: a */
    public final d<Data> f15135a;

    /* JADX INFO: renamed from: Oc.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> implements InterfaceC4462s<File, Data> {

        /* JADX INFO: renamed from: a */
        public final d<Data> f15136a;

        public a(d<Data> dVar) {
            this.f15136a = dVar;
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<File, Data> mo6762c(C4465v c4465v) {
            return new C4450g(this.f15136a);
        }
    }

    /* JADX INFO: renamed from: Oc.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a<ParcelFileDescriptor> {
    }

    /* JADX INFO: renamed from: Oc.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<Data> {
        /* JADX INFO: renamed from: a */
        Class<Data> mo6780a();

        /* JADX INFO: renamed from: b */
        void mo6781b(Data data) throws IOException;

        /* JADX INFO: renamed from: c */
        Data mo6782c(File file) throws FileNotFoundException;
    }

    /* JADX INFO: renamed from: Oc.g$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends a<InputStream> {
    }

    public C4450g(d<Data> dVar) {
        this.f15135a = dVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(File file) {
        return true;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(File file, int i10, int i11, C2364i c2364i) {
        File file2 = file;
        return new InterfaceC4461r.a(new C18096d(file2), new c(file2, this.f15135a));
    }

    /* JADX INFO: renamed from: Oc.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<Data> implements InterfaceC16285d<Data> {

        /* JADX INFO: renamed from: a */
        public final File f15137a;

        /* JADX INFO: renamed from: b */
        public final d<Data> f15138b;

        /* JADX INFO: renamed from: c */
        public Data f15139c;

        public c(File file, d<Data> dVar) {
            this.f15137a = file;
            this.f15138b = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<Data> mo3227a() {
            return this.f15138b.mo6780a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
            Data data = this.f15139c;
            if (data != null) {
                try {
                    this.f15138b.mo6781b(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super Data> aVar) {
            try {
                Data dataMo6782c = this.f15138b.mo6782c(this.f15137a);
                this.f15139c = dataMo6782c;
                aVar.mo5121f(dataMo6782c);
            } catch (FileNotFoundException e10) {
                Log.isLoggable("FileLoader", 3);
                aVar.mo5120c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
        }
    }
}
