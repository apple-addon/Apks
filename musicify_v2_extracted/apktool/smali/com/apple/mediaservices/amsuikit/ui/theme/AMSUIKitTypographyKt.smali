.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypographyKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\"\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lz1/X;",
        "tall",
        "(Lz1/X;)Lz1/X;",
        "short",
        "emphasized",
        "",
        "factor",
        "scale",
        "(Lz1/X;F)Lz1/X;",
        "",
        "SHORT_LEADING_DELTA",
        "I",
        "TALL_LEADING_DELTA",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final SHORT_LEADING_DELTA:I = -0x2

.field private static final TALL_LEADING_DELTA:I = 0x2


# direct methods
.method public static final emphasized(Lz1/X;)Lz1/X;
    .locals 18

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v6, LD1/p;->f:LD1/p;

    .line 9
    .line 10
    const/4 v15, 0x0

    .line 11
    const/16 v16, 0x0

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    const-wide/16 v4, 0x0

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const-wide/16 v8, 0x0

    .line 19
    .line 20
    const/4 v10, 0x0

    .line 21
    const/4 v11, 0x0

    .line 22
    const-wide/16 v12, 0x0

    .line 23
    .line 24
    const/4 v14, 0x0

    .line 25
    const v17, 0xfffffb

    .line 26
    .line 27
    .line 28
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public static final scale(Lz1/X;F)Lz1/X;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lz1/X;->a:Lz1/L;

    .line 9
    .line 10
    iget-wide v2, v0, Lz1/L;->b:J

    .line 11
    .line 12
    invoke-static {v2, v3}, LO1/q;->g(J)V

    .line 13
    .line 14
    .line 15
    const-wide v4, 0xff00000000L

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    and-long v6, v2, v4

    .line 21
    .line 22
    invoke-static {v2, v3}, LO1/p;->c(J)F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    mul-float v0, v0, p1

    .line 27
    .line 28
    invoke-static {v6, v7, v0}, LO1/q;->p(JF)J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    iget-object v0, v1, Lz1/X;->b:Lz1/y;

    .line 33
    .line 34
    iget-wide v6, v0, Lz1/y;->c:J

    .line 35
    .line 36
    invoke-static {v6, v7}, LO1/q;->g(J)V

    .line 37
    .line 38
    .line 39
    and-long/2addr v4, v6

    .line 40
    invoke-static {v6, v7}, LO1/p;->c(J)F

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    mul-float v0, v0, p1

    .line 45
    .line 46
    invoke-static {v4, v5, v0}, LO1/q;->p(JF)J

    .line 47
    .line 48
    .line 49
    move-result-wide v12

    .line 50
    const/4 v15, 0x0

    .line 51
    const/16 v16, 0x0

    .line 52
    .line 53
    move-wide v4, v2

    .line 54
    const-wide/16 v2, 0x0

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const-wide/16 v8, 0x0

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    const/4 v11, 0x0

    .line 62
    const/4 v14, 0x0

    .line 63
    const v17, 0xfdfffd

    .line 64
    .line 65
    .line 66
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0
.end method

.method public static final short(Lz1/X;)Lz1/X;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lz1/X;->b:Lz1/y;

    .line 9
    .line 10
    iget-wide v2, v0, Lz1/y;->c:J

    .line 11
    .line 12
    invoke-static {v2, v3}, LO1/p;->c(J)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, -0x2

    .line 17
    int-to-float v2, v2

    .line 18
    add-float/2addr v0, v2

    .line 19
    const-wide v2, 0x100000000L

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    invoke-static {v2, v3, v0}, LO1/q;->p(JF)J

    .line 25
    .line 26
    .line 27
    move-result-wide v12

    .line 28
    const/4 v15, 0x0

    .line 29
    const/16 v16, 0x0

    .line 30
    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    const-wide/16 v4, 0x0

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    const-wide/16 v8, 0x0

    .line 38
    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v11, 0x0

    .line 41
    const/4 v14, 0x0

    .line 42
    const v17, 0xfdffff

    .line 43
    .line 44
    .line 45
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method

.method public static final tall(Lz1/X;)Lz1/X;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, v1, Lz1/X;->b:Lz1/y;

    .line 9
    .line 10
    iget-wide v2, v0, Lz1/y;->c:J

    .line 11
    .line 12
    invoke-static {v2, v3}, LO1/p;->c(J)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x2

    .line 17
    int-to-float v2, v2

    .line 18
    add-float/2addr v0, v2

    .line 19
    const-wide v2, 0x100000000L

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    invoke-static {v2, v3, v0}, LO1/q;->p(JF)J

    .line 25
    .line 26
    .line 27
    move-result-wide v12

    .line 28
    const/4 v15, 0x0

    .line 29
    const/16 v16, 0x0

    .line 30
    .line 31
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    const-wide/16 v4, 0x0

    .line 34
    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    const-wide/16 v8, 0x0

    .line 38
    .line 39
    const/4 v10, 0x0

    .line 40
    const/4 v11, 0x0

    .line 41
    const/4 v14, 0x0

    .line 42
    const v17, 0xfdffff

    .line 43
    .line 44
    .line 45
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
