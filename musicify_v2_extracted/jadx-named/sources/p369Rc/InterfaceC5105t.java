package p369Rc;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C16280a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C16292k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p245Lc.C3498g;
import p315P0.C4569o;
import p622ed.C18268a;
import p622ed.C18277j;

/* JADX INFO: renamed from: Rc.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5105t {

    /* JADX INFO: renamed from: Rc.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC5105t {

        /* JADX INFO: renamed from: a */
        public final C16292k f17368a;

        /* JADX INFO: renamed from: b */
        public final C3498g f17369b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f17370c;

        public b(C18277j c18277j, ArrayList arrayList, C3498g c3498g) {
            C4569o.m6867h(c3498g, "Argument must not be null");
            this.f17369b = c3498g;
            C4569o.m6867h(arrayList, "Argument must not be null");
            this.f17370c = arrayList;
            this.f17368a = new C16292k(c18277j, c3498g);
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: a */
        public final Bitmap mo7401a(BitmapFactory.Options options) throws IOException {
            C5109x c5109x = this.f17368a.f53862a;
            c5109x.reset();
            return BitmapFactory.decodeStream(c5109x, null, options);
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: b */
        public final void mo7402b() {
            C5109x c5109x = this.f17368a.f53862a;
            synchronized (c5109x) {
                c5109x.f17380c = c5109x.f17378a.length;
            }
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: c */
        public final int mo7403c() throws IOException {
            C5109x c5109x = this.f17368a.f53862a;
            c5109x.reset();
            return C16280a.m20117a(this.f17370c, c5109x, this.f17369b);
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: d */
        public final ImageHeaderParser.ImageType mo7404d() throws IOException {
            C5109x c5109x = this.f17368a.f53862a;
            c5109x.reset();
            return C16280a.m20118b(this.f17370c, c5109x, this.f17369b);
        }
    }

    /* JADX INFO: renamed from: a */
    Bitmap mo7401a(BitmapFactory.Options options) throws IOException;

    /* JADX INFO: renamed from: b */
    void mo7402b();

    /* JADX INFO: renamed from: c */
    int mo7403c() throws IOException;

    /* JADX INFO: renamed from: d */
    ImageHeaderParser.ImageType mo7404d() throws IOException;

    /* JADX INFO: renamed from: Rc.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5105t {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f17365a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f17366b;

        /* JADX INFO: renamed from: c */
        public final C3498g f17367c;

        public a(ByteBuffer byteBuffer, ArrayList arrayList, C3498g c3498g) {
            this.f17365a = byteBuffer;
            this.f17366b = arrayList;
            this.f17367c = c3498g;
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: a */
        public final Bitmap mo7401a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(new C18268a.a(C18268a.m24280c(this.f17365a)), null, options);
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: c */
        public final int mo7403c() throws IOException {
            ByteBuffer byteBufferM24280c = C18268a.m24280c(this.f17365a);
            C3498g c3498g = this.f17367c;
            if (byteBufferM24280c != null) {
                ArrayList arrayList = this.f17366b;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    try {
                        int iMo7383a = ((ImageHeaderParser) arrayList.get(i10)).mo7383a(byteBufferM24280c, c3498g);
                        if (iMo7383a != -1) {
                            return iMo7383a;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return -1;
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: d */
        public final ImageHeaderParser.ImageType mo7404d() throws IOException {
            return C16280a.m20119c(this.f17366b, C18268a.m24280c(this.f17365a));
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: b */
        public final void mo7402b() {
        }
    }

    /* JADX INFO: renamed from: Rc.t$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC5105t {

        /* JADX INFO: renamed from: a */
        public final C3498g f17371a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f17372b;

        /* JADX INFO: renamed from: c */
        public final ParcelFileDescriptorRewinder f17373c;

        public c(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, C3498g c3498g) {
            C4569o.m6867h(c3498g, "Argument must not be null");
            this.f17371a = c3498g;
            C4569o.m6867h(arrayList, "Argument must not be null");
            this.f17372b = arrayList;
            this.f17373c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: a */
        public final Bitmap mo7401a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f17373c.m20120c().getFileDescriptor(), null, options);
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: c */
        public final int mo7403c() throws Throwable {
            ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = this.f17373c;
            C3498g c3498g = this.f17371a;
            ArrayList arrayList = this.f17372b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageHeaderParser imageHeaderParser = (ImageHeaderParser) arrayList.get(i10);
                C5109x c5109x = null;
                try {
                    C5109x c5109x2 = new C5109x(new FileInputStream(parcelFileDescriptorRewinder.m20120c().getFileDescriptor()), c3498g);
                    try {
                        int iMo7386d = imageHeaderParser.mo7386d(c5109x2, c3498g);
                        c5109x2.m7407b();
                        parcelFileDescriptorRewinder.m20120c();
                        if (iMo7386d != -1) {
                            return iMo7386d;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c5109x = c5109x2;
                        if (c5109x != null) {
                            c5109x.m7407b();
                        }
                        parcelFileDescriptorRewinder.m20120c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            return -1;
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: d */
        public final ImageHeaderParser.ImageType mo7404d() throws Throwable {
            ParcelFileDescriptorRewinder parcelFileDescriptorRewinder = this.f17373c;
            C3498g c3498g = this.f17371a;
            ArrayList arrayList = this.f17372b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageHeaderParser imageHeaderParser = (ImageHeaderParser) arrayList.get(i10);
                C5109x c5109x = null;
                try {
                    C5109x c5109x2 = new C5109x(new FileInputStream(parcelFileDescriptorRewinder.m20120c().getFileDescriptor()), c3498g);
                    try {
                        ImageHeaderParser.ImageType imageTypeMo7385c = imageHeaderParser.mo7385c(c5109x2);
                        c5109x2.m7407b();
                        parcelFileDescriptorRewinder.m20120c();
                        if (imageTypeMo7385c != ImageHeaderParser.ImageType.UNKNOWN) {
                            return imageTypeMo7385c;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c5109x = c5109x2;
                        if (c5109x != null) {
                            c5109x.m7407b();
                        }
                        parcelFileDescriptorRewinder.m20120c();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            return ImageHeaderParser.ImageType.UNKNOWN;
        }

        @Override // p369Rc.InterfaceC5105t
        /* JADX INFO: renamed from: b */
        public final void mo7402b() {
        }
    }
}
