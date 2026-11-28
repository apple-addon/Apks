.class public abstract Lׅ/lh1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/ig1;
.implements Lׅ/og1;
.implements Lׅ/xf1;
.implements Lׅ/cg1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/ng1;


# static fields
.field public static final synthetic O:I


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lׅ/ae1;->E0()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final B0()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->g1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final H()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v5, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/ie;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final f()[I
    .locals 1

    .line 1
    sget-object v0, Lׅ/pl2;->X:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "rated_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final w0(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final о(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method
