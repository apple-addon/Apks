package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.apple.android.music.playback.player.PlayerTrackSelector;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p118F9.C1361g;
import p154H3.InterfaceC1886b;
import p195J3.C2478R0;
import p336Q0.C4714b;
import p877t4.C23274i;
import p987z3.C25732k;
import p987z3.C25737p;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9221t implements InterfaceC9217p {

    /* JADX INFO: renamed from: d */
    public static final C1361g f32437d = new C1361g(8);

    /* JADX INFO: renamed from: a */
    public final UUID f32438a;

    /* JADX INFO: renamed from: b */
    public final MediaDrm f32439b;

    /* JADX INFO: renamed from: c */
    public int f32440c;

    public C9221t(UUID uuid) throws UnsupportedSchemeException {
        uuid.getClass();
        C1255m.m2199m("Use C.CLEARKEY_UUID instead", !C25732k.f88695c.equals(uuid));
        this.f32438a = uuid;
        MediaDrm mediaDrm = new MediaDrm(uuid);
        this.f32439b = mediaDrm;
        this.f32440c = 1;
        if (C25732k.f88697e.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
            mediaDrm.setPropertyString(PlayerTrackSelector.SECURITY_LEVEL_PROPERTY_KEY, PlayerTrackSelector.WIDEVINE_L3);
        }
    }

    /* JADX INFO: renamed from: k */
    public static C25737p.b m13005k(UUID uuid, List<C25737p.b> list) {
        if (!C25732k.f88697e.equals(uuid)) {
            return list.get(0);
        }
        if (list.size() > 1) {
            C25737p.b bVar = list.get(0);
            int length = 0;
            boolean z10 = true;
            for (int i10 = 0; i10 < list.size(); i10++) {
                C25737p.b bVar2 = list.get(i10);
                if (C25732k.f88699g.equals(bVar2.f88756b)) {
                    z10 = false;
                } else {
                    byte[] bArr = bVar2.f88759e;
                    bArr.getClass();
                    if (!Objects.equals(bVar2.f88758d, bVar.f88758d) || !Objects.equals(bVar2.f88757c, bVar.f88757c) || C23274i.m29589c(bArr) == null) {
                        z10 = false;
                        break;
                    }
                    length += bArr.length;
                }
            }
            if (z10) {
                byte[] bArr2 = new byte[length];
                int i11 = 0;
                for (int i12 = 0; i12 < list.size(); i12++) {
                    C25737p.b bVar3 = list.get(i12);
                    if (!C25732k.f88699g.equals(bVar3.f88756b)) {
                        byte[] bArr3 = bVar3.f88759e;
                        bArr3.getClass();
                        int length2 = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i11, length2);
                        i11 += length2;
                    }
                }
                return new C25737p.b(bVar.f88756b, bVar.f88757c, bVar.f88758d, bArr2, bVar.f88760f, bVar.f88761g, bVar.f88762h);
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            C25737p.b bVar4 = list.get(i13);
            if (!C25732k.f88699g.equals(bVar4.f88756b)) {
                byte[] bArr4 = bVar4.f88759e;
                bArr4.getClass();
                C23274i.a aVarM29589c = C23274i.m29589c(bArr4);
                if ((aVarM29589c == null ? -1 : aVarM29589c.f77752b) == 1) {
                    return bVar4;
                }
            }
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: a */
    public final void mo12995a(byte[] bArr) {
        this.f32439b.setPropertyByteArray("serviceCertificate", bArr);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: b */
    public final InterfaceC9217p.a mo13001b(byte[] bArr, byte[] bArr2, List<C25737p.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        C25737p.b bVarM13005k;
        byte[] bArr3;
        String str;
        byte[] bArrM29590d;
        UUID uuid = this.f32438a;
        if (list != null) {
            bVarM13005k = m13005k(uuid, list);
            byte[] bArrM29587a = bVarM13005k.f88759e;
            bArrM29587a.getClass();
            UUID uuid2 = C25732k.f88698f;
            if (uuid2.equals(uuid)) {
                byte[] bArrM29590d2 = C23274i.m29590d(bArrM29587a, uuid);
                if (bArrM29590d2 != null) {
                    bArrM29587a = bArrM29590d2;
                }
                C0497K c0497k = new C0497K(bArrM29587a);
                int iM896o = c0497k.m896o();
                short sM898q = c0497k.m898q();
                short sM898q2 = c0497k.m898q();
                if (sM898q == 1 && sM898q2 == 1) {
                    short sM898q3 = c0497k.m898q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String strM906y = c0497k.m906y(sM898q3, charset);
                    if (!strM906y.contains("<LA_URL>")) {
                        int iIndexOf = strM906y.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            C0550x.m1062g("Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str2 = strM906y.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM906y.substring(iIndexOf);
                        int i11 = iM896o + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i11);
                        byteBufferAllocate.putShort(sM898q);
                        byteBufferAllocate.putShort(sM898q2);
                        byteBufferAllocate.putShort((short) (str2.length() * 2));
                        byteBufferAllocate.put(str2.getBytes(charset));
                        bArrM29587a = byteBufferAllocate.array();
                    }
                } else {
                    C0550x.m1061f("Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrM29587a = C23274i.m29587a(uuid2, bArrM29587a);
            }
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str3 = Build.MODEL;
                if (("AFTB".equals(str3) || "AFTS".equals(str3) || "AFTM".equals(str3) || "AFTT".equals(str3)) && (bArrM29590d = C23274i.m29590d(bArrM29587a, uuid)) != null) {
                    bArrM29587a = bArrM29590d;
                }
            }
            bArr3 = bArrM29587a;
            str = bVarM13005k.f88758d;
        } else {
            bVarM13005k = null;
            bArr3 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f32439b.getKeyRequest(bArr2, bArr3, str, i10, map);
        byte[] data = keyRequest.getData();
        C25732k.f88696d.equals(uuid);
        String defaultUrl = keyRequest.getDefaultUrl();
        boolean zEquals = "<LA_URL>https://x</LA_URL>".equals(defaultUrl);
        MediaDrm mediaDrm = this.f32439b;
        if (zEquals) {
            defaultUrl = "";
        } else if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
            String propertyString = mediaDrm.getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                defaultUrl = "";
            }
        }
        if (TextUtils.isEmpty(defaultUrl) && bVarM13005k != null) {
            String str4 = bVarM13005k.f88757c;
            if (!TextUtils.isEmpty(str4)) {
                defaultUrl = str4;
            }
        }
        int requestType = keyRequest.getRequestType();
        C0550x.m1057b("getKeyRequest() DRM Capabilities securityLevel: " + mediaDrm.getPropertyString(PlayerTrackSelector.SECURITY_LEVEL_PROPERTY_KEY) + " maxHdcpLevel: " + mediaDrm.getMaxHdcpLevel() + " connectedHdcpLevel: " + mediaDrm.getConnectedHdcpLevel());
        return new InterfaceC9217p.a(requestType, defaultUrl, list, data);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: c */
    public final void mo13002c(byte[] bArr, C2478R0 c2478r0) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = this.f32439b;
                LogSessionId logSessionIdM3951a = c2478r0.m3951a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (logSessionIdM3951a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    return;
                }
                MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                playbackComponent.getClass();
                C4714b.m6999a(playbackComponent).setLogSessionId(logSessionIdM3951a);
            } catch (UnsupportedOperationException unused2) {
                C0550x.m1062g("setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void closeSession(byte[] bArr) {
        this.f32439b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: d */
    public final byte[] mo12996d() {
        return this.f32439b.getPropertyByteArray("serviceCertificate");
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: e */
    public final void mo12997e(final C9203b.a aVar) {
        this.f32439b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: androidx.media3.exoplayer.drm.s
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                C9221t c9221t = this.f32435a;
                C9203b.a aVar2 = aVar;
                c9221t.getClass();
                C0550x.m1057b("onDrmEvent() sessionId: " + C0519d0.m983a0(bArr) + " event: " + i10);
                C9203b.b bVar = C9203b.this.f32377x;
                bVar.getClass();
                bVar.obtainMessage(i10, bArr).sendToTarget();
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: f */
    public final int mo12998f() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: g */
    public final int mo13003g() {
        return this.f32439b.getMaxHdcpLevel();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final String getPropertyString(String str) {
        return this.f32439b.getPropertyString(str);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final InterfaceC9217p.b getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f32439b.getProvisionRequest();
        return new InterfaceC9217p.b(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: h */
    public final InterfaceC1886b mo12999h(byte[] bArr) throws MediaCryptoException {
        return new C9218q(this.f32438a, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: i */
    public final int mo13004i() {
        return this.f32439b.getConnectedHdcpLevel();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: j */
    public final boolean mo13000j(String str, byte[] bArr) throws Throwable {
        MediaCrypto mediaCrypto;
        Throwable th2;
        boolean zEquals;
        int i10 = Build.VERSION.SDK_INT;
        UUID uuid = this.f32438a;
        if (i10 >= 31) {
            boolean zEquals2 = uuid.equals(C25732k.f88697e);
            MediaDrm mediaDrm = this.f32439b;
            if (zEquals2) {
                String propertyString = mediaDrm.getPropertyString("version");
                zEquals = (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
            } else {
                zEquals = uuid.equals(C25732k.f88696d);
            }
            if (zEquals) {
                return mediaDrm.requiresSecureDecoder(str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto(uuid, bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
                    mediaCrypto.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto2 = mediaCrypto;
                    boolean z10 = !uuid.equals(C25732k.f88696d);
                    if (mediaCrypto2 != null) {
                        mediaCrypto2.release();
                    }
                    return z10;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                mediaCrypto = mediaCrypto2;
                th2 = th4;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final byte[] openSession() throws MediaDrmException {
        return this.f32439b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        C25732k.f88696d.equals(this.f32438a);
        MediaDrm mediaDrm = this.f32439b;
        byte[] bArrProvideKeyResponse = mediaDrm.provideKeyResponse(bArr, bArr2);
        C0550x.m1057b("provideKeyResponse() scope: " + Base64.encodeToString(bArr, 2) + " result: " + Base64.encodeToString(bArrProvideKeyResponse, 2));
        mediaDrm.queryKeyStatus(bArr).forEach(new C9219r());
        return bArrProvideKeyResponse;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f32439b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.f32439b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final synchronized void release() {
        int i10 = this.f32440c - 1;
        this.f32440c = i10;
        if (i10 == 0) {
            this.f32439b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f32439b.restoreKeys(bArr, bArr2);
    }
}
