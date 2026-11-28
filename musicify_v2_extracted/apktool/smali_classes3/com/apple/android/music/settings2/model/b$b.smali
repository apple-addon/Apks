.class public abstract Lcom/apple/android/music/settings2/model/b$b;
.super Lcom/apple/android/music/settings2/model/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/b$b$a;,
        Lcom/apple/android/music/settings2/model/b$b$b;,
        Lcom/apple/android/music/settings2/model/b$b$c;,
        Lcom/apple/android/music/settings2/model/b$b$d;,
        Lcom/apple/android/music/settings2/model/b$b$e;,
        Lcom/apple/android/music/settings2/model/b$b$f;,
        Lcom/apple/android/music/settings2/model/b$b$g;,
        Lcom/apple/android/music/settings2/model/b$b$h;,
        Lcom/apple/android/music/settings2/model/b$b$i;,
        Lcom/apple/android/music/settings2/model/b$b$j;
    }
.end annotation


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b;->a:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b;->a:Z

    .line 2
    .line 3
    return p0
.end method
