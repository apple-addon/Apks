package com.apple.android.music.playback.player.drm;

import D1.v;
import J3.C1334e;
import Nj.C1699g;
import Nj.G;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.playback.util.FileUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p108ei.f;
import p150gi.e;
import p150gi.i;
import p169hi.a;
import p308oi.p;
import p509z3.C7059w;
import p516zb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0002\"!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006#"}, d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;", "certType", "", "getCertFilename", "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;", "getPlaybackAssetsDirectory", "()Ljava/lang/String;", "getCertFilePath", "Lz3/w;", "mediaItem", "getCertUrl", "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;", "certUrl", "", "readCertificateFromRemote", "(Ljava/lang/String;)[B", "filename", "readCertificateFromLocalFile", "cert", "", "writeCertificateToLocalFile", "(Ljava/lang/String;[B)V", "fetchCertificate", "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B", "removeCertFile", "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)V", "Landroid/content/Context;", "Companion", "CertType", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerPlaybackCertManager {
    public static final String DEFAULT_FAIRPLAY_CERT_URL = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate";
    public static final String DEFAULT_WIDEVINE_CERT_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/widevineCert";
    public static final String FAIRPLAY_CERT = "fairplay_cert";
    public static final String PLAYBACK_ASSETS_DIRECTORY = "playback_assets";
    public static final String TAG = "PlayerCertManager";
    public static final String WIDEVINE_CERT = "widevine_cert";
    private final Context context;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;", "", "<init>", "(Ljava/lang/String;I)V", "Widevine", "FairPlay", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CertType {
        Widevine,
        FairPlay;

        private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

        public static a<CertType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CertType.values().length];
            try {
                iArr[CertType.Widevine.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CertType.FairPlay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1", f = "PlayerPlaybackCertManager.kt", l = {85}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Integer>, Object> {
        final /* synthetic */ F<byte[]> $cert;
        final /* synthetic */ String $certUrl;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(F<byte[]> f10, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cert = f10;
            this.$certUrl = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cert, this.$certUrl, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Integer> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IOException {
            F<byte[]> f10;
            T t9;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                F<byte[]> f11 = this.$cert;
                v.e();
                String str = this.$certUrl;
                this.L$0 = f11;
                this.label = 1;
                Serializable serializableA = d.a(str, this);
                if (serializableA == aVar) {
                    return aVar;
                }
                f10 = f11;
                t9 = serializableA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f10 = (F) this.L$0;
                r.b(obj);
                t9 = obj;
            }
            f10.f62969a = t9;
            return new Integer(Log.d(PlayerPlaybackCertManager.TAG, "readCertificateFromRemote() certSize: " + this.$cert.f62969a.length));
        }
    }

    public PlayerPlaybackCertManager(Context context) {
        l.g(context, "context");
        this.context = context;
    }

    public static /* synthetic */ byte[] fetchCertificate$default(PlayerPlaybackCertManager playerPlaybackCertManager, C7059w c7059w, CertType certType, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            certType = CertType.Widevine;
        }
        return playerPlaybackCertManager.fetchCertificate(c7059w, certType);
    }

    private final String getCertFilePath(CertType certType) {
        return C1334e.a(getPlaybackAssetsDirectory(), File.separator, getCertFilename(certType));
    }

    private final String getCertFilename(CertType certType) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[certType.ordinal()];
        if (i10 == 1) {
            return WIDEVINE_CERT;
        }
        if (i10 == 2) {
            return FAIRPLAY_CERT;
        }
        throw new n();
    }

    private final String getCertUrl(C7059w mediaItem, CertType certType) {
        String string;
        String string2;
        int i10 = WhenMappings.$EnumSwitchMapping$0[certType.ordinal()];
        if (i10 == 1) {
            Bundle bundle = mediaItem.f86992d.f87167J;
            return (bundle == null || (string = bundle.getString("widevineCertificateUrl")) == null) ? DEFAULT_WIDEVINE_CERT_URL : string;
        }
        if (i10 != 2) {
            throw new n();
        }
        Bundle bundle2 = mediaItem.f86992d.f87167J;
        return (bundle2 == null || (string2 = bundle2.getString("fpsCertificateUrl")) == null) ? "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate" : string2;
    }

    private final String getPlaybackAssetsDirectory() {
        return this.context.getFilesDir() + File.separator + PLAYBACK_ASSETS_DIRECTORY;
    }

    private final byte[] readCertificateFromLocalFile(String filename) {
        byte[] bArr = new byte[0];
        try {
            return new FileUtils(this.context).readFromFile(getPlaybackAssetsDirectory() + File.separator + filename);
        } catch (Exception e10) {
            e10.getMessage();
            return bArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, byte[]] */
    private final byte[] readCertificateFromRemote(String certUrl) throws Throwable {
        F f10 = new F();
        f10.f62969a = new byte[0];
        C1699g.d(f.f57341a, new AnonymousClass1(f10, certUrl, null));
        return (byte[]) f10.f62969a;
    }

    private final void writeCertificateToLocalFile(String filename, byte[] cert) {
        try {
            FileUtils fileUtils = new FileUtils(this.context);
            String playbackAssetsDirectory = getPlaybackAssetsDirectory();
            fileUtils.createDirectoryIfNeeded(playbackAssetsDirectory);
            fileUtils.writeToFile(playbackAssetsDirectory + File.separator + filename, cert);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final synchronized byte[] fetchCertificate(C7059w mediaItem, CertType certType) {
        l.g(mediaItem, "mediaItem");
        l.g(certType, "certType");
        certType.name();
        byte[] certificateFromLocalFile = readCertificateFromLocalFile(getCertFilename(certType));
        if (!(certificateFromLocalFile.length == 0)) {
            return certificateFromLocalFile;
        }
        byte[] certificateFromRemote = readCertificateFromRemote(getCertUrl(mediaItem, certType));
        if (!(certificateFromRemote.length == 0)) {
            writeCertificateToLocalFile(getCertFilename(certType), certificateFromRemote);
        }
        return certificateFromRemote;
    }

    public final void removeCertFile(CertType certType) {
        l.g(certType, "certType");
        certType.name();
        new FileUtils(this.context).deleteFile(getCertFilePath(certType));
    }
}
