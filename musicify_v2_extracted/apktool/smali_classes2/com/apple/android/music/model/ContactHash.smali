.class public Lcom/apple/android/music/model/ContactHash;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public fullHash:Ljava/lang/String;

.field public localContactId:Ljava/lang/String;

.field public partialHash:Ljava/lang/String;

.field public uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/model/ContactHash;->localContactId:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/model/ContactHash;->fullHash:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
