package androidx.media3.exoplayer.drm;

import Uf.G;
import Uf.L;
import Uf.z0;
import android.net.Uri;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p509z3.C7048k;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d implements l {
    protected C7059w.e drmConfiguration;
    protected F3.f.a drmHttpDataSourceFactory;
    protected V3.i drmLoadErrorHandlingPolicy;
    protected final Object lock = new Object();
    protected k manager;
    protected String userAgent;

    public k createManager(C7059w.e eVar) {
        eVar.b().toString();
        F3.f.a aVar = this.drmHttpDataSourceFactory;
        F3.f.a aVar2 = aVar;
        if (aVar == null) {
            F3.p.a aVar3 = new F3.p.a();
            aVar3.f3802b = this.userAgent;
            aVar2 = aVar3;
        }
        Uri uri = eVar.f87044b;
        u uVar = new u(uri == null ? null : uri.toString(), eVar.f87048f, aVar2);
        G<String, String> g10 = eVar.f87045c;
        L lC = g10.f22676a;
        if (lC == null) {
            lC = g10.c();
            g10.f22676a = lC;
        }
        z0 it = lC.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (uVar.f31966b) {
                uVar.f31966b.put(str, str2);
            }
        }
        HashMap map = new HashMap();
        int i10 = C7048k.f86764a;
        V3.h hVar = new V3.h(-1);
        UUID uuid = eVar.f87043a;
        uuid.getClass();
        boolean z10 = eVar.f87046d;
        boolean z11 = eVar.f87047e;
        int[] iArrN1 = Yf.b.n1(eVar.f87049g);
        int length = iArrN1.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArrN1[i11];
            F3.m.n(i12 == 2 || i12 == 1);
        }
        int[] iArr = (int[]) iArrN1.clone();
        V3.i iVar = this.drmLoadErrorHandlingPolicy;
        b bVar = new b(uuid, uVar, map, z10, iArr, z11, iVar != null ? iVar : hVar);
        byte[] bArr = eVar.f87050h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        F3.m.y(bVar.f31891m.isEmpty());
        bVar.f31900v = bArrCopyOf;
        return bVar;
    }

    @Override // androidx.media3.exoplayer.drm.l
    public k get(C7059w c7059w) {
        k kVar;
        Objects.toString(c7059w);
        c7059w.f86990b.getClass();
        C7059w.e eVar = c7059w.f86990b.f87084c;
        Objects.toString(eVar);
        if (eVar == null) {
            return k.f31946a;
        }
        synchronized (this.lock) {
            try {
                if (!eVar.equals(this.drmConfiguration)) {
                    this.drmConfiguration = eVar;
                    this.manager = createManager(eVar);
                }
                kVar = this.manager;
                kVar.getClass();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return kVar;
    }

    public void setDrmHttpDataSourceFactory(F3.f.a aVar) {
        this.drmHttpDataSourceFactory = aVar;
    }

    public void setDrmLoadErrorHandlingPolicy(V3.i iVar) {
        this.drmLoadErrorHandlingPolicy = iVar;
    }

    @Deprecated
    public void setDrmUserAgent(String str) {
        this.userAgent = str;
    }
}
