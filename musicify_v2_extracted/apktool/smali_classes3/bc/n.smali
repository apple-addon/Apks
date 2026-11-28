.class public final Lbc/n;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lbc/l;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Lbc/l;

    .line 2
    .line 3
    sget-object v1, Lbc/m;->a:Lbc/l;

    .line 4
    .line 5
    sget-object v2, Lbc/n$a;->a:Lbc/n$a;

    .line 6
    .line 7
    const/16 v3, 0x14

    .line 8
    .line 9
    int-to-float v3, v3

    .line 10
    move v4, v3

    .line 11
    new-instance v3, LO1/f;

    .line 12
    .line 13
    invoke-direct {v3, v4}, LO1/f;-><init>(F)V

    .line 14
    .line 15
    .line 16
    const/16 v4, 0xc

    .line 17
    .line 18
    int-to-float v4, v4

    .line 19
    move v5, v4

    .line 20
    new-instance v4, LO1/f;

    .line 21
    .line 22
    invoke-direct {v4, v5}, LO1/f;-><init>(F)V

    .line 23
    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    const/16 v13, -0x10

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v14, 0x1

    .line 36
    invoke-direct/range {v0 .. v14}, Lbc/l;-><init>(Lbc/l;Loi/q;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;Lbc/z;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lbc/n;->a:Lbc/l;

    .line 40
    .line 41
    return-void
.end method
