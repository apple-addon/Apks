.class public final Lbc/q;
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
    sget-object v1, Lbc/p;->a:Lbc/l;

    .line 4
    .line 5
    sget-object v2, Lbc/q$a;->a:Lbc/q$a;

    .line 6
    .line 7
    const/16 v3, 0x22

    .line 8
    .line 9
    int-to-float v3, v3

    .line 10
    new-instance v9, LO1/f;

    .line 11
    .line 12
    invoke-direct {v9, v3}, LO1/f;-><init>(F)V

    .line 13
    .line 14
    .line 15
    new-instance v12, Lbc/z;

    .line 16
    .line 17
    const/4 v3, 0x3

    .line 18
    invoke-direct {v12, v3, v3}, Lbc/z;-><init>(II)V

    .line 19
    .line 20
    .line 21
    const/4 v11, 0x0

    .line 22
    const v13, -0x20800004

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v14, 0x1

    .line 33
    invoke-direct/range {v0 .. v14}, Lbc/l;-><init>(Lbc/l;Loi/q;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;LO1/f;Lbc/z;II)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lbc/q;->a:Lbc/l;

    .line 37
    .line 38
    return-void
.end method
