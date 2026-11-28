.class public Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public name:Ljava/lang/String;

.field public pid:Ljava/lang/String;

.field public version:Ljava/lang/String;

.field public vid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;->vid:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;->pid:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;->name:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;->version:Ljava/lang/String;

    return-void
.end method
