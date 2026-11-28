.class public final Lqj/H$a;
.super Lqj/H;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqj/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final d:LYi/b;

.field public final e:Lqj/H$a;

.field public final f:Ldj/b;

.field public final g:LYi/b$c;

.field public final h:Z


# direct methods
.method public constructor <init>(LYi/b;Laj/c;Laj/g;LEi/b0;Lqj/H$a;)V
    .locals 1

    .line 1
    const-string v0, "classProto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2, p3, p4}, Lqj/H;-><init>(Laj/c;Laj/g;LEi/b0;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lqj/H$a;->d:LYi/b;

    .line 15
    .line 16
    iput-object p5, p0, Lqj/H$a;->e:Lqj/H$a;

    .line 17
    .line 18
    iget p3, p1, LYi/b;->e:I

    .line 19
    .line 20
    invoke-static {p2, p3}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iput-object p2, p0, Lqj/H$a;->f:Ldj/b;

    .line 25
    .line 26
    sget-object p2, Laj/b;->f:Laj/b$b;

    .line 27
    .line 28
    iget p3, p1, LYi/b;->d:I

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, LYi/b$c;

    .line 35
    .line 36
    if-nez p2, :cond_0

    .line 37
    .line 38
    sget-object p2, LYi/b$c;->CLASS:LYi/b$c;

    .line 39
    .line 40
    :cond_0
    iput-object p2, p0, Lqj/H$a;->g:LYi/b$c;

    .line 41
    .line 42
    sget-object p2, Laj/b;->g:Laj/b$a;

    .line 43
    .line 44
    iget p1, p1, LYi/b;->d:I

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput-boolean p1, p0, Lqj/H$a;->h:Z

    .line 55
    .line 56
    sget-object p0, Laj/b;->h:Laj/b$a;

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final a()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lqj/H$a;->f:Ldj/b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ldj/b;->a()Ldj/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
