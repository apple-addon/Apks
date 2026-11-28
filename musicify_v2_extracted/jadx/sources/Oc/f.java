package Oc;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f<DataT> implements r<Integer, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14937b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f14938a;

        public a(Context context) {
            this.f14938a = context;
        }

        @Override // Oc.f.e
        public final Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // Oc.f.e
        public final void b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // Oc.s
        public final r<Integer, AssetFileDescriptor> c(v vVar) {
            return new f(this.f14938a, this);
        }

        @Override // Oc.f.e
        public final Object d(int i10, Resources.Theme theme, Resources resources) {
            return resources.openRawResourceFd(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements s<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f14939a;

        public b(Context context) {
            this.f14939a = context;
        }

        @Override // Oc.f.e
        public final Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // Oc.f.e
        public final /* bridge */ /* synthetic */ void b(Drawable drawable) throws IOException {
        }

        @Override // Oc.s
        public final r<Integer, Drawable> c(v vVar) {
            return new f(this.f14939a, this);
        }

        @Override // Oc.f.e
        public final Object d(int i10, Resources.Theme theme, Resources resources) {
            Context context = this.f14939a;
            return Tc.b.a(context, context, i10, theme);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements s<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f14940a;

        public c(Context context) {
            this.f14940a = context;
        }

        @Override // Oc.f.e
        public final Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // Oc.f.e
        public final void b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // Oc.s
        public final r<Integer, InputStream> c(v vVar) {
            return new f(this.f14940a, this);
        }

        @Override // Oc.f.e
        public final Object d(int i10, Resources.Theme theme, Resources resources) {
            return resources.openRawResource(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e<DataT> {
        Class<DataT> a();

        void b(DataT datat) throws IOException;

        Object d(int i10, Resources.Theme theme, Resources resources);
    }

    public f(Context context, e<DataT> eVar) {
        this.f14936a = context.getApplicationContext();
        this.f14937b = eVar;
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(Integer num) {
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [Oc.f$e, java.lang.Object] */
    @Override // Oc.r
    public final r.a b(Integer num, int i10, int i11, Ic.i iVar) {
        Integer num2 = num;
        Resources.Theme theme = (Resources.Theme) iVar.c(Tc.e.f21452b);
        return new r.a(new p081dd.d(num2), new d(theme, theme != null ? theme.getResources() : this.f14936a.getResources(), this.f14937b, num2.intValue()));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources.Theme f14941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources f14942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f14943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public DataT f14945e;

        public d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i10) {
            this.f14941a = theme;
            this.f14942b = resources;
            this.f14943c = eVar;
            this.f14944d = i10;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Oc.f$e, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public final Class<DataT> a() {
            return this.f14943c.a();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [Oc.f$e, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            DataT datat = this.f14945e;
            if (datat != null) {
                try {
                    this.f14943c.b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [Oc.f$e, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super DataT> aVar) {
            try {
                ?? r10 = (DataT) this.f14943c.d(this.f14944d, this.f14941a, this.f14942b);
                this.f14945e = r10;
                aVar.f(r10);
            } catch (Resources.NotFoundException e10) {
                aVar.c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
