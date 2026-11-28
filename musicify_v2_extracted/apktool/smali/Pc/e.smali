.class public final LPc/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/e$d;,
        LPc/e$a;,
        LPc/e$b;,
        LPc/e$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DataT:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LOc/r<",
        "Landroid/net/Uri;",
        "TDataT;>;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LOc/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/r<",
            "Ljava/io/File;",
            "TDataT;>;"
        }
    .end annotation
.end field

.field public final c:LOc/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/r<",
            "Landroid/net/Uri;",
            "TDataT;>;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TDataT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;LOc/r;LOc/r;Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LOc/r<",
            "Ljava/io/File;",
            "TDataT;>;",
            "LOc/r<",
            "Landroid/net/Uri;",
            "TDataT;>;",
            "Ljava/lang/Class<",
            "TDataT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LPc/e;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, LPc/e;->b:LOc/r;

    .line 11
    .line 12
    iput-object p3, p0, LPc/e;->c:LOc/r;

    .line 13
    .line 14
    iput-object p4, p0, LPc/e;->d:Ljava/lang/Class;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-static {p1}, LD1/v;->g(Landroid/net/Uri;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 10

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Landroid/net/Uri;

    .line 3
    .line 4
    new-instance p1, LOc/r$a;

    .line 5
    .line 6
    new-instance v9, Ldd/d;

    .line 7
    .line 8
    invoke-direct {v9, v4}, Ldd/d;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LPc/e$d;

    .line 12
    .line 13
    iget-object v3, p0, LPc/e;->c:LOc/r;

    .line 14
    .line 15
    iget-object v8, p0, LPc/e;->d:Ljava/lang/Class;

    .line 16
    .line 17
    iget-object v1, p0, LPc/e;->a:Landroid/content/Context;

    .line 18
    .line 19
    iget-object v2, p0, LPc/e;->b:LOc/r;

    .line 20
    .line 21
    move v5, p2

    .line 22
    move v6, p3

    .line 23
    move-object v7, p4

    .line 24
    invoke-direct/range {v0 .. v8}, LPc/e$d;-><init>(Landroid/content/Context;LOc/r;LOc/r;Landroid/net/Uri;IILIc/i;Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p1, v9, v0}, LOc/r$a;-><init>(LIc/f;Lcom/bumptech/glide/load/data/d;)V

    .line 28
    .line 29
    .line 30
    return-object p1
.end method
