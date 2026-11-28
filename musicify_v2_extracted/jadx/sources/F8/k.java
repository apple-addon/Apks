package F8;

import Ak.E;
import Ak.G;
import Gj.A;
import Gj.C1150b;
import J3.C1334e;
import android.net.Uri;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.player.AppMediaPlayerContext;
import com.apple.android.music.playback.player.AudioCodec;
import com.apple.android.music.playback.player.ExoPlayerHlsParser;
import com.apple.android.music.playback.player.HlsFormat;
import com.apple.android.music.playback.player.HlsPlaylistData;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.util.AudioDeviceCapabilities;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import jk.F;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p514z8.a f4098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVFootHillSessionControllerImpl f4100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f4101g;

    public k(String str, String keyServerUri, String keyCertUri, String keyServerProtocolType, p514z8.a aVar) {
        l.g(keyServerUri, "keyServerUri");
        l.g(keyCertUri, "keyCertUri");
        l.g(keyServerProtocolType, "keyServerProtocolType");
        this.f4095a = keyServerUri;
        this.f4096b = keyCertUri;
        this.f4097c = keyServerProtocolType;
        this.f4098d = aVar;
        String str2 = File.separator;
        Locale ROOT = Locale.ROOT;
        l.f(ROOT, "ROOT");
        String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        this.f4099e = C1334e.a(C1334e.a(str, str2, lowerCase), str2, aVar.f87247a);
        SVFootHillSessionControllerImpl sVFootHillSessionControllerImpl = new SVFootHillSessionControllerImpl(new AppMediaPlayerContext(), null, null, null, null, null, 62, null);
        PlaybackStoreConfiguration companion = PlaybackStoreConfigurationImpl.INSTANCE.getInstance();
        companion.isEnhancedAudioEnabled();
        companion.isHlsConfigurationValid();
        if (companion.isEnhancedAudioEnabled() && companion.isHlsConfigurationValid()) {
            sVFootHillSessionControllerImpl.saveInitAssetUrls(companion.getCertificateUrl(), "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate", companion.getLicenseServerUrl(), companion.getSharedLicenseKeyUri());
        } else {
            sVFootHillSessionControllerImpl.saveInitAssetUrls("https://s.mzstatic.com/skdtool_2021_certbundle.bin", "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate", "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps", "skd://itunes.apple.com/P000000000/s1/e1");
        }
        this.f4100f = sVFootHillSessionControllerImpl;
    }

    public static Pair b(Map map) {
        Object next;
        Uri uri;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (AudioCodec.AUDIO_CODEC_AAC_LC.equals(((HlsFormat) entry.getValue()).getCodecs())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String audioGroupId = ((HlsFormat) entry2.getValue()).getAudioGroupId();
            if (!A.F(audioGroupId, "downmix", false) && !A.F(audioGroupId, "binaural", false)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Iterator it = linkedHashMap2.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int bitrate = ((HlsFormat) ((Map.Entry) next).getValue()).getBitrate();
                do {
                    Object next2 = it.next();
                    int bitrate2 = ((HlsFormat) ((Map.Entry) next2).getValue()).getBitrate();
                    if (bitrate < bitrate2) {
                        next = next2;
                        bitrate = bitrate2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry3 = (Map.Entry) next;
        if (entry3 == null || (uri = (Uri) entry3.getKey()) == null) {
            return null;
        }
        return new Pair(uri, 1);
    }

    public static Pair c(Map map) {
        Object next;
        Uri uri;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (l.c(((HlsFormat) entry.getValue()).getCodecs(), AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int bitrate = ((HlsFormat) ((Map.Entry) next).getValue()).getBitrate();
                do {
                    Object next2 = it.next();
                    int bitrate2 = ((HlsFormat) ((Map.Entry) next2).getValue()).getBitrate();
                    if (bitrate < bitrate2) {
                        next = next2;
                        bitrate = bitrate2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null || (uri = (Uri) entry2.getKey()) == null) {
            return null;
        }
        return new Pair(uri, 4);
    }

    public static Pair d(Map map) {
        Object next;
        Uri uri;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            HlsFormat hlsFormat = (HlsFormat) entry.getValue();
            if (AudioCodec.AUDIO_CODEC_ALAC.equals(hlsFormat.getCodecs()) && 48000 < hlsFormat.getSampleRate()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int sampleRate = ((HlsFormat) ((Map.Entry) next).getValue()).getSampleRate();
                do {
                    Object next2 = it.next();
                    int sampleRate2 = ((HlsFormat) ((Map.Entry) next2).getValue()).getSampleRate();
                    if (sampleRate < sampleRate2) {
                        next = next2;
                        sampleRate = sampleRate2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null || (uri = (Uri) entry2.getKey()) == null) {
            return null;
        }
        return new Pair(uri, 3);
    }

    public static Pair e(Map map) {
        Object next;
        Uri uri;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            HlsFormat hlsFormat = (HlsFormat) entry.getValue();
            if (AudioCodec.AUDIO_CODEC_ALAC.equals(hlsFormat.getCodecs()) && 48000 >= hlsFormat.getSampleRate()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int sampleRate = ((HlsFormat) ((Map.Entry) next).getValue()).getSampleRate();
                do {
                    Object next2 = it.next();
                    int sampleRate2 = ((HlsFormat) ((Map.Entry) next2).getValue()).getSampleRate();
                    if (sampleRate > sampleRate2) {
                        next = next2;
                        sampleRate = sampleRate2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null || (uri = (Uri) entry2.getKey()) == null) {
            return null;
        }
        return new Pair(uri, 2);
    }

    public static int f() {
        C5143u0.f60961a.getClass();
        if (((Boolean) C5143u0.j().d(C5143u0.f60962b, Boolean.FALSE)).booleanValue() && AudioDeviceCapabilities.isDolbyAtmosAvailable(null)) {
            return 4;
        }
        String strI = C5143u0.i();
        if ("HIGH_QUALITY".equals(strI)) {
            return 1;
        }
        if ("LOSSLESS".equals(strI)) {
            return 2;
        }
        if ("HIGH_RES_LOSSLESS".equals(strI)) {
            return 3;
        }
        if ("DOLBY_ATMOS".equals(strI)) {
            return 4;
        }
        if ("DOLBY_AUDIO".equals(strI)) {
            return 5;
        }
        "NONE".equals(strI);
        return 1;
    }

    public static Pair g(int i10, Map map) {
        if (i10 == 2) {
            Pair pairE = e(map);
            return pairE == null ? b(map) : pairE;
        }
        if (i10 == 3) {
            Pair pairD = d(map);
            if (pairD != null) {
                return pairD;
            }
            Pair pairE2 = e(map);
            return pairE2 == null ? b(map) : pairE2;
        }
        if (i10 != 4) {
            return b(map);
        }
        if (l.c(C5143u0.i(), "HIGH_RES_LOSSLESS")) {
            Pair pairC = c(map);
            if (pairC != null) {
                return pairC;
            }
            Pair pairD2 = d(map);
            if (pairD2 != null) {
                return pairD2;
            }
            Pair pairE3 = e(map);
            return pairE3 == null ? b(map) : pairE3;
        }
        if (!l.c(C5143u0.i(), "LOSSLESS")) {
            Pair pairC2 = c(map);
            return pairC2 == null ? b(map) : pairC2;
        }
        Pair pairC3 = c(map);
        if (pairC3 != null) {
            return pairC3;
        }
        Pair pairE4 = e(map);
        return pairE4 == null ? b(map) : pairE4;
    }

    public final void a(h hVar) {
        Objects.toString(hVar);
        H1.a.h(new File(this.f4099e));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
    
        if (r14 == r0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(com.apple.android.music.playback.player.HlsPlaylistData r13, p150gi.c r14) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException, com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException, java.lang.RuntimeException {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F8.k.h(com.apple.android.music.playback.player.HlsPlaylistData, gi.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<Uri, HlsFormat> i(Uri uri) throws IOException {
        String str = File.separator;
        String lastPathSegment = uri.getLastPathSegment();
        StringBuilder sb2 = new StringBuilder();
        String str2 = this.f4099e;
        sb2.append(str2);
        sb2.append(str);
        sb2.append(lastPathSegment);
        String string = sb2.toString();
        uri.toString();
        G g10 = A8.c.f366a;
        String string2 = uri.toString();
        l.f(string2, "toString(...)");
        E eD = A8.c.a(string2, null).d();
        if (!eD.f622a.c()) {
            this.f4101g = h.NETWORK_CONSTRAINT_ERROR;
            return null;
        }
        F f10 = (F) eD.f623b;
        if (f10 == null) {
            return null;
        }
        String strI = f10.i();
        new File(str2).mkdirs();
        RandomAccessFile randomAccessFile = new RandomAccessFile(string, "rw");
        randomAccessFile.setLength(0L);
        byte[] bytes = strI.getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        randomAccessFile.write(bytes);
        randomAccessFile.close();
        return ExoPlayerHlsParser.INSTANCE.getVariantsFromHlsMasterPlaylist(uri, strI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HlsPlaylistData j(Uri uri) throws IOException {
        String str = File.separator;
        String lastPathSegment = uri.getLastPathSegment();
        StringBuilder sb2 = new StringBuilder();
        String str2 = this.f4099e;
        sb2.append(str2);
        sb2.append(str);
        sb2.append(lastPathSegment);
        String string = sb2.toString();
        uri.toString();
        G g10 = A8.c.f366a;
        String string2 = uri.toString();
        l.f(string2, "toString(...)");
        E eD = A8.c.a(string2, null).d();
        if (!eD.f622a.c()) {
            this.f4101g = h.NETWORK_CONSTRAINT_ERROR;
            return null;
        }
        F f10 = (F) eD.f623b;
        if (f10 == null) {
            return null;
        }
        String strI = f10.i();
        new File(str2).mkdirs();
        RandomAccessFile randomAccessFile = new RandomAccessFile(string, "rw");
        randomAccessFile.setLength(0L);
        byte[] bytes = strI.getBytes(C1150b.f5517b);
        l.f(bytes, "getBytes(...)");
        randomAccessFile.write(bytes);
        randomAccessFile.close();
        HlsPlaylistData playlistFromHlsPlaylist = ExoPlayerHlsParser.INSTANCE.getPlaylistFromHlsPlaylist(uri, strI);
        if (playlistFromHlsPlaylist != null) {
            return playlistFromHlsPlaylist;
        }
        this.f4101g = h.STORE_ERROR;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(p150gi.c cVar) {
        j jVar;
        HlsPlaylistData hlsPlaylistDataJ;
        Uri uri;
        Integer num;
        Uri uri2;
        AudioQuality audioQuality;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f4094h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f4094h = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj = jVar.f4092f;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f4094h;
        try {
            if (i11 == 0) {
                r.b(obj);
                String str = this.f4098d.f87260o;
                if (str == null) {
                    h hVar = h.STORE_ERROR;
                    this.f4101g = hVar;
                    a(hVar);
                    return Unit.f62964a;
                }
                Uri uri3 = Uri.parse(str);
                Map<Uri, HlsFormat> mapI = i(uri3);
                if (mapI == null) {
                    h hVar2 = h.RETRY_ITEM;
                    this.f4101g = hVar2;
                    a(hVar2);
                    return Unit.f62964a;
                }
                int iF = f();
                if (iF == -1) {
                    h hVar3 = h.RETRY_DIFFERENT_FLAVOR;
                    this.f4101g = hVar3;
                    a(hVar3);
                    return Unit.f62964a;
                }
                Pair pairG = g(iF, mapI);
                Uri uri4 = pairG != null ? (Uri) pairG.getFirst() : null;
                Integer num2 = pairG != null ? (Integer) pairG.getSecond() : null;
                if (uri4 == null) {
                    h hVar4 = h.STORE_ERROR;
                    this.f4101g = hVar4;
                    a(hVar4);
                    return Unit.f62964a;
                }
                if (num2 == null) {
                    h hVar5 = h.STORE_ERROR;
                    this.f4101g = hVar5;
                    a(hVar5);
                    return Unit.f62964a;
                }
                hlsPlaylistDataJ = j(uri4);
                if (hlsPlaylistDataJ == null) {
                    h hVar6 = h.RETRY_ITEM;
                    this.f4101g = hVar6;
                    a(hVar6);
                    return Unit.f62964a;
                }
                jVar.f4087a = this;
                jVar.f4088b = uri3;
                jVar.f4089c = uri4;
                jVar.f4090d = num2;
                jVar.f4091e = hlsPlaylistDataJ;
                jVar.f4094h = 1;
                if (h(hlsPlaylistDataJ, jVar) == aVar) {
                    return aVar;
                }
                uri = uri3;
                num = num2;
                uri2 = uri4;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                HlsPlaylistData hlsPlaylistData = jVar.f4091e;
                num = jVar.f4090d;
                uri2 = jVar.f4089c;
                uri = jVar.f4088b;
                k kVar = jVar.f4087a;
                try {
                    r.b(obj);
                    hlsPlaylistDataJ = hlsPlaylistData;
                    this = kVar;
                } catch (Exception unused) {
                    this = kVar;
                    h hVar7 = h.RETRY_ITEM;
                    this.f4101g = hVar7;
                    this.a(hVar7);
                }
            }
            p514z8.a aVar2 = this.f4098d;
            String str2 = this.f4099e;
            aVar2.f87256j = str2;
            aVar2.f87261p = uri.getLastPathSegment();
            aVar2.f87255i = hlsPlaylistDataJ.getFileName();
            aVar2.f87253g = hlsPlaylistDataJ.getFileDownloadUri();
            aVar2.f87254h = hlsPlaylistDataJ.getFileSize();
            switch (num.intValue()) {
                case -1:
                    audioQuality = AudioQuality.NONE;
                    break;
                case 0:
                    audioQuality = AudioQuality.HIGH_EFFICIENCY;
                    break;
                case 1:
                    audioQuality = AudioQuality.HIGH_QUALITY;
                    break;
                case 2:
                    audioQuality = AudioQuality.LOSSLESS;
                    break;
                case 3:
                    audioQuality = AudioQuality.HIGH_RES_LOSSLESS;
                    break;
                case 4:
                    audioQuality = AudioQuality.DOLBY_ATMOS;
                    break;
                case 5:
                    audioQuality = AudioQuality.DOLBY_AUDIO;
                    break;
                default:
                    audioQuality = AudioQuality.HIGH_QUALITY;
                    break;
            }
            Objects.toString(audioQuality);
            aVar2.l = audioQuality;
            String str3 = this.f4099e;
            String str4 = aVar2.f87261p;
            if (str4 == null) {
                str4 = "";
            }
            String lastPathSegment = uri2.getLastPathSegment();
            String str5 = lastPathSegment == null ? "" : lastPathSegment;
            String str6 = aVar2.f87255i;
            HlsDownloadInfo.INSTANCE.serializing(new File(str2), new HlsDownloadInfo(str3, str4, str5, str6 == null ? "" : str6, num.intValue(), aVar2.f87254h));
        } catch (Exception unused2) {
        }
        return Unit.f62964a;
    }
}
