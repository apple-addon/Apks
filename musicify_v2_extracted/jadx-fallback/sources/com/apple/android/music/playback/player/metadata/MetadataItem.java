package com.apple.android.music.playback.player.metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface MetadataItem {
    public static final java.lang.String ID_TYPE_ID3_ALBUM_TITLE = "TALB";
    public static final java.lang.String ID_TYPE_ID3_ARTIST_NAME = "TPE1";
    public static final java.lang.String ID_TYPE_ID3_COMPOSER_NAME = "TCOM";
    public static final java.lang.String ID_TYPE_ID3_PRIVATE = "PRIV";
    public static final java.lang.String ID_TYPE_ID3_RELEASE_DATE = "TDAT";
    public static final java.lang.String ID_TYPE_ID3_TITLE = "TIT2";
    public static final java.lang.String ID_TYPE_ID3_USER_TEXT = "TXXX";
    public static final java.lang.String ID_TYPE_ID3_USER_URL = "WXXX";

    java.lang.String getId();

    java.lang.String getInfo();

    byte[] rawValue();

    java.lang.Number valueAsNumber();

    java.lang.String valueAsString();
}
