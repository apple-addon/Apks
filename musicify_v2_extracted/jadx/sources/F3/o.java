package F3;

import C3.C1005x;
import C3.d0;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f3778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f3779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f3780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1118a f3781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1121d f3782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f3783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public D f3784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f3785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public z f3786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f3787k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f3788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p.a f3789b;

        public a(Context context) {
            p.a aVar = new p.a();
            this.f3788a = context.getApplicationContext();
            this.f3789b = aVar;
        }

        @Override // F3.f.a
        public final f createDataSource() {
            return new o(this.f3788a, this.f3789b.createDataSource());
        }
    }

    public o(Context context, f fVar) {
        this.f3777a = context.getApplicationContext();
        fVar.getClass();
        this.f3779c = fVar;
        this.f3778b = new ArrayList();
    }

    public static void d(f fVar, C c10) {
        if (fVar != null) {
            fVar.a(c10);
        }
    }

    @Override // F3.f
    public final void a(C c10) {
        c10.getClass();
        this.f3779c.a(c10);
        this.f3778b.add(c10);
        d(this.f3780d, c10);
        d(this.f3781e, c10);
        d(this.f3782f, c10);
        d(this.f3783g, c10);
        d(this.f3784h, c10);
        d(this.f3785i, c10);
        d(this.f3786j, c10);
    }

    @Override // F3.f
    public final long b(n nVar) throws IOException {
        m.y(this.f3787k == null);
        String scheme = nVar.f3759a.getScheme();
        int i10 = d0.f1720a;
        Uri uri = nVar.f3759a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f3777a;
        if (zIsEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f3780d == null) {
                    s sVar = new s(false);
                    this.f3780d = sVar;
                    c(sVar);
                }
                this.f3787k = this.f3780d;
            } else {
                if (this.f3781e == null) {
                    C1118a c1118a = new C1118a(context);
                    this.f3781e = c1118a;
                    c(c1118a);
                }
                this.f3787k = this.f3781e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f3781e == null) {
                C1118a c1118a2 = new C1118a(context);
                this.f3781e = c1118a2;
                c(c1118a2);
            }
            this.f3787k = this.f3781e;
        } else if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(scheme)) {
            if (this.f3782f == null) {
                C1121d c1121d = new C1121d(context);
                this.f3782f = c1121d;
                c(c1121d);
            }
            this.f3787k = this.f3782f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            f fVar = this.f3779c;
            if (zEquals) {
                if (this.f3783g == null) {
                    try {
                        f fVar2 = (f) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                        this.f3783g = fVar2;
                        c(fVar2);
                    } catch (ClassNotFoundException unused) {
                        C1005x.g("Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating RTMP extension", e10);
                    }
                    if (this.f3783g == null) {
                        this.f3783g = fVar;
                    }
                }
                this.f3787k = this.f3783g;
            } else if ("udp".equals(scheme)) {
                if (this.f3784h == null) {
                    D d10 = new D();
                    this.f3784h = d10;
                    c(d10);
                }
                this.f3787k = this.f3784h;
            } else if ("data".equals(scheme)) {
                if (this.f3785i == null) {
                    e eVar = new e(false);
                    this.f3785i = eVar;
                    c(eVar);
                }
                this.f3787k = this.f3785i;
            } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f3786j == null) {
                    z zVar = new z(context);
                    this.f3786j = zVar;
                    c(zVar);
                }
                this.f3787k = this.f3786j;
            } else {
                this.f3787k = fVar;
            }
        }
        return this.f3787k.b(nVar);
    }

    public final void c(f fVar) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f3778b;
            if (i10 >= arrayList.size()) {
                return;
            }
            fVar.a((C) arrayList.get(i10));
            i10++;
        }
    }

    @Override // F3.f
    public final void close() throws IOException {
        f fVar = this.f3787k;
        if (fVar != null) {
            try {
                fVar.close();
            } finally {
                this.f3787k = null;
            }
        }
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        f fVar = this.f3787k;
        return fVar == null ? Collections.EMPTY_MAP : fVar.getResponseHeaders();
    }

    @Override // F3.f
    public final Uri getUri() {
        f fVar = this.f3787k;
        if (fVar == null) {
            return null;
        }
        return fVar.getUri();
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        f fVar = this.f3787k;
        fVar.getClass();
        return fVar.read(bArr, i10, i11);
    }
}
