.class public Lx7/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx7/e;->d(Lv7/g$a;)Lu7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/g$a;

.field public final synthetic b:Lx7/e$f;

.field public final synthetic c:Lx7/e;


# direct methods
.method public constructor <init>(Lx7/e;Lv7/g$a;Lx7/e$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/e$a;->c:Lx7/e;

    .line 2
    .line 3
    iput-object p2, p0, Lx7/e$a;->a:Lv7/g$a;

    .line 4
    .line 5
    iput-object p3, p0, Lx7/e$a;->b:Lx7/e$f;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lx7/e$a;->a:Lv7/g$a;

    .line 2
    .line 3
    iget-object v0, v0, Lv7/g$a;->c:Ls7/b;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lx7/e$a;->b:Lx7/e$f;

    .line 7
    .line 8
    invoke-interface {v0, v1, v2}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lx7/e$a;->b:Lx7/e$f;

    .line 12
    .line 13
    invoke-virtual {v0}, Lx7/e$d;->P()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
