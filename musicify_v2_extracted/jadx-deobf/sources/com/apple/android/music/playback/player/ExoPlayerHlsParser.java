package com.apple.android.music.playback.player;

import android.net.Uri;
import com.apple.android.music.playback.player.mediasource.AppleHlsPlaylistParser;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.hls.playlist.HlsMasterPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p195J3.C2533x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;", "", "<init>", "()V", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExoPlayerHlsParser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u0002`\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;", "", "<init>", "()V", "getVariantsFromHlsMasterPlaylist", "", "Landroid/net/Uri;", "Lcom/apple/android/music/playback/player/HlsFormat;", "Lcom/apple/android/music/playback/player/HlsMasterPlaylistVariant;", "uri", "masterPlaylist", "", "getPlaylistFromHlsPlaylist", "Lcom/apple/android/music/playback/player/HlsPlaylistData;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final HlsPlaylistData getPlaylistFromHlsPlaylist(Uri uri, String masterPlaylist) throws IOException {
            C19981l.m26525g(uri, "uri");
            C19981l.m26525g(masterPlaylist, "masterPlaylist");
            AppleHlsPlaylistParser appleHlsPlaylistParser = new AppleHlsPlaylistParser(true);
            byte[] bytes = masterPlaylist.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            HlsPlaylist hlsPlaylist = appleHlsPlaylistParser.parse(uri, (InputStream) new ByteArrayInputStream(bytes));
            if (!(hlsPlaylist instanceof HlsMediaPlaylist)) {
                return null;
            }
            List<HlsMediaPlaylist.Segment> list = ((HlsMediaPlaylist) hlsPlaylist).segments;
            if (list.size() <= 0) {
                return null;
            }
            HlsMediaPlaylist.Segment segment = (HlsMediaPlaylist.Segment) C2533x.m4042b(1, list);
            String str = segment.url;
            String string = UriUtil.resolveToUri(uri.toString(), segment.url).toString();
            C19981l.m26524f(string, "toString(...)");
            long j10 = segment.byterangeLength + segment.byterangeOffset;
            String str2 = segment.fullSegmentEncryptionKeyUri;
            String str3 = str2 == null ? "" : str2;
            String str4 = segment.encryptionKeyFormat;
            String str5 = str4 == null ? "" : str4;
            String str6 = segment.encryptionKeyFormatVersion;
            String str7 = str6 == null ? "" : str6;
            HlsMediaPlaylist.Segment segment2 = list.get(0);
            String str8 = segment2.fullSegmentEncryptionKeyUri;
            String str9 = str8 == null ? "" : str8;
            String str10 = segment2.encryptionKeyFormat;
            String str11 = str10 == null ? "" : str10;
            String str12 = segment2.encryptionKeyFormatVersion;
            String str13 = str12 == null ? "" : str12;
            C19981l.m26522d(str);
            return new HlsPlaylistData(str, string, j10, str3, str5, str7, str9, str11, str13);
        }

        public final Map<Uri, HlsFormat> getVariantsFromHlsMasterPlaylist(Uri uri, String masterPlaylist) throws IOException {
            C19981l.m26525g(uri, "uri");
            C19981l.m26525g(masterPlaylist, "masterPlaylist");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AppleHlsPlaylistParser appleHlsPlaylistParser = new AppleHlsPlaylistParser(true);
            byte[] bytes = masterPlaylist.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            HlsPlaylist hlsPlaylist = appleHlsPlaylistParser.parse(uri, (InputStream) new ByteArrayInputStream(bytes));
            if (hlsPlaylist instanceof HlsMasterPlaylist) {
                List<HlsMasterPlaylist.Variant> variants = ((HlsMasterPlaylist) hlsPlaylist).variants;
                C19981l.m26524f(variants, "variants");
                for (HlsMasterPlaylist.Variant variant : variants) {
                    Uri uri2 = variant.url;
                    String str = variant.audioGroupId;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    Format format = variant.format;
                    String str3 = format.codecs;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    linkedHashMap.put(uri2, new HlsFormat(str, str2, format.bitrate, format.sampleRate));
                }
            }
            return linkedHashMap;
        }

        private Companion() {
        }
    }
}
