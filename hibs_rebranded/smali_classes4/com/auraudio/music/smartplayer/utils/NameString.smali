.class public Lcom/auraudio/music/smartplayer/utils/NameString;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static AUTO_MATCH:Ljava/lang/String; = "auto_match"

.field public static Configuration:Ljava/lang/String; = "CONFIGURATION_SYS"

.field public static Create_M3U_Playlist:Ljava/lang/String; = "CREATE_M3U_PLAYLIST"

.field public static DEFAULT_PIC_SHOW:Ljava/lang/String; = "DEFAULT_PIC_SHOW"

.field public static DOP:Ljava/lang/String; = "DOP"

.field public static DOP_OUTPUT:Ljava/lang/String; = "DOP_output"

.field public static DSD_AUDIO_VOLUME_LOCK:Ljava/lang/String; = "DSD_AUDIO_VOLUME_LOCK"

.field public static DSD_COMPENSATE:Ljava/lang/String; = "DSD_COMPENSATE"

.field public static FONT_SIZE_SETTINGS:Ljava/lang/String; = "font_size_settings"

.field public static Filter_file:Ljava/lang/String; = "FILTER_FILE"

.field public static GUIDE_2:Ljava/lang/String; = "GUIDE_2"

.field public static Limit_length:Ljava/lang/String; = "LIMIT_LENGTH"

.field public static Limit_size:Ljava/lang/String; = "LIMIT_SIZE"

.field public static NOTIFICATION_SET:Ljava/lang/String; = "notification_settings"

.field public static RESET_ALT:Ljava/lang/String; = "USB_RESET_ALT"

.field public static SONY_DATA:Ljava/lang/String; = "sony_mobile_data"

.field public static SYSTEM_APP:Ljava/lang/String; = "system_app"

.field public static Scan_appoint:Ljava/lang/String; = "SCAN_APPOINT"

.field public static UPDATE_APP:Ljava/lang/String; = "UPDATE_APP"

.field public static USB_AUDIO_WORK_MODE:Ljava/lang/String; = "usb_audio_work_mode"

.field public static USB_SAMPLE_BIT:Ljava/lang/String; = "USB_SAMPLE_BIT"

.field public static USB_SPEED:Ljava/lang/String; = "USB_SPEED"

.field public static album_skip:Ljava/lang/String; = "ALBUM_SKIP"

.field public static current_language:Ljava/lang/String; = "CURRENT_LANGUAGE"

.field public static drive_mode:Ljava/lang/String; = "DRIVE_MODE"

.field public static file_skip:Ljava/lang/String; = "FILE_SKIP"

.field public static isPlayLastSong:Ljava/lang/String; = "s_isPlayLastSong"

.field public static line_ctrl:Ljava/lang/String; = "LINECTRL"

.field public static synchronization_to_otg:Ljava/lang/String; = "SYNCHRONIZATION_TO_OTG"


# instance fields
.field public GUIDE_RIGHT_SCROLL:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "GUIDE_RIGHT_SCROLL"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/NameString;->GUIDE_RIGHT_SCROLL:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static getCharacterPosition(Ljava/lang/String;)I
    .locals 2

    .line 1
    const-string v0, "/"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    :cond_0
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    :cond_1
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->start()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method

.method public static getResoucesString(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    if-eqz p0, :cond_0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 2
    :cond_0
    const-string p0, ""

    return-object p0
.end method

.method public static getResoucesString(Landroid/content/Context;II)Ljava/lang/String;
    .locals 2

    if-eqz p0, :cond_0

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p0

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, p2, v1

    invoke-virtual {v0, p1, p2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    const-string p0, ""

    return-object p0
.end method

.method public static getemailname(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_1
    const-string v0, "@"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    return-object p0
.end method
