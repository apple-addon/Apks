package com.apple.android.music.playback.foothill.sinfs;

import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\bJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bJ*\u0010\u0012\u001a\u00020\u00132\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\t0\tj\u0002`\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u0006\u001a6\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\t0\u0007j\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsData;", "", TtmlNode.TAG_METADATA, "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "<init>", "(Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;)V", "sinfsData", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getMiniSinfsVersion", "", "getMiniSinfsSize", "getMiniSinfsByAdamId", "adamId", "getMiniSinfsByAdamIdAndFlavor", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "addMiniSinfsResponseData", "", "data", "Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsResponseData;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MiniSinfsData {
    private final MiniSinfsMetadata metadata;
    private final HashMap<String, Map<String, String>> sinfsData;

    public MiniSinfsData(MiniSinfsMetadata metadata) {
        C19981l.m26525g(metadata, "metadata");
        this.metadata = metadata;
        this.sinfsData = new HashMap<>();
    }

    public final void addMiniSinfsResponseData(Map<String, ? extends Map<String, String>> data) {
        C19981l.m26525g(data, "data");
        for (Map.Entry<String, ? extends Map<String, String>> entry : data.entrySet()) {
            this.sinfsData.put(entry.getKey(), entry.getValue());
        }
    }

    public final Map<String, String> getMiniSinfsByAdamId(String adamId) {
        C19981l.m26525g(adamId, "adamId");
        return this.sinfsData.get(adamId);
    }

    public final String getMiniSinfsByAdamIdAndFlavor(String adamId, String flavor) {
        C19981l.m26525g(adamId, "adamId");
        C19981l.m26525g(flavor, "flavor");
        Map<String, String> map = this.sinfsData.get(adamId);
        if (map != null) {
            return map.get(flavor);
        }
        return null;
    }

    public final int getMiniSinfsSize() {
        return this.metadata.getSize();
    }

    public final int getMiniSinfsVersion() {
        return this.metadata.getVersion();
    }
}
