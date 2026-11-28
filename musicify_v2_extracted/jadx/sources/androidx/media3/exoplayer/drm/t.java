package androidx.media3.exoplayer.drm;

import C3.C1005x;
import C3.K;
import C3.d0;
import J3.R0;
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
import p509z3.C7048k;
import p509z3.C7053p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F9.g f31961d = new F9.g(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f31962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaDrm f31963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31964c;

    public t(UUID uuid) throws UnsupportedSchemeException {
        uuid.getClass();
        F3.m.m("Use C.CLEARKEY_UUID instead", !C7048k.f86766c.equals(uuid));
        this.f31962a = uuid;
        MediaDrm mediaDrm = new MediaDrm(uuid);
        this.f31963b = mediaDrm;
        this.f31964c = 1;
        if (C7048k.f86768e.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
            mediaDrm.setPropertyString(PlayerTrackSelector.SECURITY_LEVEL_PROPERTY_KEY, PlayerTrackSelector.WIDEVINE_L3);
        }
    }

    public static C7053p.b k(UUID uuid, List<C7053p.b> list) {
        if (!C7048k.f86768e.equals(uuid)) {
            return list.get(0);
        }
        if (list.size() > 1) {
            C7053p.b bVar = list.get(0);
            int length = 0;
            boolean z10 = true;
            for (int i10 = 0; i10 < list.size(); i10++) {
                C7053p.b bVar2 = list.get(i10);
                if (C7048k.f86770g.equals(bVar2.f86825b)) {
                    z10 = false;
                } else {
                    byte[] bArr = bVar2.f86828e;
                    bArr.getClass();
                    if (!Objects.equals(bVar2.f86827d, bVar.f86827d) || !Objects.equals(bVar2.f86826c, bVar.f86826c) || p394t4.i.c(bArr) == null) {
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
                    C7053p.b bVar3 = list.get(i12);
                    if (!C7048k.f86770g.equals(bVar3.f86825b)) {
                        byte[] bArr3 = bVar3.f86828e;
                        bArr3.getClass();
                        int length2 = bArr3.length;
                        System.arraycopy(bArr3, 0, bArr2, i11, length2);
                        i11 += length2;
                    }
                }
                return new C7053p.b(bVar.f86825b, bVar.f86826c, bVar.f86827d, bArr2, bVar.f86829f, bVar.f86830g, bVar.f86831h);
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            C7053p.b bVar4 = list.get(i13);
            if (!C7048k.f86770g.equals(bVar4.f86825b)) {
                byte[] bArr4 = bVar4.f86828e;
                bArr4.getClass();
                t4.i.a aVarC = p394t4.i.c(bArr4);
                if ((aVarC == null ? -1 : aVarC.f76010b) == 1) {
                    return bVar4;
                }
            }
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void a(byte[] bArr) {
        this.f31963b.setPropertyByteArray("serviceCertificate", bArr);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    @Override // androidx.media3.exoplayer.drm.p
    public final p.a b(byte[] bArr, byte[] bArr2, List<C7053p.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        C7053p.b bVarK;
        byte[] bArr3;
        String str;
        byte[] bArrD;
        UUID uuid = this.f31962a;
        if (list != null) {
            bVarK = k(uuid, list);
            byte[] bArrA = bVarK.f86828e;
            bArrA.getClass();
            UUID uuid2 = C7048k.f86769f;
            if (uuid2.equals(uuid)) {
                byte[] bArrD2 = p394t4.i.d(bArrA, uuid);
                if (bArrD2 != null) {
                    bArrA = bArrD2;
                }
                K k10 = new K(bArrA);
                int iO = k10.o();
                short sQ = k10.q();
                short sQ2 = k10.q();
                if (sQ == 1 && sQ2 == 1) {
                    short sQ3 = k10.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String strY = k10.y(sQ3, charset);
                    if (!strY.contains("<LA_URL>")) {
                        int iIndexOf = strY.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            C1005x.g("Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str2 = strY.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strY.substring(iIndexOf);
                        int i11 = iO + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i11);
                        byteBufferAllocate.putShort(sQ);
                        byteBufferAllocate.putShort(sQ2);
                        byteBufferAllocate.putShort((short) (str2.length() * 2));
                        byteBufferAllocate.put(str2.getBytes(charset));
                        bArrA = byteBufferAllocate.array();
                    }
                } else {
                    C1005x.f("Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrA = p394t4.i.a(uuid2, bArrA);
            }
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str3 = Build.MODEL;
                if (("AFTB".equals(str3) || "AFTS".equals(str3) || "AFTM".equals(str3) || "AFTT".equals(str3)) && (bArrD = p394t4.i.d(bArrA, uuid)) != null) {
                    bArrA = bArrD;
                }
            }
            bArr3 = bArrA;
            str = bVarK.f86827d;
        } else {
            bVarK = null;
            bArr3 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f31963b.getKeyRequest(bArr2, bArr3, str, i10, map);
        byte[] data = keyRequest.getData();
        C7048k.f86767d.equals(uuid);
        String defaultUrl = keyRequest.getDefaultUrl();
        boolean zEquals = "<LA_URL>https://x</LA_URL>".equals(defaultUrl);
        MediaDrm mediaDrm = this.f31963b;
        if (zEquals) {
            defaultUrl = "";
        } else if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
            String propertyString = mediaDrm.getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                defaultUrl = "";
            }
        }
        if (TextUtils.isEmpty(defaultUrl) && bVarK != null) {
            String str4 = bVarK.f86826c;
            if (!TextUtils.isEmpty(str4)) {
                defaultUrl = str4;
            }
        }
        int requestType = keyRequest.getRequestType();
        C1005x.b("getKeyRequest() DRM Capabilities securityLevel: " + mediaDrm.getPropertyString(PlayerTrackSelector.SECURITY_LEVEL_PROPERTY_KEY) + " maxHdcpLevel: " + mediaDrm.getMaxHdcpLevel() + " connectedHdcpLevel: " + mediaDrm.getConnectedHdcpLevel());
        return new p.a(requestType, defaultUrl, list, data);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void c(byte[] bArr, R0 r10) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = this.f31963b;
                LogSessionId logSessionIdA = r10.a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    return;
                }
                MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                playbackComponent.getClass();
                Q0.b.a(playbackComponent).setLogSessionId(logSessionIdA);
            } catch (UnsupportedOperationException unused2) {
                C1005x.g("setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void closeSession(byte[] bArr) {
        this.f31963b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] d() {
        return this.f31963b.getPropertyByteArray("serviceCertificate");
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void e(final b.a aVar) {
        this.f31963b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: androidx.media3.exoplayer.drm.s
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                t tVar = this.f31959a;
                b.a aVar2 = aVar;
                tVar.getClass();
                C1005x.b("onDrmEvent() sessionId: " + d0.a0(bArr) + " event: " + i10);
                b.HandlerC0375b handlerC0375b = b.this.f31901x;
                handlerC0375b.getClass();
                handlerC0375b.obtainMessage(i10, bArr).sendToTarget();
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int f() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int g() {
        return this.f31963b.getMaxHdcpLevel();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final String getPropertyString(String str) {
        return this.f31963b.getPropertyString(str);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final p.b getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f31963b.getProvisionRequest();
        return new p.b(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final H3.b h(byte[] bArr) throws MediaCryptoException {
        return new q(this.f31962a, bArr);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int i() {
        return this.f31963b.getConnectedHdcpLevel();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final boolean j(String str, byte[] bArr) throws Throwable {
        MediaCrypto mediaCrypto;
        Throwable th2;
        boolean zEquals;
        int i10 = Build.VERSION.SDK_INT;
        UUID uuid = this.f31962a;
        if (i10 >= 31) {
            boolean zEquals2 = uuid.equals(C7048k.f86768e);
            MediaDrm mediaDrm = this.f31963b;
            if (zEquals2) {
                String propertyString = mediaDrm.getPropertyString("version");
                zEquals = (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
            } else {
                zEquals = uuid.equals(C7048k.f86767d);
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
                    boolean z10 = !uuid.equals(C7048k.f86767d);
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

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] openSession() throws MediaDrmException {
        return this.f31963b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        C7048k.f86767d.equals(this.f31962a);
        MediaDrm mediaDrm = this.f31963b;
        byte[] bArrProvideKeyResponse = mediaDrm.provideKeyResponse(bArr, bArr2);
        C1005x.b("provideKeyResponse() scope: " + Base64.encodeToString(bArr, 2) + " result: " + Base64.encodeToString(bArrProvideKeyResponse, 2));
        mediaDrm.queryKeyStatus(bArr).forEach(new r());
        return bArrProvideKeyResponse;
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f31963b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.f31963b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final synchronized void release() {
        int i10 = this.f31964c - 1;
        this.f31964c = i10;
        if (i10 == 0) {
            this.f31963b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f31963b.restoreKeys(bArr, bArr2);
    }
}
