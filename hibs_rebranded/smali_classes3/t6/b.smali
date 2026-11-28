.class public Lt6/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "PcmRender"

.field public static b:Lt6/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lt6/b;->b:Lt6/a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()V
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt6/a;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static b(III)Z
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "audioCreate. rate = "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, ", bits="

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v1, ", channels="

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "PcmRender"

    .line 35
    .line 36
    invoke-static {v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v0, p0, p1, p2}, Lt6/a;->a(III)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 p0, 0x0

    .line 49
    :goto_0
    return p0
.end method

.method public static c()V
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt6/a;->g()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static d()V
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt6/a;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static e(I)V
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lt6/a;->d(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static f()V
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt6/a;->h()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static g()V
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt6/a;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static h()I
    .locals 1

    .line 1
    sget-object v0, Lt6/b;->b:Lt6/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt6/a;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
