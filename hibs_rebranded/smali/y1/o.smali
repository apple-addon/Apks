.class public final Ly1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA1/b$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly1/o$b;,
        Ly1/o$a;
    }
.end annotation


# static fields
.field public static final g:Ly1/o$b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final h:Ljava/lang/String; = "%s/%s (%s; build:%s; Android %s) AliyunpanSDK/%s"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public final a:Landroid/content/Context;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Ly1/u;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Ly1/q;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final e:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final f:Lac/D;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ly1/o$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ly1/o$b;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ly1/o;->g:Ly1/o$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ly1/u;Ly1/q;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ly1/o;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Ly1/o;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Ly1/o;->c:Ly1/u;

    .line 6
    iput-object p4, p0, Ly1/o;->d:Ly1/q;

    .line 7
    iput-object p5, p0, Ly1/o;->e:Ljava/lang/String;

    .line 8
    new-instance p1, Ly1/o$c;

    invoke-direct {p1, p0}, Ly1/o$c;-><init>(Ly1/o;)V

    invoke-static {p1}, Lac/E;->c(Lyc/a;)Lac/D;

    move-result-object p1

    iput-object p1, p0, Ly1/o;->f:Lac/D;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;Ly1/u;Ly1/q;Ljava/lang/String;Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Ly1/o;-><init>(Landroid/content/Context;Ljava/lang/String;Ly1/u;Ly1/q;Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic c(Ly1/o;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly1/o;->i()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Ly1/o;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly1/o;->j()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o;->d:Ly1/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/q;->f()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly1/o;->l()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final e()Landroid/content/Context;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Ly1/q;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o;->d:Ly1/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "1"

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "0.1.7"

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Ly1/u;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o;->c:Ly1/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly1/o;->f:Lac/D;

    .line 2
    .line 3
    invoke-interface {v0}, Lac/D;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0
.end method
