.class public Lm7/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm7/c$a;
    }
.end annotation


# static fields
.field public static final g:Lm7/c$a;

.field public static final h:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Z

.field public final d:Z

.field public volatile e:Lm7/h;

.field public volatile f:Lm7/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lm7/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lm7/c;->g:Lm7/c$a;

    .line 7
    .line 8
    const-class v0, Lm7/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lm7/c;->h:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(IIZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lm7/c;->a:I

    .line 5
    .line 6
    iput p2, p0, Lm7/c;->b:I

    .line 7
    .line 8
    iput-boolean p3, p0, Lm7/c;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lm7/c;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()Lm7/d;
    .locals 1

    .line 1
    sget-object v0, Lm7/d;->l:[[I

    .line 2
    .line 3
    invoke-virtual {p0}, Lm7/c;->d()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Lm7/d$b;->a(Z)Lm7/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public b()I
    .locals 0

    .line 1
    iget p0, p0, Lm7/c;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final c()Lm7/d$a;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lm7/c;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lm7/c;->d()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lm7/c;->f:Lm7/e;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    iget v3, v2, Lm7/e;->a:I

    .line 14
    .line 15
    if-ne v3, v0, :cond_0

    .line 16
    .line 17
    iget-boolean v3, v2, Lm7/e;->b:Z

    .line 18
    .line 19
    if-ne v3, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-eqz v2, :cond_1

    .line 24
    .line 25
    iget-object p0, v2, Lm7/e;->c:Lm7/d$a;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object v2, Lm7/d;->l:[[I

    .line 29
    .line 30
    invoke-static {v1}, Lm7/d$b;->a(Z)Lm7/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-boolean v3, p0, Lm7/c;->d:Z

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    new-instance v4, Lm7/d$a;

    .line 40
    .line 41
    invoke-direct {v4, v0, v2, v1, v3}, Lm7/d$a;-><init>(ILm7/d;ZZ)V

    .line 42
    .line 43
    .line 44
    new-instance v2, Lm7/e;

    .line 45
    .line 46
    invoke-direct {v2, v0, v1, v4}, Lm7/e;-><init>(IZLm7/d$a;)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lm7/c;->f:Lm7/e;

    .line 50
    .line 51
    return-object v4
.end method

.method public final d()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lm7/c;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lm7/c;->e:Lm7/h;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    iget v3, v1, Lm7/h;->a:I

    .line 11
    .line 12
    if-ne v3, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v1, v2

    .line 16
    :goto_0
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-boolean p0, v1, Lm7/h;->b:Z

    .line 19
    .line 20
    return p0

    .line 21
    :cond_1
    sget-object v1, Lm7/c;->g:Lm7/c$a;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v2}, Lm7/c$a;->b(ILcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    new-instance v2, Lm7/h;

    .line 31
    .line 32
    invoke-direct {v2, v0, v1}, Lm7/h;-><init>(IZ)V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Lm7/c;->e:Lm7/h;

    .line 36
    .line 37
    return v1
.end method
