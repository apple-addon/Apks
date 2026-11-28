.class public final LEa/q$a$a;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEa/q$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LEa/q$f;

.field public final synthetic b:LEa/q$a;


# direct methods
.method public constructor <init>(LEa/q$a;LEa/q$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LEa/q$a$a;->b:LEa/q$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LEa/q$a$a;->a:LEa/q$f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 2

    .line 1
    iget-object v0, p0, LEa/q$a$a;->a:LEa/q$f;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LEa/q$a$a;->a:LEa/q$f;

    .line 7
    .line 8
    iget-object v1, p0, LEa/q$a$a;->b:LEa/q$a;

    .line 9
    .line 10
    iget-object v1, v1, LEa/q$a;->a:Lja/J$c;

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, LEa/q$f;->a(Lja/J$c;Lja/f;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
