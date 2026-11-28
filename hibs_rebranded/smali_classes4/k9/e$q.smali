.class public Lk9/e$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->hasNewMessages()Z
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
    iput-object p1, p0, Lk9/e$q;->a:Lk9/e;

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
    iget-object v0, p0, Lk9/e$q;->a:Lk9/e;

    .line 2
    .line 3
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {p1, v1, v0}, Ll9/i;->l0(Ljava/lang/String;Ljava/lang/String;)[Ll9/n;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p1, p1, v0

    .line 15
    .line 16
    iget p1, p1, Ll9/n;->e:I

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_1
    iget-object p1, p0, Lk9/e$q;->a:Lk9/e;

    .line 31
    .line 32
    invoke-static {p1}, Lk9/e;->b(Lk9/e;)Ll9/v;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget p1, p1, Ll9/v;->c:I

    .line 37
    .line 38
    if-lez p1, :cond_2

    .line 39
    .line 40
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    return-object p1

    .line 43
    :cond_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-object p1
.end method
