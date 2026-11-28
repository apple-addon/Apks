.class Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase$EventEntry;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/provider/BaseColumns;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "EventEntry"
.end annotation


# static fields
.field private static final COLUMN_ATTENUATION_AVAILABLE:Ljava/lang/String; = "attenuationAvailable"

.field private static final COLUMN_AUDIO_QUALITY_PROVIDED:Ljava/lang/String; = "audioQualityProvided"

.field private static final COLUMN_AUDIO_QUALITY_TARGETED:Ljava/lang/String; = "audioQualityTargeted"

.field private static final COLUMN_AUDIO_VARIANT_INDEX:Ljava/lang/String; = "audioVariantIndex"

.field private static final COLUMN_CLIENT_APP_PACAKGE_NAME:Ljava/lang/String; = "clientAppPackageName"

.field private static final COLUMN_CLIENT_APP_VERSION:Ljava/lang/String; = "clientAppVersion"

.field private static final COLUMN_CONTAINER_ADAM_ID:Ljava/lang/String; = "containerAdamId"

.field private static final COLUMN_CONTAINER_CLOUD_ALBUM_ID:Ljava/lang/String; = "containerCloudAlbumId"

.field private static final COLUMN_CONTAINER_TYPE:Ljava/lang/String; = "containerType"

.field private static final COLUMN_DEBUG:Ljava/lang/String; = "debug"

.field private static final COLUMN_DISPLAY_TYPE:Ljava/lang/String; = "displayType"

.field private static final COLUMN_EVENT_END_REASON_TYPE:Ljava/lang/String; = "eventEndReasonType"

.field private static final COLUMN_EVENT_REASON_HINT_TYPE:Ljava/lang/String; = "eventReasonHintType"

.field private static final COLUMN_EVENT_TYPE:Ljava/lang/String; = "eventType"

.field private static final COLUMN_FEATURENAME:Ljava/lang/String; = "featureName"

.field private static final COLUMN_IS_COLLABORATIVE:Ljava/lang/String; = "isCollaborative"

.field private static final COLUMN_IS_TRANSLATION_DISPLAYED:Ljava/lang/String; = "displayTranslation"

.field private static final COLUMN_IS_TRANSLITERATION_DISPLAYED:Ljava/lang/String; = "displayTransliteration"

.field private static final COLUMN_ITEM_CLOUD_ID:Ljava/lang/String; = "itemCloudId"

.field private static final COLUMN_ITEM_DURATION:Ljava/lang/String; = "itemDuration"

.field private static final COLUMN_ITEM_END_POSITION:Ljava/lang/String; = "itemEndPosition"

.field private static final COLUMN_ITEM_LYRICS_ID:Ljava/lang/String; = "itemLyricsId"

.field private static final COLUMN_ITEM_MEDIA_TYPE:Ljava/lang/String; = "itemMediaType"

.field private static final COLUMN_ITEM_PURCHASE_ID:Ljava/lang/String; = "itemPurchaseId"

.field private static final COLUMN_ITEM_START_POSITION:Ljava/lang/String; = "itemStartPosition"

.field private static final COLUMN_ITEM_SUBSCRIPTION_ID:Ljava/lang/String; = "itemSubscriptionId"

.field private static final COLUMN_ITEM_TYPE:Ljava/lang/String; = "itemType"

.field private static final COLUMN_LYRICS_LANGUAGE:Ljava/lang/String; = "lyricsLanguage"

.field private static final COLUMN_OFFLINE:Ljava/lang/String; = "offline"

.field private static final COLUMN_PERSISTENT_ID:Ljava/lang/String; = "persistentId"

.field private static final COLUMN_PLAYLIST_CLOUD_ID:Ljava/lang/String; = "playlistCloudId"

.field private static final COLUMN_PLAYLIST_CLOUD_LIBRARY_UNIVERSAL_ID:Ljava/lang/String; = "universalLibraryId"

.field private static final COLUMN_PLAYLIST_GLOBAL_ID:Ljava/lang/String; = "playlistGlobalId"

.field private static final COLUMN_PLAYLIST_VERSION_HASH:Ljava/lang/String; = "playlistVersionHash"

.field private static final COLUMN_PLAY_MODE:Ljava/lang/String; = "playMode"

.field private static final COLUMN_PRIVATE_ENABLED:Ljava/lang/String; = "privateEnabled"

.field private static final COLUMN_RECOMMENDATION_ID:Ljava/lang/String; = "recommendationId"

.field private static final COLUMN_REPORTING_ADAM_ID:Ljava/lang/String; = "reportingAdamId"

.field private static final COLUMN_STATION_HASH:Ljava/lang/String; = "stationHash"

.field private static final COLUMN_STATION_ID:Ljava/lang/String; = "stationId"

.field private static final COLUMN_STOREFRONT_ID:Ljava/lang/String; = "storeFrontId"

.field private static final COLUMN_SUBSCRIPTION_ENABLED:Ljava/lang/String; = "subscriptionEnabled"

.field private static final COLUMN_TIMED_METADATA:Ljava/lang/String; = "timedMetadata"

.field private static final COLUMN_TIMESTAMP:Ljava/lang/String; = "timestamp"

.field private static final COLUMN_TIME_ZONE_OFFSET:Ljava/lang/String; = "timeZoneOffset"

.field private static final COLUMN_TRACK_INFO:Ljava/lang/String; = "trackInfo"

.field private static final COLUMN_UNIVERSAL_ID:Ljava/lang/String; = "universalId"

.field private static final COLUMN_USER_PREF_LYRICS_SYLLABLE:Ljava/lang/String; = "userPreferenceLyricsSyllable"

.field private static final COLUMN_VOCAL_ATTENUATION_DURATION_MS:Ljava/lang/String; = "vocalAttenuationDurationMs"

.field private static final TABLE_NAME:Ljava/lang/String; = "pafevents"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
