.class public final Lb0/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;

.field public static final b:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LUa/S;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, LUa/S;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lb0/i;->a:Lz0/T;

    .line 13
    .line 14
    sget-object v0, Lb0/i$a;->a:Lb0/i$a;

    .line 15
    .line 16
    new-instance v1, Lz0/T;

    .line 17
    .line 18
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lb0/i;->b:Lz0/T;

    .line 22
    .line 23
    return-void
.end method
