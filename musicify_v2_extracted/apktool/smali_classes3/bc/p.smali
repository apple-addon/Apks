.class public final Lbc/p;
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
    sget-object v1, Lbc/o;->a:Lbc/l;

    .line 4
    .line 5
    sget-object v2, Lbc/p$a;->a:Lbc/p$a;

    .line 6
    .line 7
    const/16 v3, 0x22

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
    const/16 v4, 0x14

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
    new-instance v12, Lbc/z;

    .line 26
    .line 27
    const/4 v5, 0x3

    .line 28
    const/4 v6, 0x2

    .line 29
    invoke-direct {v12, v5, v6}, Lbc/z;-><init>(II)V

    .line 30
    .line 31
    .line 32
    const/4 v11, 0x0

    .line 33
    const v13, -0x20000020

    .line 34
    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v14, 0x0

    .line 43
    invoke-direct/range {v0 .. v14}, Lbc/l;-><init>(Lbc/l;Loi/q;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;Lbc/z;II)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lbc/p;->a:Lbc/l;

    .line 47
    .line 48
    return-void
.end method
