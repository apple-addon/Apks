package p306Oc;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.IOException;
import java.io.InputStream;
import p183Ic.C2364i;
import p183Ic.EnumC2356a;
import p410Tc.C6441b;
import p410Tc.C6444e;
import p604dd.C18096d;

/* JADX INFO: renamed from: Oc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4449f<DataT> implements InterfaceC4461r<Integer, DataT> {

    /* JADX INFO: renamed from: a */
    public final Context f15125a;

    /* JADX INFO: renamed from: b */
    public final Object f15126b;

    /* JADX INFO: renamed from: Oc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4462s<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final Context f15127a;

        public a(Context context) {
            this.f15127a = context;
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: a */
        public final Class<AssetFileDescriptor> mo6777a() {
            return AssetFileDescriptor.class;
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: b */
        public final void mo6778b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Integer, AssetFileDescriptor> mo6762c(C4465v c4465v) {
            return new C4449f(this.f15127a, this);
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: d */
        public final Object mo6779d(int i10, Resources.Theme theme, Resources resources) {
            return resources.openRawResourceFd(i10);
        }
    }

    /* JADX INFO: renamed from: Oc.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4462s<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a */
        public final Context f15128a;

        public b(Context context) {
            this.f15128a = context;
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: a */
        public final Class<Drawable> mo6777a() {
            return Drawable.class;
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ void mo6778b(Drawable drawable) throws IOException {
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Integer, Drawable> mo6762c(C4465v c4465v) {
            return new C4449f(this.f15128a, this);
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: d */
        public final Object mo6779d(int i10, Resources.Theme theme, Resources resources) {
            Context context = this.f15128a;
            return C6441b.m8686a(context, context, i10, theme);
        }
    }

    /* JADX INFO: renamed from: Oc.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4462s<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f15129a;

        public c(Context context) {
            this.f15129a = context;
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: a */
        public final Class<InputStream> mo6777a() {
            return InputStream.class;
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: b */
        public final void mo6778b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Integer, InputStream> mo6762c(C4465v c4465v) {
            return new C4449f(this.f15129a, this);
        }

        @Override // p306Oc.C4449f.e
        /* JADX INFO: renamed from: d */
        public final Object mo6779d(int i10, Resources.Theme theme, Resources resources) {
            return resources.openRawResource(i10);
        }
    }

    /* JADX INFO: renamed from: Oc.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e<DataT> {
        /* JADX INFO: renamed from: a */
        Class<DataT> mo6777a();

        /* JADX INFO: renamed from: b */
        void mo6778b(DataT datat) throws IOException;

        /* JADX INFO: renamed from: d */
        Object mo6779d(int i10, Resources.Theme theme, Resources resources);
    }

    public C4449f(Context context, e<DataT> eVar) {
        this.f15125a = context.getApplicationContext();
        this.f15126b = eVar;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo6759a(Integer num) {
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [Oc.f$e, java.lang.Object] */
    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Integer num, int i10, int i11, C2364i c2364i) {
        Integer num2 = num;
        Resources.Theme theme = (Resources.Theme) c2364i.m3733c(C6444e.f21718b);
        return new InterfaceC4461r.a(new C18096d(num2), new d(theme, theme != null ? theme.getResources() : this.f15125a.getResources(), this.f15126b, num2.intValue()));
    }

    /* JADX INFO: renamed from: Oc.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<DataT> implements InterfaceC16285d<DataT> {

        /* JADX INFO: renamed from: a */
        public final Resources.Theme f15130a;

        /* JADX INFO: renamed from: b */
        public final Resources f15131b;

        /* JADX INFO: renamed from: c */
        public final Object f15132c;

        /* JADX INFO: renamed from: d */
        public final int f15133d;

        /* JADX INFO: renamed from: e */
        public DataT f15134e;

        public d(Resources.Theme theme, Resources resources, e<DataT> eVar, int i10) {
            this.f15130a = theme;
            this.f15131b = resources;
            this.f15132c = eVar;
            this.f15133d = i10;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Oc.f$e, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: a */
        public final Class<DataT> mo3227a() {
            return this.f15132c.mo6777a();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [Oc.f$e, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: b */
        public final void mo3228b() {
            DataT datat = this.f15134e;
            if (datat != null) {
                try {
                    this.f15132c.mo6778b(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: d */
        public final EnumC2356a mo3229d() {
            return EnumC2356a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [Oc.f$e, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v2, types: [DataT, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        /* JADX INFO: renamed from: e */
        public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super DataT> aVar) {
            try {
                ?? r10 = (DataT) this.f15132c.mo6779d(this.f15133d, this.f15130a, this.f15131b);
                this.f15134e = r10;
                aVar.mo5121f(r10);
            } catch (Resources.NotFoundException e10) {
                aVar.mo5120c(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16285d
        public final void cancel() {
        }
    }
}
