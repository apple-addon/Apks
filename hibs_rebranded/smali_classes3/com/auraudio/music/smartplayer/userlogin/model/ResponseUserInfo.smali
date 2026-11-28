.class public Lcom/auraudio/music/smartplayer/userlogin/model/ResponseUserInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public activate:Z

.field public audioDeviceList:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation
.end field

.field public email:Ljava/lang/String;

.field public name:Ljava/lang/String;

.field public phoneList:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPhone;",
            ">;"
        }
    .end annotation
.end field

.field public pwd:Ljava/lang/String;

.field public registerTime:Ljava/lang/String;

.field public sex:Ljava/lang/Integer;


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
