.class public Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "CloudEntityChangeResult"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "mlcore::CloudEntityChangeResult"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult$CloudEntityChangeResult;->this$0:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaCloudEntityChangeResult;

    .line 2
    .line 3
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public native getCloudCommandID()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getEventType()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
