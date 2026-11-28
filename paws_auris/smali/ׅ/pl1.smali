.class public final Lׅ/pl1;
.super Lׅ/kd;
.source "_"


# static fields
.field public static final h:Lׅ/pl1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lׅ/pl1;

    .line 2
    .line 3
    const-string v1, "pa-unlock"

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    const v3, 0xf0d0147

    .line 8
    .line 9
    .line 10
    const-string v4, "rsIS"

    .line 11
    .line 12
    invoke-direct {v0, v3, v4, v2, v1}, Lׅ/kd;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/pl1;->h:Lׅ/pl1;

    .line 16
    .line 17
    return-void
.end method
