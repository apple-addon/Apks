package Oc;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements r<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.a f14931a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<Model> implements s<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f14935a = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a {
            public final ByteArrayInputStream a(String str) throws IllegalArgumentException {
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

        @Override // Oc.s
        public final r<Model, InputStream> c(v vVar) {
            return new e(this.f14935a);
        }
    }

    public e(b.a aVar) {
        this.f14931a = aVar;
    }

    @Override // Oc.r
    public final boolean a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // Oc.r
    public final r.a<Data> b(Model model, int i10, int i11, Ic.i iVar) {
        return new r.a<>(new p081dd.d(model), new a(model.toString(), this.f14931a));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.a f14933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteArrayInputStream f14934c;

        public a(String str, b.a aVar) {
            this.f14932a = str;
            this.f14933b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            try {
                this.f14934c.close();
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                ByteArrayInputStream byteArrayInputStreamA = this.f14933b.a(this.f14932a);
                this.f14934c = byteArrayInputStreamA;
                aVar.f(byteArrayInputStreamA);
            } catch (IllegalArgumentException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
