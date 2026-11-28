package Hc;

import Ic.e;
import Oc.j;
import P0.o;
import android.util.Log;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import jk.A;
import jk.D;
import jk.F;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import jk.y;
import p103ed.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements d<InputStream>, InterfaceC5167f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f6219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f6220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f6221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F f6222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d.a<? super InputStream> f6223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile InterfaceC5166e f6224f;

    public a(y yVar, j jVar) {
        this.f6219a = yVar;
        this.f6220b = jVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        try {
            c cVar = this.f6221c;
            if (cVar != null) {
                cVar.close();
            }
        } catch (IOException unused) {
        }
        F f10 = this.f6222d;
        if (f10 != null) {
            f10.close();
        }
        this.f6223e = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        InterfaceC5166e interfaceC5166e = this.f6224f;
        if (interfaceC5166e != null) {
            interfaceC5166e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
        return Ic.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(g gVar, d.a<? super InputStream> aVar) {
        A.a aVar2 = new A.a();
        aVar2.h(this.f6220b.d());
        for (Map.Entry<String, String> entry : this.f6220b.f14951b.b().entrySet()) {
            aVar2.a(entry.getKey(), entry.getValue());
        }
        A aB = aVar2.b();
        this.f6223e = aVar;
        this.f6224f = this.f6219a.a(aB);
        this.f6224f.z0(this);
    }

    @Override // jk.InterfaceC5167f
    public final void onFailure(InterfaceC5166e interfaceC5166e, IOException iOException) {
        Log.isLoggable("OkHttpFetcher", 3);
        this.f6223e.c(iOException);
    }

    @Override // jk.InterfaceC5167f
    public final void onResponse(InterfaceC5166e interfaceC5166e, D d10) {
        this.f6222d = d10.f61299g;
        if (!d10.c()) {
            this.f6223e.c(new e(d10.f61296d, null, d10.f61295c));
        } else {
            F f10 = this.f6222d;
            o.h(f10, "Argument must not be null");
            c cVar = new c(this.f6222d.a(), f10.b());
            this.f6221c = cVar;
            this.f6223e.f(cVar);
        }
    }
}
