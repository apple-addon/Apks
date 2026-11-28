package p306Oc;

import android.util.Base64;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4448e<Model, Data> implements InterfaceC4461r<Model, Data> {

    /* JADX INFO: renamed from: a */
    public final b.a f15120a;

    /* JADX INFO: renamed from: Oc.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<Model> implements InterfaceC4462s<Model, InputStream> {

        /* JADX INFO: renamed from: a */
        public final a f15124a = new a();

        /* JADX INFO: renamed from: Oc.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a {
            /* JADX INFO: renamed from: a */
            public final ByteArrayInputStream m6776a(String str) throws IllegalArgumentException {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Model, InputStream> mo6762c(C4465v c4465v) {
            return new C4448e(this.f15124a);
        }
    }

    public C4448e(b.a aVar) {
        this.f15120a = aVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a<Data> mo6760b(Model model, int i10, int i11, C2364i c2364i) {
        return new InterfaceC4461r.a<>(new C18096d(model), new a(model.toString(), this.f15120a));
    }

    /* JADX INFO: renamed from: Oc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Data> implements InterfaceC16285d<Data> {

        /* JADX INFO: renamed from: a */
        public final String f15121a;

        /* JADX INFO: renamed from: b */
        public final b.a f15122b;

        /* JADX INFO: renamed from: c */
        public ByteArrayInputStream f15123c;

        public a(String str, b.a aVar) {
            this.f15121a = str;
            this.f15122b = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<Data> mo3227a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
            try {
                this.f15123c.close();
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super Data> aVar) {
            try {
                ByteArrayInputStream byteArrayInputStreamM6776a = this.f15122b.m6776a(this.f15121a);
                this.f15123c = byteArrayInputStreamM6776a;
                aVar.mo5121f(byteArrayInputStreamM6776a);
            } catch (IllegalArgumentException e10) {
                aVar.mo5120c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
        }
    }
}
