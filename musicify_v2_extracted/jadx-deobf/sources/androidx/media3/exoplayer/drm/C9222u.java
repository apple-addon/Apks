package androidx.media3.exoplayer.drm;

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
import p047C3.C0519d0;
import p112F3.C1239A;
import p112F3.C1254l;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.C1265w;
import p112F3.InterfaceC1248f;
import p127Fi.C1443i;
import p360R3.C4994q;
import p434Uf.C6811m0;
import p453Vf.C7218b;
import p492Xf.C7837a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9222u implements InterfaceC9225x {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1248f.a f32441a;

    /* JADX INFO: renamed from: b */
    public final HashMap f32442b;

    public C9222u(String str, boolean z10, InterfaceC1248f.a aVar) {
        C1255m.m2200n((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f32441a = aVar;
        this.f32442b = new HashMap();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9225x
    public final InterfaceC9225x.a executeProvisionRequest(UUID uuid, InterfaceC9217p.b bVar) throws C9226y {
        Map<String, List<String>> map;
        List<String> list;
        Objects.toString(uuid);
        Objects.toString(bVar);
        String str = bVar.f32431b;
        int i10 = C0519d0.f1713a;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArr = bVar.f32430a;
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
        InterfaceC1248f interfaceC1248fCreateDataSource = this.f32441a.createDataSource();
        String string = C7837a.f26730i.toString();
        String strValueOf = String.valueOf(length);
        C1443i.m2483c("Content-Type", string);
        C1443i.m2483c("Content-Length", strValueOf);
        C6811m0 c6811m0M9199j = C6811m0.m9199j(2, new Object[]{"Content-Type", string, "Content-Length", strValueOf}, null);
        C1239A c1239a = new C1239A(interfaceC1248fCreateDataSource);
        Map map2 = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(bVar.f32431b);
        C1255m.m2207u(uri, "The uri must be set.");
        C1256n c1256n = new C1256n(uri, 2, bArr3, 0L, 0L, -1L, null, 1, c6811m0M9199j);
        int i13 = 0;
        C1256n c1256nM2215a = c1256n;
        while (true) {
            try {
                C1254l c1254l = new C1254l(c1239a, c1256nM2215a);
                try {
                    try {
                        byte[] bArrM9701b = C7218b.m9701b(c1254l);
                        C4994q c4994q = new C4994q(c1256n, c1239a.f3716c, c1239a.f3717d, SystemClock.elapsedRealtime(), 0L, bArrM9701b.length);
                        InterfaceC9225x.a.C26100a c26100a = new InterfaceC9225x.a.C26100a(bArrM9701b);
                        c26100a.f32448b = c4994q;
                        InterfaceC9225x.a aVar = new InterfaceC9225x.a(c26100a);
                        C0519d0.m994h(c1254l);
                        return aVar;
                    } catch (C1265w e10) {
                        int i14 = e10.f3823c;
                        String str2 = ((i14 != 307 && i14 != 308) || i13 >= 5 || (map = e10.f3824d) == null || (list = map.get(PlayerHttpDataSource.LOCATION_HEADER)) == null || list.isEmpty()) ? null : list.get(0);
                        if (str2 == null) {
                            throw e10;
                        }
                        i13++;
                        C1256n.a aVarM2213a = c1256nM2215a.m2213a();
                        aVarM2213a.f3779a = Uri.parse(str2);
                        c1256nM2215a = aVarM2213a.m2215a();
                        C0519d0.m994h(c1254l);
                    }
                } catch (Throwable th2) {
                    C0519d0.m994h(c1254l);
                    throw th2;
                }
            } catch (Exception e11) {
                e11.getMessage();
                Objects.toString(c1239a.f3716c);
                throw new C9226y(c1256n, c1239a.f3716c, c1239a.f3714a.getResponseHeaders(), c1239a.f3715b, e11);
            }
        }
    }
}
