package com.apple.android.music.playback.queue;

import Gj.A;
import Gj.w;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00052\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector;", "", "<init>", "()V", "StreamType", "Companion", "DetectorInterface", "BaseDetector", "M3u8Detector", "M3uDetector", "PlsDetector", "ShoutcastDetector", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamTypeDetector {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;", "<init>", "()V", "textOnly", "", TtmlNode.TAG_BODY, "andExtraCars", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class BaseDetector implements DetectorInterface {
        public final String textOnly(String body, String andExtraCars) {
            l.g(body, "body");
            l.g(andExtraCars, "andExtraCars");
            StringBuilder sb2 = new StringBuilder();
            int length = body.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = body.charAt(i10);
                if (Character.isLetter(cCharAt) || A.G(andExtraCars, cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "streamTypeFromResponseBody", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", TtmlNode.TAG_BODY, "contentType", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final StreamType streamTypeFromResponseBody(String body, String contentType) {
            l.g(body, "body");
            l.g(contentType, "contentType");
            BaseDetector[] baseDetectorArr = {new M3u8Detector(), new M3uDetector(), new PlsDetector(), new ShoutcastDetector()};
            StreamType type = StreamType.Unknown;
            for (int i10 = 0; i10 < 4; i10++) {
                BaseDetector baseDetector = baseDetectorArr[i10];
                if (baseDetector.canUnderstandStream(body, contentType)) {
                    if (type == StreamType.Unknown) {
                        type = baseDetector.getType();
                    } else {
                        String unused = StreamTypeDetector.TAG;
                        StreamType type2 = baseDetector.getType();
                        Objects.toString(type);
                        Objects.toString(type2);
                    }
                }
            }
            return type;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$DetectorInterface;", "", "canUnderstandStream", "", TtmlNode.TAG_BODY, "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DetectorInterface {
        boolean canUnderstandStream(String body, String contentType);

        StreamType getType();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3u8Detector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", TtmlNode.TAG_BODY, "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class M3u8Detector extends BaseDetector {
        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(String body, String contentType) {
            l.g(body, "body");
            l.g(contentType, "contentType");
            return w.E(textOnly(A.k0(body).toString(), "#"), "#ext", true);
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public StreamType getType() {
            return StreamType.M3U8;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$M3uDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", TtmlNode.TAG_BODY, "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class M3uDetector extends BaseDetector {
        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(String body, String contentType) {
            l.g(body, "body");
            l.g(contentType, "contentType");
            return (A.F(A.k0(contentType).toString(), "audio/x-mpegurl", true) && w.E(textOnly(A.k0(body).toString(), ":/"), "http://", true)) || w.E(textOnly(A.k0(body).toString(), ":/"), "https://", true);
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public StreamType getType() {
            return StreamType.M3U;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$PlsDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", TtmlNode.TAG_BODY, "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlsDetector extends BaseDetector {
        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(String body, String contentType) {
            l.g(body, "body");
            l.g(contentType, "contentType");
            return w.E(textOnly(A.k0(body).toString(), "[]"), "[playlist]", true);
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public StreamType getType() {
            return StreamType.PLS;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$ShoutcastDetector;", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$BaseDetector;", "<init>", "()V", "canUnderstandStream", "", TtmlNode.TAG_BODY, "", "contentType", "getType", "Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ShoutcastDetector extends BaseDetector {
        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public boolean canUnderstandStream(String body, String contentType) {
            l.g(body, "body");
            l.g(contentType, "contentType");
            return A.F(A.k0(contentType).toString(), MimeTypes.BASE_TYPE_AUDIO, true) && !A.F(A.k0(contentType).toString(), "audio/x-mpegurl", true);
        }

        @Override // com.apple.android.music.playback.queue.StreamTypeDetector.DetectorInterface
        public StreamType getType() {
            return StreamType.Shoutcast;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/queue/StreamTypeDetector$StreamType;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "M3U8", "M3U", "PLS", "Shoutcast", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum StreamType {
        Unknown,
        M3U8,
        M3U,
        PLS,
        Shoutcast;

        private static final /* synthetic */ p169hi.a $ENTRIES = C4609h0.e(values());

        public static p169hi.a<StreamType> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }
}
