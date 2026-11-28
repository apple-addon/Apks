package p117F8;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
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
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p008A8.C0092c;
import p020Ak.C0176E;
import p020Ak.C0178G;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p152H1.C1865a;
import p195J3.C2495e;
import p712ja.C19465u0;
import p721jk.AbstractC19577F;
import p992z8.C25755a;

/* JADX INFO: renamed from: F8.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1354k {

    /* JADX INFO: renamed from: a */
    public final String f4110a;

    /* JADX INFO: renamed from: b */
    public final String f4111b;

    /* JADX INFO: renamed from: c */
    public final String f4112c;

    /* JADX INFO: renamed from: d */
    public final C25755a f4113d;

    /* JADX INFO: renamed from: e */
    public final String f4114e;

    /* JADX INFO: renamed from: f */
    public final SVFootHillSessionControllerImpl f4115f;

    /* JADX INFO: renamed from: g */
    public EnumC1351h f4116g;

    public C1354k(String str, String keyServerUri, String keyCertUri, String keyServerProtocolType, C25755a c25755a) {
        C19981l.m26525g(keyServerUri, "keyServerUri");
        C19981l.m26525g(keyCertUri, "keyCertUri");
        C19981l.m26525g(keyServerProtocolType, "keyServerProtocolType");
        this.f4110a = keyServerUri;
        this.f4111b = keyCertUri;
        this.f4112c = keyServerProtocolType;
        this.f4113d = c25755a;
        String str2 = File.separator;
        Locale ROOT = Locale.ROOT;
        C19981l.m26524f(ROOT, "ROOT");
        String lowerCase = MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase(ROOT);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        this.f4114e = C2495e.m3980a(C2495e.m3980a(str, str2, lowerCase), str2, c25755a.f89192a);
        SVFootHillSessionControllerImpl sVFootHillSessionControllerImpl = new SVFootHillSessionControllerImpl(new AppMediaPlayerContext(), null, null, null, null, null, 62, null);
        PlaybackStoreConfiguration companion = PlaybackStoreConfigurationImpl.INSTANCE.getInstance();
        companion.isEnhancedAudioEnabled();
        companion.isHlsConfigurationValid();
        if (companion.isEnhancedAudioEnabled() && companion.isHlsConfigurationValid()) {
            sVFootHillSessionControllerImpl.saveInitAssetUrls(companion.getCertificateUrl(), "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate", companion.getLicenseServerUrl(), companion.getSharedLicenseKeyUri());
        } else {
            sVFootHillSessionControllerImpl.saveInitAssetUrls("https://s.mzstatic.com/skdtool_2021_certbundle.bin", "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate", "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps", "skd://itunes.apple.com/P000000000/s1/e1");
        }
        this.f4115f = sVFootHillSessionControllerImpl;
    }

    /* JADX INFO: renamed from: b */
    public static Pair m2269b(Map map) {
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
            if (!C1708A.m2849F(audioGroupId, "downmix", false) && !C1708A.m2849F(audioGroupId, "binaural", false)) {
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

    /* JADX INFO: renamed from: c */
    public static Pair m2270c(Map map) {
        Object next;
        Uri uri;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (C19981l.m26521c(((HlsFormat) entry.getValue()).getCodecs(), AudioCodec.AUDIO_CODEC_EAC3_JOC)) {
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

    /* JADX INFO: renamed from: d */
    public static Pair m2271d(Map map) {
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

    /* JADX INFO: renamed from: e */
    public static Pair m2272e(Map map) {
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

    /* JADX INFO: renamed from: f */
    public static int m2273f() {
        C19465u0.f62547a.getClass();
        if (((Boolean) C19465u0.m25828j().m25679d(C19465u0.f62548b, Boolean.FALSE)).booleanValue() && AudioDeviceCapabilities.isDolbyAtmosAvailable(null)) {
            return 4;
        }
        String strM25827i = C19465u0.m25827i();
        if ("HIGH_QUALITY".equals(strM25827i)) {
            return 1;
        }
        if ("LOSSLESS".equals(strM25827i)) {
            return 2;
        }
        if ("HIGH_RES_LOSSLESS".equals(strM25827i)) {
            return 3;
        }
        if ("DOLBY_ATMOS".equals(strM25827i)) {
            return 4;
        }
        if ("DOLBY_AUDIO".equals(strM25827i)) {
            return 5;
        }
        "NONE".equals(strM25827i);
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public static Pair m2274g(int i10, Map map) {
        if (i10 == 2) {
            Pair pairM2272e = m2272e(map);
            return pairM2272e == null ? m2269b(map) : pairM2272e;
        }
        if (i10 == 3) {
            Pair pairM2271d = m2271d(map);
            if (pairM2271d != null) {
                return pairM2271d;
            }
            Pair pairM2272e2 = m2272e(map);
            return pairM2272e2 == null ? m2269b(map) : pairM2272e2;
        }
        if (i10 != 4) {
            return m2269b(map);
        }
        if (C19981l.m26521c(C19465u0.m25827i(), "HIGH_RES_LOSSLESS")) {
            Pair pairM2270c = m2270c(map);
            if (pairM2270c != null) {
                return pairM2270c;
            }
            Pair pairM2271d2 = m2271d(map);
            if (pairM2271d2 != null) {
                return pairM2271d2;
            }
            Pair pairM2272e3 = m2272e(map);
            return pairM2272e3 == null ? m2269b(map) : pairM2272e3;
        }
        if (!C19981l.m26521c(C19465u0.m25827i(), "LOSSLESS")) {
            Pair pairM2270c2 = m2270c(map);
            return pairM2270c2 == null ? m2269b(map) : pairM2270c2;
        }
        Pair pairM2270c3 = m2270c(map);
        if (pairM2270c3 != null) {
            return pairM2270c3;
        }
        Pair pairM2272e4 = m2272e(map);
        return pairM2272e4 == null ? m2269b(map) : pairM2272e4;
    }

    /* JADX INFO: renamed from: a */
    public final void m2275a(EnumC1351h enumC1351h) {
        Objects.toString(enumC1351h);
        C1865a.m3092h(new File(this.f4114e));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
    
        if (r14 == r0) goto L45;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2276h(HlsPlaylistData hlsPlaylistData, AbstractC18775c abstractC18775c) throws DrmCertificateException, DrmLicenseKeyException, RuntimeException {
        C1352i c1352i;
        C1354k c1354k;
        HlsPlaylistData hlsPlaylistData2;
        LicenseKeyData licenseKeyData;
        String str;
        if (abstractC18775c instanceof C1352i) {
            c1352i = (C1352i) abstractC18775c;
            int i10 = c1352i.f4101e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1352i.f4101e = i10 - Integer.MIN_VALUE;
            } else {
                c1352i = new C1352i(this, abstractC18775c);
            }
        } else {
            c1352i = new C1352i(this, abstractC18775c);
        }
        C1352i c1352i2 = c1352i;
        Object objProvisionLicenseKey = c1352i2.f4099c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1352i2.f4101e;
        if (i11 == 0) {
            C8541r.m11034b(objProvisionLicenseKey);
            c1352i2.f4097a = this;
            c1352i2.f4098b = hlsPlaylistData;
            c1352i2.f4101e = 1;
            if (this.f4115f.provisionCertificate(this.f4111b, "1", c1352i2) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            hlsPlaylistData = c1352i2.f4098b;
            this = c1352i2.f4097a;
            C8541r.m11034b(objProvisionLicenseKey);
        } else if (i11 == 2) {
            hlsPlaylistData2 = c1352i2.f4098b;
            c1354k = c1352i2.f4097a;
            C8541r.m11034b(objProvisionLicenseKey);
            licenseKeyData = (LicenseKeyData) objProvisionLicenseKey;
            if (licenseKeyData.getKey().length() != 0 || licenseKeyData.requiresRefresh()) {
                throw new RuntimeException("ERROR invalid shared key");
            }
            objProvisionLicenseKey = null;
            c1352i2.f4097a = null;
            c1352i2.f4098b = null;
            c1352i2.f4101e = 3;
            C25755a c25755a = c1354k.f4113d;
            String str2 = c25755a.f89192a;
            if (str2 != null && (str = c25755a.f89193b) != null && str.length() != 0) {
                objProvisionLicenseKey = c1354k.f4115f.provisionLicenseKey(str2, c1354k.f4110a, hlsPlaylistData2.getEncryptionKeyUri(), c1354k.f4112c, hlsPlaylistData2.getEncryptionKeyVersion(), c1354k.f4111b, c1354k.f4114e, c1352i2);
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objProvisionLicenseKey);
        }
        LicenseKeyData licenseKeyData2 = (LicenseKeyData) objProvisionLicenseKey;
        if (licenseKeyData2 == null || licenseKeyData2.getKey().length() == 0 || licenseKeyData2.requiresRefresh() || !licenseKeyData2.isOffline()) {
            throw new RuntimeException("ERROR invalid content key");
        }
        return Unit.f64582a;
        c1352i2.f4097a = this;
        c1352i2.f4098b = hlsPlaylistData;
        c1352i2.f4101e = 2;
        this.getClass();
        objProvisionLicenseKey = this.f4115f.provisionLicenseKey("0", this.f4110a, hlsPlaylistData.getPreFetchEncryptionKeyUri().length() == 0 ? "skd://itunes.apple.com/P000000000/s1/e1" : hlsPlaylistData.getPreFetchEncryptionKeyUri(), this.f4112c, hlsPlaylistData.getPreFetchEncryptionKeyVersion(), this.f4111b, null, c1352i2);
        if (objProvisionLicenseKey != enumC18475a) {
            HlsPlaylistData hlsPlaylistData3 = hlsPlaylistData;
            c1354k = this;
            hlsPlaylistData2 = hlsPlaylistData3;
            licenseKeyData = (LicenseKeyData) objProvisionLicenseKey;
            if (licenseKeyData.getKey().length() != 0) {
            }
            throw new RuntimeException("ERROR invalid shared key");
        }
        return enumC18475a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final Map<Uri, HlsFormat> m2277i(Uri uri) throws IOException {
        String str = File.separator;
        String lastPathSegment = uri.getLastPathSegment();
        StringBuilder sb2 = new StringBuilder();
        String str2 = this.f4114e;
        sb2.append(str2);
        sb2.append(str);
        sb2.append(lastPathSegment);
        String string = sb2.toString();
        uri.toString();
        C0178G c0178g = C0092c.f330a;
        String string2 = uri.toString();
        C19981l.m26524f(string2, "toString(...)");
        C0176E c0176eMo377d = C0092c.m243a(string2, null).mo377d();
        if (!c0176eMo377d.f599a.m25975c()) {
            this.f4116g = EnumC1351h.NETWORK_CONSTRAINT_ERROR;
            return null;
        }
        AbstractC19577F abstractC19577F = (AbstractC19577F) c0176eMo377d.f600b;
        if (abstractC19577F == null) {
            return null;
        }
        String strM25981i = abstractC19577F.m25981i();
        new File(str2).mkdirs();
        RandomAccessFile randomAccessFile = new RandomAccessFile(string, "rw");
        randomAccessFile.setLength(0L);
        byte[] bytes = strM25981i.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        randomAccessFile.write(bytes);
        randomAccessFile.close();
        return ExoPlayerHlsParser.INSTANCE.getVariantsFromHlsMasterPlaylist(uri, strM25981i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final HlsPlaylistData m2278j(Uri uri) throws IOException {
        String str = File.separator;
        String lastPathSegment = uri.getLastPathSegment();
        StringBuilder sb2 = new StringBuilder();
        String str2 = this.f4114e;
        sb2.append(str2);
        sb2.append(str);
        sb2.append(lastPathSegment);
        String string = sb2.toString();
        uri.toString();
        C0178G c0178g = C0092c.f330a;
        String string2 = uri.toString();
        C19981l.m26524f(string2, "toString(...)");
        C0176E c0176eMo377d = C0092c.m243a(string2, null).mo377d();
        if (!c0176eMo377d.f599a.m25975c()) {
            this.f4116g = EnumC1351h.NETWORK_CONSTRAINT_ERROR;
            return null;
        }
        AbstractC19577F abstractC19577F = (AbstractC19577F) c0176eMo377d.f600b;
        if (abstractC19577F == null) {
            return null;
        }
        String strM25981i = abstractC19577F.m25981i();
        new File(str2).mkdirs();
        RandomAccessFile randomAccessFile = new RandomAccessFile(string, "rw");
        randomAccessFile.setLength(0L);
        byte[] bytes = strM25981i.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        randomAccessFile.write(bytes);
        randomAccessFile.close();
        HlsPlaylistData playlistFromHlsPlaylist = ExoPlayerHlsParser.INSTANCE.getPlaylistFromHlsPlaylist(uri, strM25981i);
        if (playlistFromHlsPlaylist != null) {
            return playlistFromHlsPlaylist;
        }
        this.f4116g = EnumC1351h.STORE_ERROR;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m2279k(AbstractC18775c abstractC18775c) {
        C1353j c1353j;
        HlsPlaylistData hlsPlaylistDataM2278j;
        Uri uri;
        Integer num;
        Uri uri2;
        AudioQuality audioQuality;
        if (abstractC18775c instanceof C1353j) {
            c1353j = (C1353j) abstractC18775c;
            int i10 = c1353j.f4109h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1353j.f4109h = i10 - Integer.MIN_VALUE;
            } else {
                c1353j = new C1353j(this, abstractC18775c);
            }
        } else {
            c1353j = new C1353j(this, abstractC18775c);
        }
        Object obj = c1353j.f4107f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1353j.f4109h;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                String str = this.f4113d.f89206o;
                if (str == null) {
                    EnumC1351h enumC1351h = EnumC1351h.STORE_ERROR;
                    this.f4116g = enumC1351h;
                    m2275a(enumC1351h);
                    return Unit.f64582a;
                }
                Uri uri3 = Uri.parse(str);
                Map<Uri, HlsFormat> mapM2277i = m2277i(uri3);
                if (mapM2277i == null) {
                    EnumC1351h enumC1351h2 = EnumC1351h.RETRY_ITEM;
                    this.f4116g = enumC1351h2;
                    m2275a(enumC1351h2);
                    return Unit.f64582a;
                }
                int iM2273f = m2273f();
                if (iM2273f == -1) {
                    EnumC1351h enumC1351h3 = EnumC1351h.RETRY_DIFFERENT_FLAVOR;
                    this.f4116g = enumC1351h3;
                    m2275a(enumC1351h3);
                    return Unit.f64582a;
                }
                Pair pairM2274g = m2274g(iM2273f, mapM2277i);
                Uri uri4 = pairM2274g != null ? (Uri) pairM2274g.getFirst() : null;
                Integer num2 = pairM2274g != null ? (Integer) pairM2274g.getSecond() : null;
                if (uri4 == null) {
                    EnumC1351h enumC1351h4 = EnumC1351h.STORE_ERROR;
                    this.f4116g = enumC1351h4;
                    m2275a(enumC1351h4);
                    return Unit.f64582a;
                }
                if (num2 == null) {
                    EnumC1351h enumC1351h5 = EnumC1351h.STORE_ERROR;
                    this.f4116g = enumC1351h5;
                    m2275a(enumC1351h5);
                    return Unit.f64582a;
                }
                hlsPlaylistDataM2278j = m2278j(uri4);
                if (hlsPlaylistDataM2278j == null) {
                    EnumC1351h enumC1351h6 = EnumC1351h.RETRY_ITEM;
                    this.f4116g = enumC1351h6;
                    m2275a(enumC1351h6);
                    return Unit.f64582a;
                }
                c1353j.f4102a = this;
                c1353j.f4103b = uri3;
                c1353j.f4104c = uri4;
                c1353j.f4105d = num2;
                c1353j.f4106e = hlsPlaylistDataM2278j;
                c1353j.f4109h = 1;
                if (m2276h(hlsPlaylistDataM2278j, c1353j) == enumC18475a) {
                    return enumC18475a;
                }
                uri = uri3;
                num = num2;
                uri2 = uri4;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                HlsPlaylistData hlsPlaylistData = c1353j.f4106e;
                num = c1353j.f4105d;
                uri2 = c1353j.f4104c;
                uri = c1353j.f4103b;
                C1354k c1354k = c1353j.f4102a;
                try {
                    C8541r.m11034b(obj);
                    hlsPlaylistDataM2278j = hlsPlaylistData;
                    this = c1354k;
                } catch (Exception unused) {
                    this = c1354k;
                    EnumC1351h enumC1351h7 = EnumC1351h.RETRY_ITEM;
                    this.f4116g = enumC1351h7;
                    this.m2275a(enumC1351h7);
                }
            }
            C25755a c25755a = this.f4113d;
            String str2 = this.f4114e;
            c25755a.f89201j = str2;
            c25755a.f89207p = uri.getLastPathSegment();
            c25755a.f89200i = hlsPlaylistDataM2278j.getFileName();
            c25755a.f89198g = hlsPlaylistDataM2278j.getFileDownloadUri();
            c25755a.f89199h = hlsPlaylistDataM2278j.getFileSize();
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
            c25755a.f89203l = audioQuality;
            String str3 = this.f4114e;
            String str4 = c25755a.f89207p;
            if (str4 == null) {
                str4 = "";
            }
            String lastPathSegment = uri2.getLastPathSegment();
            String str5 = lastPathSegment == null ? "" : lastPathSegment;
            String str6 = c25755a.f89200i;
            HlsDownloadInfo.INSTANCE.serializing(new File(str2), new HlsDownloadInfo(str3, str4, str5, str6 == null ? "" : str6, num.intValue(), c25755a.f89199h));
        } catch (Exception unused2) {
        }
        return Unit.f64582a;
    }
}
