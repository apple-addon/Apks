package p112F3;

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
import p047C3.C0519d0;
import p047C3.C0550x;

/* JADX INFO: renamed from: F3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1257o implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final Context f3788a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f3789b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1248f f3790c;

    /* JADX INFO: renamed from: d */
    public C1261s f3791d;

    /* JADX INFO: renamed from: e */
    public C1243a f3792e;

    /* JADX INFO: renamed from: f */
    public C1246d f3793f;

    /* JADX INFO: renamed from: g */
    public InterfaceC1248f f3794g;

    /* JADX INFO: renamed from: h */
    public C1242D f3795h;

    /* JADX INFO: renamed from: i */
    public C1247e f3796i;

    /* JADX INFO: renamed from: j */
    public C1268z f3797j;

    /* JADX INFO: renamed from: k */
    public InterfaceC1248f f3798k;

    /* JADX INFO: renamed from: F3.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1248f.a {

        /* JADX INFO: renamed from: a */
        public final Context f3799a;

        /* JADX INFO: renamed from: b */
        public final C1258p.a f3800b;

        public a(Context context) {
            C1258p.a aVar = new C1258p.a();
            this.f3799a = context.getApplicationContext();
            this.f3800b = aVar;
        }

        @Override // p112F3.InterfaceC1248f.a
        public final InterfaceC1248f createDataSource() {
            return new C1257o(this.f3799a, this.f3800b.createDataSource());
        }
    }

    public C1257o(Context context, InterfaceC1248f interfaceC1248f) {
        this.f3788a = context.getApplicationContext();
        interfaceC1248f.getClass();
        this.f3790c = interfaceC1248f;
        this.f3789b = new ArrayList();
    }

    /* JADX INFO: renamed from: d */
    public static void m2216d(InterfaceC1248f interfaceC1248f, InterfaceC1241C interfaceC1241C) {
        if (interfaceC1248f != null) {
            interfaceC1248f.mo2165a(interfaceC1241C);
        }
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        this.f3790c.mo2165a(interfaceC1241C);
        this.f3789b.add(interfaceC1241C);
        m2216d(this.f3791d, interfaceC1241C);
        m2216d(this.f3792e, interfaceC1241C);
        m2216d(this.f3793f, interfaceC1241C);
        m2216d(this.f3794g, interfaceC1241C);
        m2216d(this.f3795h, interfaceC1241C);
        m2216d(this.f3796i, interfaceC1241C);
        m2216d(this.f3797j, interfaceC1241C);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws IOException {
        C1255m.m2211y(this.f3798k == null);
        String scheme = c1256n.f3770a.getScheme();
        int i10 = C0519d0.f1713a;
        Uri uri = c1256n.f3770a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f3788a;
        if (zIsEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f3791d == null) {
                    C1261s c1261s = new C1261s(false);
                    this.f3791d = c1261s;
                    m2217c(c1261s);
                }
                this.f3798k = this.f3791d;
            } else {
                if (this.f3792e == null) {
                    C1243a c1243a = new C1243a(context);
                    this.f3792e = c1243a;
                    m2217c(c1243a);
                }
                this.f3798k = this.f3792e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f3792e == null) {
                C1243a c1243a2 = new C1243a(context);
                this.f3792e = c1243a2;
                m2217c(c1243a2);
            }
            this.f3798k = this.f3792e;
        } else if (GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equals(scheme)) {
            if (this.f3793f == null) {
                C1246d c1246d = new C1246d(context);
                this.f3793f = c1246d;
                m2217c(c1246d);
            }
            this.f3798k = this.f3793f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            InterfaceC1248f interfaceC1248f = this.f3790c;
            if (zEquals) {
                if (this.f3794g == null) {
                    try {
                        InterfaceC1248f interfaceC1248f2 = (InterfaceC1248f) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                        this.f3794g = interfaceC1248f2;
                        m2217c(interfaceC1248f2);
                    } catch (ClassNotFoundException unused) {
                        C0550x.m1062g("Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e10) {
                        throw new RuntimeException("Error instantiating RTMP extension", e10);
                    }
                    if (this.f3794g == null) {
                        this.f3794g = interfaceC1248f;
                    }
                }
                this.f3798k = this.f3794g;
            } else if ("udp".equals(scheme)) {
                if (this.f3795h == null) {
                    C1242D c1242d = new C1242D();
                    this.f3795h = c1242d;
                    m2217c(c1242d);
                }
                this.f3798k = this.f3795h;
            } else if ("data".equals(scheme)) {
                if (this.f3796i == null) {
                    C1247e c1247e = new C1247e(false);
                    this.f3796i = c1247e;
                    m2217c(c1247e);
                }
                this.f3798k = this.f3796i;
            } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f3797j == null) {
                    C1268z c1268z = new C1268z(context);
                    this.f3797j = c1268z;
                    m2217c(c1268z);
                }
                this.f3798k = this.f3797j;
            } else {
                this.f3798k = interfaceC1248f;
            }
        }
        return this.f3798k.mo2166b(c1256n);
    }

    /* JADX INFO: renamed from: c */
    public final void m2217c(InterfaceC1248f interfaceC1248f) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f3789b;
            if (i10 >= arrayList.size()) {
                return;
            }
            interfaceC1248f.mo2165a((InterfaceC1241C) arrayList.get(i10));
            i10++;
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws IOException {
        InterfaceC1248f interfaceC1248f = this.f3798k;
        if (interfaceC1248f != null) {
            try {
                interfaceC1248f.close();
            } finally {
                this.f3798k = null;
            }
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        InterfaceC1248f interfaceC1248f = this.f3798k;
        return interfaceC1248f == null ? Collections.EMPTY_MAP : interfaceC1248f.getResponseHeaders();
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        InterfaceC1248f interfaceC1248f = this.f3798k;
        if (interfaceC1248f == null) {
            return null;
        }
        return interfaceC1248f.getUri();
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        InterfaceC1248f interfaceC1248f = this.f3798k;
        interfaceC1248f.getClass();
        return interfaceC1248f.read(bArr, i10, i11);
    }
}
