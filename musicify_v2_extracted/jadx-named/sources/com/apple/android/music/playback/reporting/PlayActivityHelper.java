package com.apple.android.music.playback.reporting;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.player.AudioCodec;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.recorder.PlayActivityEventRecorder;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;
import la.C20236f0;
import lb.C20306a;
import org.json.JSONException;
import org.json.JSONObject;
import p067D1.C0767v;
import p133G3.C1491f;
import p195J3.C2446B;
import p306Oc.C4446c;
import p603dc.C18088c;
import se.C23189c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityHelper {
    private static final int INDENT_SPACES = 2;
    private static final String PAF_FILE = "paflogs.json";
    private static final String PAF_FOLDER = "PAF";
    private static final String TAG = "PlayActivityHelper";
    private static MediaPlayerContext playerContext;
    private final PlayActivityEventRecorder eventRecorder;
    private PlayActivityEventsDataBase eventsDatabase;

    /* JADX INFO: compiled from: MusicApp */
    public enum PafAudioQuality {
        UNKNOWN_QUALITY(0),
        HIGH_EFFICENCY(1),
        HIGH_QUALITY(2),
        LOSSLESS(3),
        HIGH_RESOLUTION_LOSSLESS(4);

        private int index;

        PafAudioQuality(int i10) {
            this.index = i10;
        }
    }

    public PlayActivityHelper(MediaPlayerContext mediaPlayerContext) {
        playerContext = mediaPlayerContext;
        this.eventRecorder = new PlayActivityEventRecorder();
        this.eventsDatabase = new PlayActivityEventsDataBase(mediaPlayerContext);
    }

    private static void add(Map<String, Object> map, String str, String str2, JSONObject jSONObject) {
        if (str2 != null) {
            map.put(str, str2);
            writeKeyValueInJsonObject(jSONObject, str, str2);
        }
    }

    private static void addContainerIds(PlayActivityEvent playActivityEvent, Map<String, Object> map, JSONObject jSONObject) {
        HashMap map2 = new HashMap();
        JSONObject jSONObject2 = jSONObject != null ? new JSONObject() : null;
        int i10 = playActivityEvent.containerType;
        if (i10 != 0) {
            if (i10 == 1) {
                add(map2, "station-id", playActivityEvent.stationId, jSONObject2);
                String str = playActivityEvent.stationHash;
                if (str != null) {
                    if (playActivityEvent.eventType != 2) {
                        add(map2, GetTracksResponseConstants.RESPONSE_KEY_STATION_HASH, str, jSONObject2);
                    }
                    String str2 = playActivityEvent.stationId;
                    if (str2 != null && str2.toLowerCase().contains("st.")) {
                        try {
                            add(map2, "station-personalized-id", Long.valueOf(new Scanner(playActivityEvent.stationId).useDelimiter("\\D+").nextLong()), jSONObject2);
                        } catch (NoSuchElementException unused) {
                        }
                    }
                }
            } else if (i10 == 2) {
                long j10 = playActivityEvent.playlistCloudId;
                if (j10 != 0) {
                    add(map2, "cloud-playlist-id", Long.valueOf(j10), jSONObject2);
                }
                String str3 = playActivityEvent.playlistGlobalId;
                if (str3 != null && !str3.isEmpty()) {
                    add(map2, "global-playlist-id", playActivityEvent.playlistGlobalId, jSONObject2);
                }
                if (!TextUtils.isEmpty(playActivityEvent.playlistVersionHash)) {
                    add(map2, "playlist-version-hash", playActivityEvent.playlistVersionHash, jSONObject2);
                }
            } else if (i10 == 3) {
                long j11 = playActivityEvent.containerAdamId;
                if (j11 != 0) {
                    add(map2, "album-adam-id", Long.valueOf(j11), jSONObject2);
                }
                String str4 = playActivityEvent.containerCloudAlbumId;
                if (str4 != null) {
                    add(map2, "cloud-album-id", str4, jSONObject2);
                }
            } else if (i10 == 4) {
                add(map2, "artist-adam-id", Long.valueOf(playActivityEvent.containerAdamId), jSONObject2);
            } else if (i10 == 5) {
                add(map2, "season-id", Long.valueOf(playActivityEvent.containerAdamId), jSONObject2);
            }
            if (playActivityEvent.containerType != 0) {
                map.put("container-ids", map2);
                if (jSONObject != null) {
                    try {
                        jSONObject.put("container-ids", jSONObject2);
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
    }

    private static void addIds(PlayActivityEvent playActivityEvent, Map<String, Object> map, JSONObject jSONObject) {
        String str;
        HashMap map2 = new HashMap();
        long j10 = playActivityEvent.itemSubscriptionId;
        Long lValueOf = Long.valueOf(j10);
        long j11 = playActivityEvent.itemCloudId;
        Long lValueOf2 = Long.valueOf(j11);
        JSONObject jSONObject2 = jSONObject != null ? new JSONObject() : null;
        if (playActivityEvent.containerType == 1) {
            add(map2, "radio-adam-id", lValueOf, jSONObject2);
        } else {
            int i10 = playActivityEvent.itemType;
            if (i10 == 8) {
                add(map2, "auc-adam-id", lValueOf, jSONObject2);
            } else {
                if (i10 == 11) {
                    add(map2, "show-adam-id", lValueOf, jSONObject2);
                }
                long j12 = playActivityEvent.itemPurchaseId;
                if (j12 != 0) {
                    add(map2, "purchased-adam-id", Long.valueOf(j12), jSONObject2);
                }
                if (j10 != 0) {
                    add(map2, "subscription-adam-id", lValueOf, jSONObject2);
                }
                if (j11 != 0) {
                    add(map2, "cloud-id", lValueOf2, jSONObject2);
                }
            }
        }
        if (playActivityEvent.eventType == 2 && (str = playActivityEvent.itemLyricsId) != null) {
            add(map2, "lyric-id", str, jSONObject2);
        }
        long j13 = playActivityEvent.reportingAdamId;
        if (j13 != 0 && playActivityEvent.containerType != 1) {
            add(map2, "reporting-adam-id", Long.valueOf(j13), jSONObject2);
        }
        if (map2.isEmpty()) {
            return;
        }
        map.put("ids", map2);
        if (jSONObject != null) {
            try {
                jSONObject.put("ids", jSONObject2);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    public static void completePAFLog() {
        MediaPlayerContext mediaPlayerContext;
        if (!C4446c.m6770h().m26787m() || (mediaPlayerContext = playerContext) == null) {
            return;
        }
        File file = new File(C2446B.m3847a(C1491f.m2562c(mediaPlayerContext.getApplicationContext().getFilesDir().getAbsolutePath()), File.separator, PAF_FOLDER));
        file.mkdirs();
        File file2 = new File(file, PAF_FILE);
        File file3 = new File(file, "completedpaflogs.json");
        try {
            Scanner scanner = new Scanner(file2);
            FileOutputStream fileOutputStream = new FileOutputStream(file3, true);
            PrintWriter printWriter = new PrintWriter(fileOutputStream);
            while (scanner.hasNextLine()) {
                String strNextLine = scanner.nextLine();
                if (!scanner.hasNextLine()) {
                    strNextLine = strNextLine.substring(0, strNextLine.length() - 1);
                }
                printWriter.append((CharSequence) strNextLine).append((CharSequence) "\r\n");
                printWriter.flush();
            }
            printWriter.append((CharSequence) "]\r}");
            printWriter.flush();
            printWriter.close();
            fileOutputStream.close();
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
            e10.getMessage();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private Map<String, Object> createEventPayload(List<PlayActivityEvent> list, String str) {
        HashMap map;
        HashMap map2;
        ArrayList arrayList;
        StringBuilder sb2;
        HashMap map3;
        JSONObject jSONObject;
        String str2;
        String str3;
        String str4;
        StringBuilder sb3;
        boolean z10;
        int i10;
        int i11;
        String str5 = "timed-metadata";
        String str6 = GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO;
        String str7 = "reco-data";
        HashMap map4 = new HashMap();
        ArrayList arrayList2 = new ArrayList(list.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb4 = new StringBuilder();
        boolean zIsPAFWriteToFileEnabled = MediaPlaybackPreferences.getInstance().isPAFWriteToFileEnabled();
        try {
            C4446c.m6770h();
            String strM26775j = C20306a.m26775j();
            C4446c.m6770h().m26776a();
            Iterator<PlayActivityEvent> it = list.iterator();
            JSONObject jSONObject2 = null;
            try {
                while (true) {
                    Iterator<PlayActivityEvent> it2 = it;
                    map2 = map4;
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        StringBuilder sb5 = sb4;
                        PlayActivityEvent next = it2.next();
                        if (zIsPAFWriteToFileEnabled) {
                            jSONObject = new JSONObject();
                            jSONObject.put("reportUrl", str);
                            jSONObject.put("httpRequestTime", jCurrentTimeMillis);
                        } else {
                            jSONObject = jSONObject2;
                        }
                        HashMap map5 = new HashMap();
                        long j10 = jCurrentTimeMillis;
                        add(map5, "event-type", Integer.valueOf(next.eventType), jSONObject);
                        addIds(next, map5, jSONObject);
                        addContainerIds(next, map5, jSONObject);
                        if (next.eventType == 1) {
                            add(map5, "event-reason-hint-type", Integer.valueOf(next.eventReasonHintType), jSONObject);
                        }
                        add(map5, "container-type", Integer.valueOf(next.containerType), jSONObject);
                        add(map5, "device-name", getDeviceName(), jSONObject);
                        long j11 = next.itemDuration;
                        if (j11 > 0 || next.eventType == 2) {
                            add(map5, "media-duration-in-milliseconds", Long.valueOf(j11), jSONObject);
                        }
                        if (next.eventType != 1) {
                            add(map5, "end-position-in-milliseconds", Long.valueOf(next.itemEndPosition), jSONObject);
                        }
                        int i12 = next.eventType;
                        if (i12 != 1 && i12 != 2) {
                            add(map5, "end-reason-type", Integer.valueOf(next.eventEndReasonType), jSONObject);
                        }
                        add(map5, "feature-name", next.featureName, jSONObject);
                        add(map5, "media-type", Integer.valueOf(next.itemMediaType), jSONObject);
                        add(map5, "milliseconds-since-play", Long.valueOf(j10 - next.timestamp), jSONObject);
                        add(map5, "offline", Boolean.valueOf(next.offline), jSONObject);
                        add((Map<String, Object>) map5, "source-type", (Integer) 0, jSONObject);
                        add(map5, "start-position-in-milliseconds", Long.valueOf(next.itemStartPosition), jSONObject);
                        add(map5, "type", Integer.valueOf(next.itemType), jSONObject);
                        add(map5, "utc-offset-in-seconds", Integer.valueOf(next.itemType != 9 ? next.timeZoneOffset : 0), jSONObject);
                        add(map5, "sb-enabled", Boolean.valueOf(next.subscriptionEnabled), jSONObject);
                        add(map5, "persistent-id", String.valueOf(next.persistentId), jSONObject);
                        String str8 = next.recommendationId;
                        if (str8 != null) {
                            map5.put(str7, str8.getBytes());
                            writeKeyValueInJsonObject(jSONObject, str7, next.recommendationId.getBytes());
                        }
                        Map<?, ?> map6 = next.trackInfo;
                        if (map6 == null || !((i11 = next.eventType) == 1 || i11 == 0)) {
                            str2 = str7;
                        } else {
                            map5.put(str6, map6);
                            JSONObject jSONObject3 = new JSONObject();
                            for (Map.Entry<?, ?> entry : next.trackInfo.entrySet()) {
                                writeKeyValueInJsonObject(jSONObject3, entry.getKey().toString(), entry.getValue());
                                str7 = str7;
                            }
                            str2 = str7;
                            writeKeyValueInJsonObject(jSONObject, str6, jSONObject3);
                        }
                        byte[] bArr = next.timedMetadata;
                        if (bArr != null) {
                            map5.put(str5, bArr);
                            writeKeyValueInJsonObject(jSONObject, str5, C23189c.m29488a(next.timedMetadata));
                        }
                        if (strM26775j != null) {
                            StringBuilder sb6 = new StringBuilder();
                            if (C4446c.m6770h().m26787m()) {
                                String[] strArrSplit = strM26775j.split(" ");
                                if (strArrSplit.length > 0) {
                                    int length = strArrSplit.length;
                                    int i13 = 0;
                                    while (i13 < length) {
                                        String str9 = str5;
                                        String strReplace = strArrSplit[i13];
                                        String str10 = str6;
                                        if (!strReplace.startsWith("model/")) {
                                            if (strReplace.startsWith("Android/")) {
                                                strReplace = strReplace.replace("Android/", "AAOS/");
                                            }
                                            if (sb6.length() > 0) {
                                                sb6.append(" ");
                                            }
                                            sb6.append(strReplace);
                                        }
                                        i13++;
                                        str5 = str9;
                                        str6 = str10;
                                    }
                                }
                                str3 = str5;
                                str4 = str6;
                            } else {
                                str3 = str5;
                                str4 = str6;
                                sb6.append(strM26775j);
                            }
                            add(map5, "build-version", sb6.toString(), jSONObject);
                        } else {
                            str3 = str5;
                            str4 = str6;
                        }
                        add(map5, "private-enabled", Boolean.valueOf(next.privateEnabled), jSONObject);
                        add(map5, "store-front", next.storeFrontId, jSONObject);
                        String str11 = next.clientAppPackageName;
                        if (str11 != null && !AppPermissionsTypeAdapter.VOICE_SEARCH_APP.equals(str11)) {
                            add(map5, "bundle-id", next.clientAppPackageName, jSONObject);
                            add(map5, "bundle-version", next.clientAppVersion, jSONObject);
                        }
                        add(map5, "internal-build", Boolean.FALSE, jSONObject);
                        String str12 = next.debugInformation;
                        if (str12 != null && !str12.isEmpty()) {
                            add(map5, "debug", str12, jSONObject);
                        }
                        if (next.eventType == 2) {
                            add(map5, "display-type", Long.valueOf(next.displayType), jSONObject);
                            add(map5, "lyric-language", next.lyricsLanguage, jSONObject);
                            add(map5, "user-preference-lyrics-syllable", Integer.valueOf(next.userPreferenceLyricsSyllable), jSONObject);
                            add(map5, "display-translation", Boolean.valueOf(next.displayTranslation), jSONObject);
                            add(map5, "display-transliteration", Boolean.valueOf(next.displayTransliteration), jSONObject);
                        }
                        JSONObject jSONObject4 = new JSONObject();
                        Map<String, Integer> map7 = next.playMode;
                        if (map7 == null || map7.isEmpty() || next.eventType == 2 || next.itemType == 9) {
                            writeKeyValueInJsonObject(jSONObject4, "shuffle-play-mode", 0);
                            writeKeyValueInJsonObject(jSONObject4, "repeat-play-mode", 0);
                            writeKeyValueInJsonObject(jSONObject4, "auto-play-mode", 0);
                            next.playMode.put("shuffle-play-mode", 0);
                            next.playMode.put("repeat-play-mode", 0);
                            next.playMode.put("auto-play-mode", 0);
                        } else {
                            writeKeyValueInJsonObject(jSONObject4, "shuffle-play-mode", next.playMode.get("shuffle-play-mode"));
                            writeKeyValueInJsonObject(jSONObject4, "repeat-play-mode", next.playMode.get("repeat-play-mode"));
                            writeKeyValueInJsonObject(jSONObject4, "auto-play-mode", next.playMode.get("auto-play-mode"));
                        }
                        map5.put("play-mode", next.playMode);
                        writeKeyValueInJsonObject(jSONObject, "play-mode", jSONObject4);
                        if (playerContext.isHlsStreamingEnabled() && (i10 = next.itemType) != 9 && i10 != 8 && i10 != 10 && i10 != 11) {
                            if (isOasisTrack(next) && next.eventType == 0) {
                                map5.put("audio-quality-provided", next.audioQualityProvided);
                                JSONObject jSONObject5 = new JSONObject();
                                for (Map.Entry<String, Object> entry2 : next.audioQualityProvided.entrySet()) {
                                    writeKeyValueInJsonObject(jSONObject5, entry2.getKey().toString(), entry2.getValue());
                                }
                                writeKeyValueInJsonObject(jSONObject, "audio-quality-provided", jSONObject5);
                                add(map5, "user-preference-audio-quality", Integer.valueOf(pafAudioQualityFromSettingsAudioQuality(next.audioVariantIndex).index), jSONObject);
                                add(map5, "user-preference-playback-format", Integer.valueOf(DolbyAtmosState.ALWAYS_ON == playerContext.getDolbyAtmosState() ? 2 : 1), jSONObject);
                                map5.put("audio-quality-targeted", next.audioQualityTargeted);
                                JSONObject jSONObject6 = new JSONObject();
                                for (Map.Entry<String, Object> entry3 : next.audioQualityTargeted.entrySet()) {
                                    writeKeyValueInJsonObject(jSONObject6, entry3.getKey().toString(), entry3.getValue());
                                }
                                writeKeyValueInJsonObject(jSONObject, "audio-quality-targeted", jSONObject6);
                            }
                        }
                        if (next.eventType == 0) {
                            add(map5, "attenuation-available", Integer.valueOf(next.attenuationAvailable), jSONObject);
                            add(map5, "vocal-attenuation-duration-in-milliseconds", Integer.valueOf(next.vocalAttenuationDurationMs), jSONObject);
                        }
                        if (next.eventType == 0 && (z10 = next.isCollaborative)) {
                            add(map5, "is-collaborative", Boolean.valueOf(z10), jSONObject);
                        }
                        arrayList2.add(map5);
                        if (zIsPAFWriteToFileEnabled) {
                            writeKeyValueInJsonObject(jSONObject, "X-Guid", C20236f0.m26744z().m6894a().m16345a());
                            writeKeyValueInJsonObject(jSONObject, AppleHeaderName.XDsid, getDsid());
                            writeKeyValueInJsonObject(jSONObject, AppleHeaderName.UserAgent, strM26775j);
                            sb3 = sb5;
                            sb3.append(jSONObject.toString(2).concat(",\r\n"));
                        } else {
                            sb3 = sb5;
                        }
                        sb4 = sb3;
                        arrayList2 = arrayList2;
                        jSONObject2 = jSONObject;
                        it = it2;
                        map4 = map2;
                        jCurrentTimeMillis = j10;
                        str5 = str3;
                        str7 = str2;
                        str6 = str4;
                    } catch (JSONException e10) {
                        e = e10;
                        map = map2;
                    }
                    e = e10;
                    map = map2;
                    e.printStackTrace();
                    return map;
                }
                map.put("override-headers", map3);
                map.put(RadioStation.Relationship.EVENTS, arrayList);
                if (zIsPAFWriteToFileEnabled) {
                    writePAFLog(sb2.toString().replaceAll("\\\\", "").replaceAll("^(?=\\S)", "  "));
                    return map;
                }
            } catch (JSONException e11) {
                e = e11;
                e.printStackTrace();
            }
            arrayList = arrayList2;
            sb2 = sb4;
            map3 = new HashMap();
            add(map3, "X-Guid", C20236f0.m26744z().m6894a().m16345a(), (JSONObject) null);
            add(map3, AppleHeaderName.XDsid, getDsid(), (JSONObject) null);
            if (strM26775j != null) {
                add(map3, AppleHeaderName.UserAgent, strM26775j, (JSONObject) null);
            }
            map = map2;
        } catch (JSONException e12) {
            e = e12;
            map = map4;
        }
        return map;
    }

    public static void deletePAFLog() {
        if (playerContext != null) {
            File file = new File(C2446B.m3847a(C1491f.m2562c(C4446c.m6770h().m26787m() ? playerContext.getApplicationContext().getFilesDir().getAbsolutePath() : playerContext.getApplicationContext().getExternalFilesDir(null).getAbsolutePath()), File.separator, PAF_FOLDER));
            file.mkdirs();
            File file2 = new File(file, PAF_FILE);
            File file3 = new File(file, "completedpaflogs.json");
            file2.delete();
            file3.delete();
        }
    }

    private String getDeviceName() {
        return C4446c.m6770h().m26787m() ? "AAOS" : C4446c.m6770h().m26779d();
    }

    private static String getDsid() {
        return String.valueOf(Long.valueOf(C0767v.m1394e().m26791a().dsid()));
    }

    private boolean isOasisTrack(PlayActivityEvent playActivityEvent) {
        Object obj;
        String lowerCase = ((!playActivityEvent.audioQualityProvided.containsKey("codec") || (obj = playActivityEvent.audioQualityProvided.get("codec")) == null) ? "" : obj.toString()).toLowerCase();
        return lowerCase.contains(AudioCodec.AUDIO_CODEC_ALAC) || lowerCase.contains(AudioCodec.AUDIO_CODEC_AC3) || lowerCase.contains(AudioCodec.AUDIO_CODEC_EAC3) || lowerCase.contains(AudioCodec.AUDIO_CODEC_EAC3_JOC);
    }

    private static PafAudioQuality pafAudioQualityFromSettingsAudioQuality(int i10) {
        if (i10 == 0) {
            return PafAudioQuality.HIGH_EFFICENCY;
        }
        if (i10 == 1) {
            return PafAudioQuality.HIGH_QUALITY;
        }
        if (i10 == 2) {
            return PafAudioQuality.LOSSLESS;
        }
        if (i10 == 3) {
            return PafAudioQuality.HIGH_RESOLUTION_LOSSLESS;
        }
        if (i10 != 4 && i10 != 5) {
            return PafAudioQuality.UNKNOWN_QUALITY;
        }
        AudioQuality audioQualitySetting = playerContext.getAudioQualitySetting();
        if (audioQualitySetting == AudioQuality.HIGH_RES_LOSSLESS) {
            return PafAudioQuality.HIGH_RESOLUTION_LOSSLESS;
        }
        if (audioQualitySetting == AudioQuality.HIGH_QUALITY) {
            return PafAudioQuality.HIGH_QUALITY;
        }
        return audioQualitySetting == AudioQuality.HIGH_EFFICIENCY ? PafAudioQuality.HIGH_EFFICENCY : PafAudioQuality.LOSSLESS;
    }

    private void recreateEventsDatabase() {
        try {
            playerContext.getApplicationContext().deleteDatabase(this.eventsDatabase.getDatabaseName());
            this.eventsDatabase = new PlayActivityEventsDataBase(playerContext);
        } catch (Exception e10) {
            C18088c.m24076c(new PlayActivityException(e10));
        }
    }

    private static void writeKeyValueInJsonObject(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    private static void writePAFLog(String str) {
        C4446c.m6770h().m26787m();
        File file = new File(C2446B.m3847a(C1491f.m2562c((C4446c.m6770h().m26787m() ? playerContext.getApplicationContext().getFilesDir() : playerContext.getApplicationContext().getExternalFilesDir(null)).getAbsolutePath()), File.separator, PAF_FOLDER));
        file.mkdirs();
        File file2 = new File(file, PAF_FILE);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2, true);
            PrintWriter printWriter = new PrintWriter((OutputStream) fileOutputStream, true);
            if (file2.length() == 0) {
                printWriter.append((CharSequence) "{\r  \"data\": [\r");
                printWriter.flush();
            }
            printWriter.append((CharSequence) str);
            printWriter.flush();
            printWriter.close();
            fileOutputStream.close();
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
            e10.getMessage();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public long getPostFrequency() {
        return this.eventRecorder.getPostFrequency();
    }

    public void recordEvent(PlayActivityEvent playActivityEvent) {
        if (playActivityEvent == null) {
            return;
        }
        try {
            new StringBuilder("Recording play activity event: ").append(playActivityEvent);
            this.eventsDatabase.recordEvent(playActivityEvent);
        } catch (SQLiteDatabaseCorruptException e10) {
            e10.toString();
            C18088c.m24076c(new PlayActivityException(e10));
            recreateEventsDatabase();
        } catch (Exception e11) {
            e11.toString();
            C18088c.m24076c(new PlayActivityException(e11));
        }
    }

    public void release() {
        this.eventsDatabase.close();
    }

    public void sendEvents() {
        List<PlayActivityEvent> unreportedEvents = this.eventsDatabase.getUnreportedEvents();
        if (unreportedEvents == null || unreportedEvents.isEmpty()) {
            return;
        }
        String.format("Sending %d play activity events", Integer.valueOf(unreportedEvents.size()));
        if (this.eventRecorder.sendEventData(createEventPayload(unreportedEvents, this.eventRecorder.getFeedRequestPostUrl()))) {
            try {
                this.eventsDatabase.deleteAllEvents();
            } catch (Exception unused) {
            }
        }
    }

    public boolean shouldSendEventsNow(PlayActivityEvent playActivityEvent) {
        int i10 = playActivityEvent.eventType;
        if (i10 == 1) {
            return playActivityEvent.eventReasonHintType == 1 || this.eventRecorder.shouldPostAllPlayStartEvents();
        }
        if (i10 != 0) {
            return i10 == 2;
        }
        int i11 = playActivityEvent.eventEndReasonType;
        return i11 == 3 || i11 == 7;
    }

    private static void add(Map<String, Object> map, String str, Integer num, JSONObject jSONObject) {
        if (num != null) {
            map.put(str, num);
            writeKeyValueInJsonObject(jSONObject, str, num);
        }
    }

    private static void add(Map<String, Object> map, String str, Long l, JSONObject jSONObject) {
        if (l != null) {
            map.put(str, l);
            writeKeyValueInJsonObject(jSONObject, str, l);
        }
    }

    private static void add(Map<String, Object> map, String str, Boolean bool, JSONObject jSONObject) {
        if (bool != null) {
            map.put(str, bool);
            writeKeyValueInJsonObject(jSONObject, str, bool);
        }
    }
}
