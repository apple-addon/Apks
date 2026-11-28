.class public Lcom/apple/android/music/model/notifications/InappNotificationsDB$InappNotificationsEntry;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/provider/BaseColumns;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/notifications/InappNotificationsDB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InappNotificationsEntry"
.end annotation


# static fields
.field public static final COLUMN_NAME_BANNERID:Ljava/lang/String; = "bannerId"

.field public static final COLUMN_NAME_BANNER_CLICKED:Ljava/lang/String; = "banner_clicked"

.field public static final COLUMN_NAME_BANNER_SET_ID:Ljava/lang/String; = "banner_set_id"

.field public static final COLUMN_NAME_BUNDLEID:Ljava/lang/String; = "bundleId"

.field public static final COLUMN_NAME_COMMAND:Ljava/lang/String; = "command"

.field public static final COLUMN_NAME_COMMAND_MESSAGETYPE:Ljava/lang/String; = "command_message_type"

.field public static final COLUMN_NAME_COMMAND_MESSAGE_PRIORITY:Ljava/lang/String; = "command_message_priority"

.field public static final COLUMN_NAME_CURRENTUSAGECOUNT:Ljava/lang/String; = "currentUsageCount"

.field public static final COLUMN_NAME_EXPIRES_AT:Ljava/lang/String; = "notAfter"

.field public static final COLUMN_NAME_MAXUSAGECOUNT:Ljava/lang/String; = "maxUsageCount"

.field public static final COLUMN_NAME_SERIALNUMBER:Ljava/lang/String; = "serialNumber"

.field public static final COLUMN_NAME_STARTS_AT:Ljava/lang/String; = "notBefore"

.field public static final COLUMN_NAME_TARGET:Ljava/lang/String; = "target"

.field public static final COLUMN_NAME_TEMPLATE:Ljava/lang/String; = "template"

.field public static final COLUMN_NAME_TEMPLATE_PARAMETERS:Ljava/lang/String; = "parameters"

.field public static final TABLE_NAME:Ljava/lang/String; = "inapp_notifications"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
