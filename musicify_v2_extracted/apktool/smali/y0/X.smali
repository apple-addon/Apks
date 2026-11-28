.class public final Ly0/X;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz1/X;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    new-instance v15, LK1/f;

    .line 2
    .line 3
    sget v0, LK1/f$a;->b:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v15, v0, v1, v1}, LK1/f;-><init>(FII)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lz1/X;->d:Lz1/X;

    .line 10
    .line 11
    sget-object v14, Lx0/U;->a:Lz1/D;

    .line 12
    .line 13
    const-wide/16 v12, 0x0

    .line 14
    .line 15
    const/16 v16, 0x0

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    const-wide/16 v4, 0x0

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const-wide/16 v8, 0x0

    .line 24
    .line 25
    const/4 v10, 0x0

    .line 26
    const/4 v11, 0x0

    .line 27
    const v17, 0xe7ffff

    .line 28
    .line 29
    .line 30
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Ly0/X;->a:Lz1/X;

    .line 35
    .line 36
    return-void
.end method
