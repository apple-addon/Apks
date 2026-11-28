.class public final Lm1/B0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/A0;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lm1/T0;

.field public final c:Lm1/r;

.field public final d:Lm1/T0;

.field public final e:Lm1/r;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/B0;->a:Ljava/lang/String;

    .line 5
    .line 6
    new-instance p1, Lm1/T0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, v0}, Lm1/F0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lm1/B0;->b:Lm1/T0;

    .line 13
    .line 14
    new-instance p1, Lm1/r;

    .line 15
    .line 16
    invoke-direct {p1, v0}, Lm1/F0;-><init>(Loi/p;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lm1/B0;->c:Lm1/r;

    .line 20
    .line 21
    new-instance p1, Lm1/T0;

    .line 22
    .line 23
    invoke-direct {p1, v0}, Lm1/F0;-><init>(Loi/p;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lm1/B0;->d:Lm1/T0;

    .line 27
    .line 28
    new-instance p1, Lm1/r;

    .line 29
    .line 30
    invoke-direct {p1, v0}, Lm1/F0;-><init>(Loi/p;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lm1/B0;->e:Lm1/r;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final a()Lm1/T0;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/B0;->b:Lm1/T0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lm1/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/B0;->c:Lm1/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lm1/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/B0;->e:Lm1/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lm1/T0;
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/B0;->d:Lm1/T0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lm1/B0;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string p0, "RectRulers("

    .line 6
    .line 7
    const/16 v1, 0x29

    .line 8
    .line 9
    invoke-static {v1, p0, v0}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
