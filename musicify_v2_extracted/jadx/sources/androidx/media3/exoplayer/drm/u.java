package androidx.media3.exoplayer.drm;

import C3.d0;
import F3.A;
import R3.C1867q;
import Uf.m0;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apple.android.music.playback.player.datasource.PlayerHttpDataSource;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f.a f31965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f31966b;

    public u(String str, boolean z10, F3.f.a aVar) {
        F3.m.n((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f31965a = aVar;
        this.f31966b = new HashMap();
    }

    @Override // androidx.media3.exoplayer.drm.x
    public final x.a executeProvisionRequest(UUID uuid, p.b bVar) throws y {
        Map<String, List<String>> map;
        List<String> list;
        Objects.toString(uuid);
        Objects.toString(bVar);
        String str = bVar.f31955b;
        int i10 = d0.f1720a;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArr = bVar.f31954a;
        new String(bArr, charset);
        byte[][] bArr2 = {"{\"signedRequest\":\"".getBytes(charset), bArr, "\"}".getBytes(charset)};
        int length = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            length += bArr2[i11].length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (int i12 = 0; i12 < 3; i12++) {
            byte[] bArr4 = bArr2[i12];
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        F3.f fVarCreateDataSource = this.f31965a.createDataSource();
        String string = Xf.a.f26377i.toString();
        String strValueOf = String.valueOf(length);
        Fi.i.c("Content-Type", string);
        Fi.i.c("Content-Length", strValueOf);
        m0 m0VarJ = m0.j(2, new Object[]{"Content-Type", string, "Content-Length", strValueOf}, null);
        A a10 = new A(fVarCreateDataSource);
        Map map2 = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(bVar.f31955b);
        F3.m.u(uri, "The uri must be set.");
        F3.n nVar = new F3.n(uri, 2, bArr3, 0L, 0L, -1L, null, 1, m0VarJ);
        int i13 = 0;
        F3.n nVarA = nVar;
        while (true) {
            try {
                F3.l lVar = new F3.l(a10, nVarA);
                try {
                    try {
                        byte[] bArrB = Vf.b.b(lVar);
                        C1867q c1867q = new C1867q(nVar, a10.f3706c, a10.f3707d, SystemClock.elapsedRealtime(), 0L, bArrB.length);
                        x.a.C0377a c0377a = new x.a.C0377a(bArrB);
                        c0377a.f31972b = c1867q;
                        x.a aVar = new x.a(c0377a);
                        d0.h(lVar);
                        return aVar;
                    } catch (F3.w e10) {
                        int i14 = e10.f3811c;
                        String str2 = ((i14 != 307 && i14 != 308) || i13 >= 5 || (map = e10.f3812d) == null || (list = map.get(PlayerHttpDataSource.LOCATION_HEADER)) == null || list.isEmpty()) ? null : list.get(0);
                        if (str2 == null) {
                            throw e10;
                        }
                        i13++;
                        F3.n.a aVarA = nVarA.a();
                        aVarA.f3768a = Uri.parse(str2);
                        nVarA = aVarA.a();
                        d0.h(lVar);
                    }
                } catch (Throwable th2) {
                    d0.h(lVar);
                    throw th2;
                }
            } catch (Exception e11) {
                e11.getMessage();
                Objects.toString(a10.f3706c);
                throw new y(nVar, a10.f3706c, a10.f3704a.getResponseHeaders(), a10.f3705b, e11);
            }
        }
    }
}
