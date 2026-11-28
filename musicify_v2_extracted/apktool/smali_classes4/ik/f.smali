.class public final Lik/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lik/c;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lik/c;

    .line 2
    .line 3
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v2, v1

    .line 7
    move-object v3, v1

    .line 8
    move-object v4, v1

    .line 9
    move-object v5, v1

    .line 10
    invoke-direct/range {v0 .. v6}, Lik/c;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Z)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lik/f;->a:Lik/c;

    .line 14
    .line 15
    return-void
.end method
