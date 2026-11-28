.class public final Lv6/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public final c:Lcom/apple/android/music/model/ArtworkVariantType;

.field public d:J

.field public e:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv6/a$a;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lv6/a$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p4, p0, Lv6/a$a;->d:J

    .line 9
    .line 10
    iput-object p3, p0, Lv6/a$a;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 11
    .line 12
    return-void
.end method
