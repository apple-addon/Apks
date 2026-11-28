package com.apple.android.music.figarometrics.events;

import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.queue.LookupType;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ClickEvent extends Event {

    /* JADX INFO: compiled from: MusicApp */
    public enum ClickActionDetail {
        ADD_TO_LIBRARY("addToLibrary"),
        ADD_TO_PLAYLIST("addToPlaylist"),
        REMOVE_FROM_LIBRARY("removeFromLibrary"),
        LOVE("love"),
        DISLIKE("dislike"),
        SHUFFLE("shuffle"),
        BACK("back"),
        DELETE("delete"),
        DIALOG("dialog"),
        DOWNLOAD("download"),
        SEE_ALL("seeAll"),
        PLAY_NEXT("playNext"),
        PLAY_LATER("playLater"),
        SHOW_LYRICS("showLyrics"),
        SELECT_TAB("selectTab"),
        TRACK_SELECTION("trackSelection"),
        OPEN("open"),
        PAUSE("pause"),
        SHARE("share"),
        STOP("stop");

        final String detail;

        ClickActionDetail(String str) {
            this.detail = str;
        }

        public HashMap<String, Object> getActionDetail() {
            HashMap<String, Object> map = new HashMap<>();
            map.put("action", this.detail);
            return map;
        }

        public String getDetailName() {
            return this.detail;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum ClickActionType {
        NAVIGATE("navigate"),
        PLAY(LookupType.PLAYBACK),
        SELECT("select"),
        DESELECT("deselect"),
        DISMISS("dismiss"),
        ACTIVATE("activate"),
        DEACTIVATE("deactivate"),
        SEEK("seek"),
        SHARE("share"),
        SUBMIT("submit"),
        CANCEL("cancel"),
        DELETE("delete"),
        ADD("add"),
        REMOVE_DOWNLOAD_OR_FROM_LIBRARY("removeDownloadOrFromLibrary"),
        DOWNLOAD("download"),
        BUY(OfferKt.BUY_OFFER),
        PAUSE("pause"),
        SKIP("skip"),
        BACK("back"),
        FAVORITE("favorite"),
        UNFAVORITE("unfavorite"),
        SLEEPTIMER("sleepTimer"),
        TOGGLE("toggle"),
        ADJUST("adjust"),
        CREDITS(Relationship.CREDITS_RELATIONSHIP_KEY),
        REPORTCONCERNS("reportConcern"),
        PREVIEW("preview"),
        UNDO("undo"),
        REDO("redo"),
        ADD_SONG("addSong"),
        EDIT_COVER("editCover"),
        SHOW_ON_PROFILE("showOnProfile"),
        REPORT("report"),
        REORDER("reorder"),
        REFRESH("refresh"),
        PIN("pin"),
        UNPIN("unpin"),
        EDIT_PINS("edit"),
        ACTION_SHEET("actionSheet"),
        PLAY_NEXT("playNext"),
        PLAY_AFTER("playAfter"),
        SEARCH("search"),
        CLOSE("close");

        final String actionName;

        ClickActionType(String str) {
            this.actionName = str;
        }

        public String getActionName() {
            return this.actionName;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum ClickDialogId {
        DOWNLOAD_PINS("DownloadPins"),
        PINNED_CONTENT("PinnedContent");

        final String dialogId;

        ClickDialogId(String str) {
            this.dialogId = str;
        }

        public String getId() {
            return this.dialogId;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum ClickDialogType {
        OK("Ok"),
        OK_CANCEL("OkCancel");

        final String dialogType;

        ClickDialogType(String str) {
            this.dialogType = str;
        }

        public String getDialogType() {
            return this.dialogType;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum ClickTargetType {
        billboard("billboard"),
        brick("brick"),
        button(EnumC13331b.ACTION_CONTEXT_BUTTON),
        card("card"),
        circle("circle"),
        controlBar("controlBar"),
        flowCard("flowCard"),
        link(OfferKt.LINK_OFFER),
        shelf("Shelf"),
        shelfItem("ShelfItem"),
        lockup(LookupType.LOCKUP),
        preview("preview"),
        productCard("productCard"),
        selectOption("selectOption"),
        section("section"),
        slider("slider"),
        Switch("switch"),
        tab("tab"),
        tabItem("tabItem"),
        titleBar("titleBar"),
        headerItem("HeaderItem"),
        GridItemButton("GridItemButton"),
        gridItem("GridItem"),
        listItem("listItem"),
        menuItem("menuItem"),
        video(MimeTypes.BASE_TYPE_VIDEO),
        banner("banner"),
        socialOnBoardingFriendsFinder("SocialOnboardingFriendsFinder"),
        lyricLine("lyricLine"),
        app("app"),
        filter("filter"),
        ContentlistItem("ContentListItem"),
        playlist(Relationship.PLAYLIST_RELATIONSHIP_KEY),
        platter("platter"),
        posterItem("PosterItem"),
        powerSwooshItem("PowerSwooshItem"),
        bubbleTip("bubbleTip"),
        textBox("textBox"),
        suggestion("suggestion"),
        playlistDetail("PlaylistDetail"),
        pin("pin"),
        category("Category"),
        searchBar("searchBar"),
        searchResultItem("SearchResultItem"),
        toggle("toggle"),
        albumDetail("AlbumDetail");

        private final String targetType;

        ClickTargetType(String str) {
            this.targetType = str;
        }

        public String getTargetName() {
            return this.targetType;
        }
    }

    public ClickEvent(InterfaceC3945q interfaceC3945q, ClickActionType clickActionType, ClickTargetType clickTargetType, String str, String str2, List<Map<String, Object>> list, Map<String, Object> map) {
        C3932d metricImpressionLogger;
        super(Event.EventType.click, interfaceC3945q);
        this.eventData.put("actionType", clickActionType.getActionName());
        this.eventData.put("targetType", clickTargetType.getTargetName());
        if (str != null) {
            this.eventData.put("targetId", str);
        }
        if (str2 != null) {
            this.eventData.put(SearchEvent.SEARCH_URL, str2);
        }
        if (interfaceC3945q != null && interfaceC3945q.isMetricImpressionEnabled() && (metricImpressionLogger = interfaceC3945q.getMetricImpressionLogger()) != null) {
            ArrayList arrayListMo6033f = metricImpressionLogger.mo6033f();
            if (!arrayListMo6033f.isEmpty()) {
                this.eventData.put("impressions", arrayListMo6033f);
            }
        }
        if (list != null) {
            this.eventData.put("location", list.toArray());
        }
        if (map != null) {
            this.eventData.put("actionDetails", map);
        }
    }

    @Override // com.apple.android.music.figarometrics.events.Event
    public int getEventVersion() {
        return 5;
    }

    public ClickEvent(InterfaceC3945q interfaceC3945q, ClickActionType clickActionType, ClickTargetType clickTargetType, String str, String str2, List<Map<String, Object>> list, Map<String, Object> map, String str3) {
        this(interfaceC3945q, clickActionType, clickTargetType, str, str2, list, map);
        if (str3 != null) {
            this.eventData.put("actionContext", str3);
        }
    }
}
