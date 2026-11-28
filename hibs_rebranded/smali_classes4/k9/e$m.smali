.class public Lk9/e$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->getSeparator()C
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lk9/e;


# direct methods
.method public constructor <init>(Lk9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/e$m;->a:Lk9/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ll9/i;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ll9/i;->j0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lk9/e$m;->a:Lk9/e;

    .line 10
    .line 11
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Ll9/i;->l0(Ljava/lang/String;Ljava/lang/String;)[Ll9/n;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    iget-object v0, p0, Lk9/e$m;->a:Lk9/e;

    .line 19
    .line 20
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Ll9/i;->l0(Ljava/lang/String;Ljava/lang/String;)[Ll9/n;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
