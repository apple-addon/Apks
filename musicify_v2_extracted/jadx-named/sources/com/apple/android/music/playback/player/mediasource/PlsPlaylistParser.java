package com.apple.android.music.playback.player.mediasource;

import android.net.Uri;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlsPlaylistParser implements ParsingLoadable.Parser {
    private static final String TAG = "PlsPlaylistParser";

    @Override // com.google.android.exoplayer2.upstream.ParsingLoadable.Parser
    public Object parse(Uri uri, InputStream inputStream) {
        PlsPlaylist plsPlaylist = new PlsPlaylist();
        try {
            IniParser iniParser = new IniParser(inputStream);
            for (String str : iniParser.getSectionKeys(Relationship.PLAYLIST_RELATIONSHIP_KEY)) {
                if (str.trim().toLowerCase().startsWith("file")) {
                    plsPlaylist.addStreamUrl(iniParser.getSectionKeyValue(Relationship.PLAYLIST_RELATIONSHIP_KEY, str));
                }
            }
        } catch (Exception unused) {
        }
        return plsPlaylist;
    }
}
