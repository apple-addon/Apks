.class public Lk9/e$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->G()V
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
    iput-object p1, p0, Lk9/e$j;->a:Lk9/e;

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
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e$j;->a:Lk9/e;

    .line 2
    .line 3
    invoke-static {v0}, Lk9/e;->c(Lk9/e;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ll9/i;->h0()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lk9/e$j;->a:Lk9/e;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-static {p1, v0}, Lk9/e;->d(Lk9/e;I)V

    .line 16
    .line 17
    .line 18
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    :try_start_0
    iget-object p1, p0, Lk9/e$j;->a:Lk9/e;

    .line 22
    .line 23
    iget-object p1, p1, Lk9/e;->l:Ljava/lang/Object;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    :catch_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    return-object p1
.end method
