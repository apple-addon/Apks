package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p112F3.C1255m;
import p112F3.C1258p;
import p112F3.InterfaceC1248f;
import p434Uf.AbstractC6767G;
import p434Uf.AbstractC6772L;
import p434Uf.AbstractC6837z0;
import p441V3.C7034h;
import p441V3.InterfaceC7035i;
import p512Yf.C7992b;
import p987z3.C25732k;
import p987z3.C25744w;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9205d implements InterfaceC9213l {
    protected C25744w.e drmConfiguration;
    protected InterfaceC1248f.a drmHttpDataSourceFactory;
    protected InterfaceC7035i drmLoadErrorHandlingPolicy;
    protected final Object lock = new Object();
    protected InterfaceC9212k manager;
    protected String userAgent;

    public InterfaceC9212k createManager(C25744w.e eVar) {
        eVar.m32165b().toString();
        InterfaceC1248f.a aVar = this.drmHttpDataSourceFactory;
        InterfaceC1248f.a aVar2 = aVar;
        if (aVar == null) {
            C1258p.a aVar3 = new C1258p.a();
            aVar3.f3814b = this.userAgent;
            aVar2 = aVar3;
        }
        Uri uri = eVar.f88983b;
        C9222u c9222u = new C9222u(uri == null ? null : uri.toString(), eVar.f88987f, aVar2);
        AbstractC6767G<String, String> abstractC6767G = eVar.f88984c;
        AbstractC6772L abstractC6772LMo9133c = abstractC6767G.f22968a;
        if (abstractC6772LMo9133c == null) {
            abstractC6772LMo9133c = abstractC6767G.mo9133c();
            abstractC6767G.f22968a = abstractC6772LMo9133c;
        }
        AbstractC6837z0 it = abstractC6772LMo9133c.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (c9222u.f32442b) {
                c9222u.f32442b.put(str, str2);
            }
        }
        HashMap map = new HashMap();
        int i10 = C25732k.f88693a;
        C7034h c7034h = new C7034h(-1);
        UUID uuid = eVar.f88982a;
        uuid.getClass();
        boolean z10 = eVar.f88985d;
        boolean z11 = eVar.f88986e;
        int[] iArrM10454n1 = C7992b.m10454n1(eVar.f88988g);
        int length = iArrM10454n1.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArrM10454n1[i11];
            C1255m.m2200n(i12 == 2 || i12 == 1);
        }
        int[] iArr = (int[]) iArrM10454n1.clone();
        InterfaceC7035i interfaceC7035i = this.drmLoadErrorHandlingPolicy;
        C9203b c9203b = new C9203b(uuid, c9222u, map, z10, iArr, z11, interfaceC7035i != null ? interfaceC7035i : c7034h);
        byte[] bArr = eVar.f88989h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        C1255m.m2211y(c9203b.f32366m.isEmpty());
        c9203b.f32375v = bArrCopyOf;
        return c9203b;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9213l
    public InterfaceC9212k get(C25744w c25744w) {
        InterfaceC9212k interfaceC9212k;
        Objects.toString(c25744w);
        c25744w.f88926b.getClass();
        C25744w.e eVar = c25744w.f88926b.f89024c;
        Objects.toString(eVar);
        if (eVar == null) {
            return InterfaceC9212k.f32422a;
        }
        synchronized (this.lock) {
            try {
                if (!eVar.equals(this.drmConfiguration)) {
                    this.drmConfiguration = eVar;
                    this.manager = createManager(eVar);
                }
                interfaceC9212k = this.manager;
                interfaceC9212k.getClass();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC9212k;
    }

    public void setDrmHttpDataSourceFactory(InterfaceC1248f.a aVar) {
        this.drmHttpDataSourceFactory = aVar;
    }

    public void setDrmLoadErrorHandlingPolicy(InterfaceC7035i interfaceC7035i) {
        this.drmLoadErrorHandlingPolicy = interfaceC7035i;
    }

    @Deprecated
    public void setDrmUserAgent(String str) {
        this.userAgent = str;
    }
}
