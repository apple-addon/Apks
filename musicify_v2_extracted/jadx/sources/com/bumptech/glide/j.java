package com.bumptech.glide;

import Di.s;
import Oc.B;
import Oc.C1815a;
import Oc.C1816b;
import Oc.x;
import Oc.z;
import Rc.A;
import Rc.C;
import Rc.C1881a;
import Rc.C1882b;
import Rc.C1883c;
import Rc.D;
import Rc.n;
import Rc.q;
import Rc.u;
import Rc.w;
import Rc.y;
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
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static h a(c cVar, List<Yc.b> list, Yc.a aVar) {
        Ic.k gVar;
        Ic.k a10;
        Lc.b bVar = cVar.f52344a;
        e eVar = cVar.f52346c;
        Context applicationContext = eVar.getApplicationContext();
        f fVar = eVar.f52374h;
        h hVar = new h();
        Rc.l lVar = new Rc.l();
        Jd.c cVar2 = hVar.f52385g;
        synchronized (cVar2) {
            ((ArrayList) cVar2.f9321a).add(lVar);
        }
        q qVar = new q();
        Jd.c cVar3 = hVar.f52385g;
        synchronized (cVar3) {
            ((ArrayList) cVar3.f9321a).add(qVar);
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = hVar.e();
        Lc.g gVar2 = cVar.f52347d;
        Vc.a aVar2 = new Vc.a(applicationContext, arrayListE, bVar, gVar2);
        Ic.k d10 = new D(bVar, new D.g());
        n nVar = new n(hVar.e(), resources.getDisplayMetrics(), bVar, gVar2);
        if (fVar.f52377a.containsKey(d.b.class)) {
            a10 = new u();
            gVar = new Rc.h();
        } else {
            gVar = new Rc.g(nVar);
            a10 = new A(nVar, gVar2);
        }
        hVar.d("Animation", InputStream.class, Drawable.class, new Tc.a.c(new Tc.a(arrayListE, gVar2)));
        hVar.d("Animation", ByteBuffer.class, Drawable.class, new Tc.a.b(new Tc.a(arrayListE, gVar2)));
        Tc.e eVar2 = new Tc.e(applicationContext);
        Ic.l c1883c = new C1883c(gVar2);
        Wc.a aVar3 = new Wc.a();
        com.apple.android.music.library3.librarypin.j jVar = new com.apple.android.music.library3.librarypin.j(6);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        hVar.a(ByteBuffer.class, new Oc.c(0));
        hVar.a(InputStream.class, new s(gVar2, 1));
        hVar.d("Bitmap", ByteBuffer.class, Bitmap.class, gVar);
        hVar.d("Bitmap", InputStream.class, Bitmap.class, a10);
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            hVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new w(nVar));
        }
        hVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new D(bVar, new D.c()));
        hVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, d10);
        Oc.s sVar = z.a.f15009a;
        hVar.c(Bitmap.class, Bitmap.class, sVar);
        hVar.d("Bitmap", Bitmap.class, Bitmap.class, new C());
        hVar.b(Bitmap.class, c1883c);
        hVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1881a(resources, gVar));
        hVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1881a(resources, a10));
        hVar.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C1881a(resources, d10));
        hVar.b(BitmapDrawable.class, new C1882b(bVar, c1883c));
        hVar.d("Animation", InputStream.class, Vc.c.class, new Vc.i(arrayListE, aVar2, gVar2));
        hVar.d("Animation", ByteBuffer.class, Vc.c.class, aVar2);
        hVar.b(Vc.c.class, new Gj.f(6));
        hVar.c(Gc.a.class, Gc.a.class, sVar);
        hVar.d("Bitmap", Gc.a.class, Bitmap.class, new Vc.g(bVar));
        hVar.d("legacy_append", Uri.class, Drawable.class, eVar2);
        hVar.d("legacy_append", Uri.class, Bitmap.class, new y(eVar2, bVar));
        hVar.h(new Sc.a.C0204a());
        hVar.c(File.class, ByteBuffer.class, new Oc.d.b());
        hVar.c(File.class, InputStream.class, new Oc.g.e(new Oc.i()));
        hVar.d("legacy_append", File.class, File.class, new Uc.a());
        hVar.c(File.class, ParcelFileDescriptor.class, new Oc.g.b(new Oc.h()));
        hVar.c(File.class, File.class, sVar);
        hVar.h(new com.bumptech.glide.load.data.k.a(gVar2));
        if (!"robolectric".equals(str)) {
            hVar.h(new ParcelFileDescriptorRewinder.a());
        }
        Oc.s cVar4 = new Oc.f.c(applicationContext);
        Oc.s aVar4 = new Oc.f.a(applicationContext);
        Oc.s bVar2 = new Oc.f.b(applicationContext);
        Class cls = Integer.TYPE;
        hVar.c(cls, InputStream.class, cVar4);
        hVar.c(Integer.class, InputStream.class, cVar4);
        hVar.c(cls, AssetFileDescriptor.class, aVar4);
        hVar.c(Integer.class, AssetFileDescriptor.class, aVar4);
        hVar.c(cls, Drawable.class, bVar2);
        hVar.c(Integer.class, Drawable.class, bVar2);
        hVar.c(Uri.class, InputStream.class, new x.b(applicationContext));
        hVar.c(Uri.class, AssetFileDescriptor.class, new x.a(applicationContext));
        Oc.s cVar5 = new Oc.w.c(resources);
        Oc.s aVar5 = new Oc.w.a(resources);
        Oc.s bVar3 = new Oc.w.b(resources);
        hVar.c(Integer.class, Uri.class, cVar5);
        hVar.c(cls, Uri.class, cVar5);
        hVar.c(Integer.class, AssetFileDescriptor.class, aVar5);
        hVar.c(cls, AssetFileDescriptor.class, aVar5);
        hVar.c(Integer.class, InputStream.class, bVar3);
        hVar.c(cls, InputStream.class, bVar3);
        hVar.c(String.class, InputStream.class, new Oc.e.b());
        hVar.c(Uri.class, InputStream.class, new Oc.e.b());
        hVar.c(String.class, InputStream.class, new Oc.y.c());
        hVar.c(String.class, ParcelFileDescriptor.class, new Oc.y.b());
        hVar.c(String.class, AssetFileDescriptor.class, new Oc.y.a());
        hVar.c(Uri.class, InputStream.class, new C1815a.c(applicationContext.getAssets()));
        hVar.c(Uri.class, AssetFileDescriptor.class, new C1815a.b(applicationContext.getAssets()));
        hVar.c(Uri.class, InputStream.class, new Pc.c.a(applicationContext));
        hVar.c(Uri.class, InputStream.class, new Pc.d.a(applicationContext));
        hVar.c(Uri.class, InputStream.class, new Pc.e.c(applicationContext, InputStream.class));
        hVar.c(Uri.class, ParcelFileDescriptor.class, new Pc.e.b(applicationContext, ParcelFileDescriptor.class));
        hVar.c(Uri.class, InputStream.class, new Oc.A.d(contentResolver));
        hVar.c(Uri.class, ParcelFileDescriptor.class, new Oc.A.b(contentResolver));
        hVar.c(Uri.class, AssetFileDescriptor.class, new Oc.A.a(contentResolver));
        hVar.c(Uri.class, InputStream.class, new B.a());
        hVar.c(URL.class, InputStream.class, new Pc.f.a());
        hVar.c(Uri.class, File.class, new Oc.n.a(applicationContext));
        hVar.c(Oc.j.class, InputStream.class, new Pc.b.a());
        hVar.c(byte[].class, ByteBuffer.class, new C1816b.a());
        hVar.c(byte[].class, InputStream.class, new C1816b.d());
        hVar.c(Uri.class, Uri.class, sVar);
        hVar.c(Drawable.class, Drawable.class, sVar);
        hVar.d("legacy_append", Drawable.class, Drawable.class, new Tc.f());
        hVar.i(Bitmap.class, BitmapDrawable.class, new G8.b(resources));
        hVar.i(Bitmap.class, byte[].class, aVar3);
        hVar.i(Drawable.class, byte[].class, new Wc.b(bVar, aVar3, jVar));
        hVar.i(Vc.c.class, byte[].class, jVar);
        Ic.k d11 = new D(bVar, new D.d());
        hVar.d("legacy_append", ByteBuffer.class, Bitmap.class, d11);
        hVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C1881a(resources, d11));
        for (Yc.b bVar4 : list) {
            try {
                bVar4.a(applicationContext, cVar, hVar);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(bVar4.getClass().getName()), e10);
            }
        }
        if (aVar != null) {
            aVar.a(applicationContext, cVar, hVar);
        }
        return hVar;
    }
}
