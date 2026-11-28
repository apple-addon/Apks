package p162Hc;

import android.util.Log;
import com.bumptech.glide.EnumC16271g;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import p183Ic.C2360e;
import p183Ic.EnumC2356a;
import p306Oc.C4453j;
import p315P0.C4569o;
import p622ed.C18270c;
import p721jk.AbstractC19577F;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19604y;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;

/* JADX INFO: renamed from: Hc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1937a implements InterfaceC16285d<InputStream>, InterfaceC19585f {

    /* JADX INFO: renamed from: a */
    public final C19604y f6273a;

    /* JADX INFO: renamed from: b */
    public final C4453j f6274b;

    /* JADX INFO: renamed from: c */
    public C18270c f6275c;

    /* JADX INFO: renamed from: d */
    public AbstractC19577F f6276d;

    /* JADX INFO: renamed from: e */
    public InterfaceC16285d.a<? super InputStream> f6277e;

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC19584e f6278f;

    public C1937a(C19604y c19604y, C4453j c4453j) {
        this.f6273a = c19604y;
        this.f6274b = c4453j;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: a */
    public final Class<InputStream> mo3227a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: b */
    public final void mo3228b() {
        try {
            C18270c c18270c = this.f6275c;
            if (c18270c != null) {
                c18270c.close();
            }
        } catch (IOException unused) {
        }
        AbstractC19577F abstractC19577F = this.f6276d;
        if (abstractC19577F != null) {
            abstractC19577F.close();
        }
        this.f6277e = null;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    public final void cancel() {
        InterfaceC19584e interfaceC19584e = this.f6278f;
        if (interfaceC19584e != null) {
            interfaceC19584e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: d */
    public final EnumC2356a mo3229d() {
        return EnumC2356a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: e */
    public final void mo3230e(EnumC16271g enumC16271g, InterfaceC16285d.a<? super InputStream> aVar) {
        C19572A.a aVar2 = new C19572A.a();
        aVar2.m25970h(this.f6274b.m6784d());
        for (Map.Entry<String, String> entry : this.f6274b.f15140b.m6787b().entrySet()) {
            aVar2.m25963a(entry.getKey(), entry.getValue());
        }
        C19572A c19572aM25964b = aVar2.m25964b();
        this.f6277e = aVar;
        this.f6278f = this.f6273a.mo25998a(c19572aM25964b);
        this.f6278f.mo25997z0(this);
    }

    @Override // p721jk.InterfaceC19585f
    public final void onFailure(InterfaceC19584e interfaceC19584e, IOException iOException) {
        Log.isLoggable("OkHttpFetcher", 3);
        this.f6277e.mo5120c(iOException);
    }

    @Override // p721jk.InterfaceC19585f
    public final void onResponse(InterfaceC19584e interfaceC19584e, C19575D c19575d) {
        this.f6276d = c19575d.f62888g;
        if (!c19575d.m25975c()) {
            this.f6277e.mo5120c(new C2360e(c19575d.f62885d, null, c19575d.f62884c));
        } else {
            AbstractC19577F abstractC19577F = this.f6276d;
            C4569o.m6867h(abstractC19577F, "Argument must not be null");
            C18270c c18270c = new C18270c(this.f6276d.m25980a(), abstractC19577F.mo392b());
            this.f6275c = c18270c;
            this.f6277e.mo5121f(c18270c);
        }
    }
}
