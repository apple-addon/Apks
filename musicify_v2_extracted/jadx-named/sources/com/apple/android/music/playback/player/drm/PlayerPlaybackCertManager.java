package com.apple.android.music.playback.player.drm;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.playback.util.FileUtils;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p195J3.C2495e;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import p987z3.C25744w;
import p994zb.C25776d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0002\"!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;", "certType", "", "getCertFilename", "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;", "getPlaybackAssetsDirectory", "()Ljava/lang/String;", "getCertFilePath", "Lz3/w;", "mediaItem", "getCertUrl", "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;", "certUrl", "", "readCertificateFromRemote", "(Ljava/lang/String;)[B", "filename", "readCertificateFromLocalFile", "cert", "", "writeCertificateToLocalFile", "(Ljava/lang/String;[B)V", "fetchCertificate", "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B", "removeCertFile", "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)V", "Landroid/content/Context;", "Companion", "CertType", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerPlaybackCertManager {
    public static final String DEFAULT_FAIRPLAY_CERT_URL = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate";
    public static final String DEFAULT_WIDEVINE_CERT_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/widevineCert";
    public static final String FAIRPLAY_CERT = "fairplay_cert";
    public static final String PLAYBACK_ASSETS_DIRECTORY = "playback_assets";
    public static final String TAG = "PlayerCertManager";
    public static final String WIDEVINE_CERT = "widevine_cert";
    private final Context context;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;", "", "<init>", "(Ljava/lang/String;I)V", "Widevine", "FairPlay", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum CertType {
        Widevine,
        FairPlay;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<CertType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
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

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1", m24904f = "PlayerPlaybackCertManager.kt", m24905l = {85}, m24906m = "invokeSuspend")
    public static final class C134971 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Integer>, Object> {
        final /* synthetic */ C19964F<byte[]> $cert;
        final /* synthetic */ String $certUrl;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134971(C19964F<byte[]> c19964f, String str, Continuation<? super C134971> continuation) {
            super(2, continuation);
            this.$cert = c19964f;
            this.$certUrl = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C134971(this.$cert, this.$certUrl, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Integer> continuation) {
            return ((C134971) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IOException {
            C19964F<byte[]> c19964f;
            T t9;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19964F<byte[]> c19964f2 = this.$cert;
                C0767v.m1394e();
                String str = this.$certUrl;
                this.L$0 = c19964f2;
                this.label = 1;
                Serializable serializableM32197a = C25776d.m32197a(str, this);
                if (serializableM32197a == enumC18475a) {
                    return enumC18475a;
                }
                c19964f = c19964f2;
                t9 = serializableM32197a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f = (C19964F) this.L$0;
                C8541r.m11034b(obj);
                t9 = obj;
            }
            c19964f.f64587a = t9;
            return new Integer(Log.d(PlayerPlaybackCertManager.TAG, "readCertificateFromRemote() certSize: " + this.$cert.f64587a.length));
        }
    }

    public PlayerPlaybackCertManager(Context context) {
        C19981l.m26525g(context, "context");
        this.context = context;
    }

    public static /* synthetic */ byte[] fetchCertificate$default(PlayerPlaybackCertManager playerPlaybackCertManager, C25744w c25744w, CertType certType, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            certType = CertType.Widevine;
        }
        return playerPlaybackCertManager.fetchCertificate(c25744w, certType);
    }

    private final String getCertFilePath(CertType certType) {
        return C2495e.m3980a(getPlaybackAssetsDirectory(), File.separator, getCertFilename(certType));
    }

    private final String getCertFilename(CertType certType) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[certType.ordinal()];
        if (i10 == 1) {
            return WIDEVINE_CERT;
        }
        if (i10 == 2) {
            return FAIRPLAY_CERT;
        }
        throw new C8537n();
    }

    private final String getCertUrl(C25744w mediaItem, CertType certType) {
        String string;
        String string2;
        int i10 = WhenMappings.$EnumSwitchMapping$0[certType.ordinal()];
        if (i10 == 1) {
            Bundle bundle = mediaItem.f88928d.f89108J;
            return (bundle == null || (string = bundle.getString("widevineCertificateUrl")) == null) ? DEFAULT_WIDEVINE_CERT_URL : string;
        }
        if (i10 != 2) {
            throw new C8537n();
        }
        Bundle bundle2 = mediaItem.f88928d.f89108J;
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
        C19964F c19964f = new C19964F();
        c19964f.f64587a = new byte[0];
        C4101g.m6222d(C18311f.f58862a, new C134971(c19964f, certUrl, null));
        return (byte[]) c19964f.f64587a;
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

    public final synchronized byte[] fetchCertificate(C25744w mediaItem, CertType certType) {
        C19981l.m26525g(mediaItem, "mediaItem");
        C19981l.m26525g(certType, "certType");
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
        C19981l.m26525g(certType, "certType");
        certType.name();
        new FileUtils(this.context).deleteFile(getCertFilePath(certType));
    }
}
