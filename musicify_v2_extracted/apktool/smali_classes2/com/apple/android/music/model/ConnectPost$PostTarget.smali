.class public Lcom/apple/android/music/model/ConnectPost$PostTarget;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/ConnectPost;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PostTarget"
.end annotation


# instance fields
.field private id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "id"
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/model/ConnectPost;

.field protected type:I
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/ContentTypeAdapter;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/ConnectPost;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ConnectPost$PostTarget;->this$0:Lcom/apple/android/music/model/ConnectPost;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ConnectPost$PostTarget;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/model/ConnectPost$PostTarget;->type:I

    .line 2
    .line 3
    return p0
.end method
