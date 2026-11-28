.class public Lv7/d$h;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d;->v(Lv7/m;Ljava/lang/String;Lv7/d$k;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu7/Y<",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic k:Lv7/d$l;

.field public final synthetic l:Ljava/io/OutputStream;

.field public final synthetic m:Ljava/io/File;

.field public final synthetic n:Lv7/d;


# direct methods
.method public constructor <init>(Lv7/d;Lv7/d$l;Ljava/io/OutputStream;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$h;->n:Lv7/d;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/d$h;->k:Lv7/d$l;

    .line 4
    .line 5
    iput-object p3, p0, Lv7/d$h;->l:Ljava/io/OutputStream;

    .line 6
    .line 7
    iput-object p4, p0, Lv7/d$h;->m:Ljava/io/File;

    .line 8
    .line 9
    invoke-direct {p0}, Lu7/Y;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public d()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lv7/d$h;->k:Lv7/d$l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lu7/Y;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lv7/n;

    .line 8
    .line 9
    new-instance v1, Ls7/d$a;

    .line 10
    .line 11
    invoke-direct {v1}, Ls7/d$a;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lr7/I;->m(Ls7/d;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lv7/d$h;->k:Lv7/d$l;

    .line 18
    .line 19
    invoke-virtual {v0}, Lu7/Y;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lv7/n;

    .line 24
    .line 25
    invoke-interface {v0}, Lr7/I;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    :catch_0
    :try_start_1
    iget-object v0, p0, Lv7/d$h;->l:Ljava/io/OutputStream;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    .line 33
    :catch_1
    iget-object v0, p0, Lv7/d$h;->m:Ljava/io/File;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 36
    .line 37
    .line 38
    return-void
.end method
