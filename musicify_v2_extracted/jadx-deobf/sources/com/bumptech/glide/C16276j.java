package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.apple.android.music.library3.librarypin.C13012j;
import com.bumptech.glide.load.data.C16292k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p084Di.C0896s;
import p138G8.C1581b;
import p142Gc.InterfaceC1637a;
import p149Gj.C1715f;
import p183Ic.InterfaceC2366k;
import p183Ic.InterfaceC2367l;
import p205Jd.C2865c;
import p245Lc.C3498g;
import p245Lc.InterfaceC3493b;
import p306Oc.C4442A;
import p306Oc.C4443B;
import p306Oc.C4444a;
import p306Oc.C4445b;
import p306Oc.C4446c;
import p306Oc.C4447d;
import p306Oc.C4448e;
import p306Oc.C4449f;
import p306Oc.C4450g;
import p306Oc.C4451h;
import p306Oc.C4452i;
import p306Oc.C4453j;
import p306Oc.C4457n;
import p306Oc.C4466w;
import p306Oc.C4467x;
import p306Oc.C4468y;
import p306Oc.C4469z;
import p306Oc.InterfaceC4462s;
import p327Pc.C4606b;
import p327Pc.C4607c;
import p327Pc.C4608d;
import p327Pc.C4609e;
import p327Pc.C4610f;
import p369Rc.C5081A;
import p369Rc.C5083C;
import p369Rc.C5084D;
import p369Rc.C5086a;
import p369Rc.C5087b;
import p369Rc.C5088c;
import p369Rc.C5092g;
import p369Rc.C5093h;
import p369Rc.C5097l;
import p369Rc.C5099n;
import p369Rc.C5102q;
import p369Rc.C5106u;
import p369Rc.C5108w;
import p369Rc.C5110y;
import p390Sc.C6192a;
import p410Tc.C6440a;
import p410Tc.C6444e;
import p410Tc.C6445f;
import p431Uc.C6751a;
import p450Vc.C7173a;
import p450Vc.C7175c;
import p450Vc.C7179g;
import p450Vc.C7181i;
import p470Wc.C7464a;
import p470Wc.C7465b;
import p509Yc.AbstractC7977a;
import p509Yc.InterfaceC7978b;

/* JADX INFO: renamed from: com.bumptech.glide.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16276j {
    /* JADX INFO: renamed from: a */
    public static C16272h m20107a(ComponentCallbacks2C16267c componentCallbacks2C16267c, List<InterfaceC7978b> list, AbstractC7977a abstractC7977a) {
        InterfaceC2366k c5092g;
        InterfaceC2366k c5081a;
        InterfaceC3493b interfaceC3493b = componentCallbacks2C16267c.f53758a;
        C16269e c16269e = componentCallbacks2C16267c.f53760c;
        Context applicationContext = c16269e.getApplicationContext();
        C16270f c16270f = c16269e.f53789h;
        C16272h c16272h = new C16272h();
        C5097l c5097l = new C5097l();
        C2865c c2865c = c16272h.f53800g;
        synchronized (c2865c) {
            ((ArrayList) c2865c.f9433a).add(c5097l);
        }
        C5102q c5102q = new C5102q();
        C2865c c2865c2 = c16272h.f53800g;
        synchronized (c2865c2) {
            ((ArrayList) c2865c2.f9433a).add(c5102q);
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListM20101e = c16272h.m20101e();
        C3498g c3498g = componentCallbacks2C16267c.f53761d;
        C7173a c7173a = new C7173a(applicationContext, arrayListM20101e, interfaceC3493b, c3498g);
        InterfaceC2366k c5084d = new C5084D(interfaceC3493b, new C5084D.g());
        C5099n c5099n = new C5099n(c16272h.m20101e(), resources.getDisplayMetrics(), interfaceC3493b, c3498g);
        if (c16270f.f53792a.containsKey(C16268d.b.class)) {
            c5081a = new C5106u();
            c5092g = new C5093h();
        } else {
            c5092g = new C5092g(c5099n);
            c5081a = new C5081A(c5099n, c3498g);
        }
        c16272h.m20100d("Animation", InputStream.class, Drawable.class, new C6440a.c(new C6440a(arrayListM20101e, c3498g)));
        c16272h.m20100d("Animation", ByteBuffer.class, Drawable.class, new C6440a.b(new C6440a(arrayListM20101e, c3498g)));
        C6444e c6444e = new C6444e(applicationContext);
        InterfaceC2367l c5088c = new C5088c(c3498g);
        C7464a c7464a = new C7464a();
        C13012j c13012j = new C13012j(6);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        c16272h.m20097a(ByteBuffer.class, new C4446c(0));
        c16272h.m20097a(InputStream.class, new C0896s(c3498g, 1));
        c16272h.m20100d("Bitmap", ByteBuffer.class, Bitmap.class, c5092g);
        c16272h.m20100d("Bitmap", InputStream.class, Bitmap.class, c5081a);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            c16272h.m20100d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C5108w(c5099n));
        }
        c16272h.m20100d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new C5084D(interfaceC3493b, new C5084D.c()));
        c16272h.m20100d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, c5084d);
        InterfaceC4462s interfaceC4462s = C4469z.a.f15198a;
        c16272h.m20099c(Bitmap.class, Bitmap.class, interfaceC4462s);
        c16272h.m20100d("Bitmap", Bitmap.class, Bitmap.class, new C5083C());
        c16272h.m20098b(Bitmap.class, c5088c);
        c16272h.m20100d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C5086a(resources, c5092g));
        c16272h.m20100d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C5086a(resources, c5081a));
        c16272h.m20100d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C5086a(resources, c5084d));
        c16272h.m20098b(BitmapDrawable.class, new C5087b(interfaceC3493b, c5088c));
        c16272h.m20100d("Animation", InputStream.class, C7175c.class, new C7181i(arrayListM20101e, c7173a, c3498g));
        c16272h.m20100d("Animation", ByteBuffer.class, C7175c.class, c7173a);
        c16272h.m20098b(C7175c.class, new C1715f(6));
        c16272h.m20099c(InterfaceC1637a.class, InterfaceC1637a.class, interfaceC4462s);
        c16272h.m20100d("Bitmap", InterfaceC1637a.class, Bitmap.class, new C7179g(interfaceC3493b));
        c16272h.m20100d("legacy_append", Uri.class, Drawable.class, c6444e);
        c16272h.m20100d("legacy_append", Uri.class, Bitmap.class, new C5110y(c6444e, interfaceC3493b));
        c16272h.m20104h(new C6192a.a());
        c16272h.m20099c(File.class, ByteBuffer.class, new C4447d.b());
        c16272h.m20099c(File.class, InputStream.class, new C4450g.e(new C4452i()));
        c16272h.m20100d("legacy_append", File.class, File.class, new C6751a());
        c16272h.m20099c(File.class, ParcelFileDescriptor.class, new C4450g.b(new C4451h()));
        c16272h.m20099c(File.class, File.class, interfaceC4462s);
        c16272h.m20104h(new C16292k.a(c3498g));
        if (!"robolectric".equals(str)) {
            c16272h.m20104h(new ParcelFileDescriptorRewinder.C16281a());
        }
        InterfaceC4462s cVar = new C4449f.c(applicationContext);
        InterfaceC4462s aVar = new C4449f.a(applicationContext);
        InterfaceC4462s bVar = new C4449f.b(applicationContext);
        Class cls = Integer.TYPE;
        c16272h.m20099c(cls, InputStream.class, cVar);
        c16272h.m20099c(Integer.class, InputStream.class, cVar);
        c16272h.m20099c(cls, AssetFileDescriptor.class, aVar);
        c16272h.m20099c(Integer.class, AssetFileDescriptor.class, aVar);
        c16272h.m20099c(cls, Drawable.class, bVar);
        c16272h.m20099c(Integer.class, Drawable.class, bVar);
        c16272h.m20099c(Uri.class, InputStream.class, new C4467x.b(applicationContext));
        c16272h.m20099c(Uri.class, AssetFileDescriptor.class, new C4467x.a(applicationContext));
        InterfaceC4462s cVar2 = new C4466w.c(resources);
        InterfaceC4462s aVar2 = new C4466w.a(resources);
        InterfaceC4462s bVar2 = new C4466w.b(resources);
        c16272h.m20099c(Integer.class, Uri.class, cVar2);
        c16272h.m20099c(cls, Uri.class, cVar2);
        c16272h.m20099c(Integer.class, AssetFileDescriptor.class, aVar2);
        c16272h.m20099c(cls, AssetFileDescriptor.class, aVar2);
        c16272h.m20099c(Integer.class, InputStream.class, bVar2);
        c16272h.m20099c(cls, InputStream.class, bVar2);
        c16272h.m20099c(String.class, InputStream.class, new C4448e.b());
        c16272h.m20099c(Uri.class, InputStream.class, new C4448e.b());
        c16272h.m20099c(String.class, InputStream.class, new C4468y.c());
        c16272h.m20099c(String.class, ParcelFileDescriptor.class, new C4468y.b());
        c16272h.m20099c(String.class, AssetFileDescriptor.class, new C4468y.a());
        c16272h.m20099c(Uri.class, InputStream.class, new C4444a.c(applicationContext.getAssets()));
        c16272h.m20099c(Uri.class, AssetFileDescriptor.class, new C4444a.b(applicationContext.getAssets()));
        c16272h.m20099c(Uri.class, InputStream.class, new C4607c.a(applicationContext));
        c16272h.m20099c(Uri.class, InputStream.class, new C4608d.a(applicationContext));
        c16272h.m20099c(Uri.class, InputStream.class, new C4609e.c(applicationContext, InputStream.class));
        c16272h.m20099c(Uri.class, ParcelFileDescriptor.class, new C4609e.b(applicationContext, ParcelFileDescriptor.class));
        c16272h.m20099c(Uri.class, InputStream.class, new C4442A.d(contentResolver));
        c16272h.m20099c(Uri.class, ParcelFileDescriptor.class, new C4442A.b(contentResolver));
        c16272h.m20099c(Uri.class, AssetFileDescriptor.class, new C4442A.a(contentResolver));
        c16272h.m20099c(Uri.class, InputStream.class, new C4443B.a());
        c16272h.m20099c(URL.class, InputStream.class, new C4610f.a());
        c16272h.m20099c(Uri.class, File.class, new C4457n.a(applicationContext));
        c16272h.m20099c(C4453j.class, InputStream.class, new C4606b.a());
        c16272h.m20099c(byte[].class, ByteBuffer.class, new C4445b.a());
        c16272h.m20099c(byte[].class, InputStream.class, new C4445b.d());
        c16272h.m20099c(Uri.class, Uri.class, interfaceC4462s);
        c16272h.m20099c(Drawable.class, Drawable.class, interfaceC4462s);
        c16272h.m20100d("legacy_append", Drawable.class, Drawable.class, new C6445f());
        c16272h.m20105i(Bitmap.class, BitmapDrawable.class, new C1581b(resources));
        c16272h.m20105i(Bitmap.class, byte[].class, c7464a);
        c16272h.m20105i(Drawable.class, byte[].class, new C7465b(interfaceC3493b, c7464a, c13012j));
        c16272h.m20105i(C7175c.class, byte[].class, c13012j);
        InterfaceC2366k c5084d2 = new C5084D(interfaceC3493b, new C5084D.d());
        c16272h.m20100d("legacy_append", ByteBuffer.class, Bitmap.class, c5084d2);
        c16272h.m20100d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C5086a(resources, c5084d2));
        for (InterfaceC7978b interfaceC7978b : list) {
            try {
                interfaceC7978b.mo10424a(applicationContext, componentCallbacks2C16267c, c16272h);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(interfaceC7978b.getClass().getName()), e10);
            }
        }
        if (abstractC7977a != null) {
            abstractC7977a.mo10425a(applicationContext, componentCallbacks2C16267c, c16272h);
        }
        return c16272h;
    }
}
