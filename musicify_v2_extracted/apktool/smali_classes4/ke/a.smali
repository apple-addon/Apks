.class public final Lke/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lke/a$a;,
        Lke/a$g;,
        Lke/a$f;,
        Lke/a$b;,
        Lke/a$c;,
        Lke/a$d;,
        Lke/a$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<O::",
        "Lke/a$d;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lke/a$a;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<C::",
            "Lke/a$f;",
            ">(",
            "Ljava/lang/String;",
            "Lke/a$a<",
            "TC;TO;>;",
            "Lke/a$g<",
            "TC;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lke/a;->b:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lke/a;->a:Lke/a$a;

    .line 7
    .line 8
    return-void
.end method
