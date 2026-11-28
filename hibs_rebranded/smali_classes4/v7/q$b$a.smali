.class public Lv7/q$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/q$b;->a(Ljava/lang/Exception;Lr7/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/A;

.field public final synthetic b:Lv7/q$b;


# direct methods
.method public constructor <init>(Lv7/q$b;Lr7/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/q$b$a;->b:Lv7/q$b;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/q$b$a;->a:Lr7/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lv7/q$b$a;->b:Lv7/q$b;

    .line 4
    .line 5
    iget-object v0, v0, Lv7/q$b;->a:Ls7/b;

    .line 6
    .line 7
    iget-object v1, p0, Lv7/q$b$a;->a:Lr7/A;

    .line 8
    .line 9
    invoke-interface {v0, p1, v1}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Lr7/T;

    .line 14
    .line 15
    invoke-direct {p1}, Lr7/T;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v0, Lv7/q$b$a$a;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lv7/q$b$a$a;-><init>(Lv7/q$b$a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lr7/T;->b(Lr7/T$a;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lv7/q$b$a;->a:Lr7/A;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lr7/I;->m(Ls7/d;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lv7/q$b$a;->a:Lr7/A;

    .line 32
    .line 33
    new-instance v0, Lv7/q$b$a$b;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lv7/q$b$a$b;-><init>(Lv7/q$b$a;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
