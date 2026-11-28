.class public final LC1/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LC1/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ly1/o;)LC1/a;
    .locals 3
    .param p1    # Ly1/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LC1/a;

    .line 7
    .line 8
    sget-object v1, Ly1/n;->e:Ly1/n$a;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ly1/n$a;->a(Ly1/o;)Ly1/n;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1}, LC1/a;-><init>(Ly1/n;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Ly1/x;->a:Ly1/x;

    .line 18
    .line 19
    const-string v1, "AliyunpanClient-kt"

    .line 20
    .line 21
    const-string v2, "init"

    .line 22
    .line 23
    invoke-virtual {p1, v1, v2}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method
