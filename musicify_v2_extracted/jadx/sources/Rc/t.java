package Rc;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface t {

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.bumptech.glide.load.data.k f17149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Lc.g f17150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f17151c;

        public b(p103ed.j jVar, ArrayList arrayList, Lc.g gVar) {
            P0.o.h(gVar, "Argument must not be null");
            this.f17150b = gVar;
            P0.o.h(arrayList, "Argument must not be null");
            this.f17151c = arrayList;
            this.f17149a = new com.bumptech.glide.load.data.k(jVar, gVar);
        }

        @Override // Rc.t
        public final Bitmap a(BitmapFactory.Options options) throws IOException {
            x xVar = this.f17149a.f52446a;
            xVar.reset();
            return BitmapFactory.decodeStream(xVar, null, options);
        }

        @Override // Rc.t
        public final void b() {
            x xVar = this.f17149a.f52446a;
            synchronized (xVar) {
                xVar.f17161c = xVar.f17159a.length;
            }
        }

        @Override // Rc.t
        public final int c() throws IOException {
            x xVar = this.f17149a.f52446a;
            xVar.reset();
            return com.bumptech.glide.load.a.a(this.f17151c, xVar, this.f17150b);
        }

        @Override // Rc.t
        public final ImageHeaderParser.ImageType d() throws IOException {
            x xVar = this.f17149a.f52446a;
            xVar.reset();
            return com.bumptech.glide.load.a.b(this.f17151c, xVar, this.f17150b);
        }
    }

    Bitmap a(BitmapFactory.Options options) throws IOException;

    void b();

    int c() throws IOException;

    ImageHeaderParser.ImageType d() throws IOException;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f17146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f17147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Lc.g f17148c;

        public a(ByteBuffer byteBuffer, ArrayList arrayList, Lc.g gVar) {
            this.f17146a = byteBuffer;
            this.f17147b = arrayList;
            this.f17148c = gVar;
        }

        @Override // Rc.t
        public final Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(new p103ed.a.C0674a(p103ed.a.c(this.f17146a)), null, options);
        }

        @Override // Rc.t
        public final int c() throws IOException {
            ByteBuffer byteBufferC = p103ed.a.c(this.f17146a);
            Lc.g gVar = this.f17148c;
            if (byteBufferC != null) {
                ArrayList arrayList = this.f17147b;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    try {
                        int iA = ((ImageHeaderParser) arrayList.get(i10)).a(byteBufferC, gVar);
                        if (iA != -1) {
                            return iA;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return -1;
        }

        @Override // Rc.t
        public final ImageHeaderParser.ImageType d() throws IOException {
            return com.bumptech.glide.load.a.c(this.f17147b, p103ed.a.c(this.f17146a));
        }

        @Override // Rc.t
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.g f17152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f17153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ParcelFileDescriptorRewinder f17154c;

        public c(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, Lc.g gVar) {
            P0.o.h(gVar, "Argument must not be null");
            this.f17152a = gVar;
            P0.o.h(arrayList, "Argument must not be null");
            this.f17153b = arrayList;
            this.f17154c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // Rc.t
        public final Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f17154c.c().getFileDescriptor(), null, options);
        }

        @Override // Rc.t
        public final int c() throws Throwable {
            ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = this.f17154c;
            Lc.g gVar = this.f17152a;
            ArrayList arrayList = this.f17153b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageHeaderParser imageHeaderParser = (ImageHeaderParser) arrayList.get(i10);
                x xVar = null;
                try {
                    x xVar2 = new x(new FileInputStream(parcelFileDescriptorRewinder.c().getFileDescriptor()), gVar);
                    try {
                        int iD = imageHeaderParser.d(xVar2, gVar);
                        xVar2.b();
                        parcelFileDescriptorRewinder.c();
                        if (iD != -1) {
                            return iD;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        xVar = xVar2;
                        if (xVar != null) {
                            xVar.b();
                        }
                        parcelFileDescriptorRewinder.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            return -1;
        }

        @Override // Rc.t
        public final ImageHeaderParser.ImageType d() throws Throwable {
            ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = this.f17154c;
            Lc.g gVar = this.f17152a;
            ArrayList arrayList = this.f17153b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageHeaderParser imageHeaderParser = (ImageHeaderParser) arrayList.get(i10);
                x xVar = null;
                try {
                    x xVar2 = new x(new FileInputStream(parcelFileDescriptorRewinder.c().getFileDescriptor()), gVar);
                    try {
                        ImageHeaderParser.ImageType imageTypeC = imageHeaderParser.c(xVar2);
                        xVar2.b();
                        parcelFileDescriptorRewinder.c();
                        if (imageTypeC != ImageHeaderParser.ImageType.UNKNOWN) {
                            return imageTypeC;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        xVar = xVar2;
                        if (xVar != null) {
                            xVar.b();
                        }
                        parcelFileDescriptorRewinder.c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            return ImageHeaderParser.ImageType.UNKNOWN;
        }

        @Override // Rc.t
        public final void b() {
        }
    }
}
