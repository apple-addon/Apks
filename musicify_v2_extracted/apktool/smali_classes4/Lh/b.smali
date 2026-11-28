.class public final LLh/b;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLh/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lde/f;"
    }
.end annotation


# instance fields
.field public final b:LLh/c;

.field public final c:LFh/a$e;

.field public final d:LFh/a$e;

.field public final e:LFh/a$e;

.field public final f:LO7/f;

.field public final g:LFh/a$d;

.field public final h:LFh/a$e;

.field public final j:LFh/a$f;

.field public final k:LFh/a$d;


# direct methods
.method public constructor <init>(LLh/c;LO7/f;)V
    .locals 4

    .line 1
    sget-object v0, LFh/a;->d:LFh/a$e;

    .line 2
    .line 3
    sget-object v1, LFh/a;->c:LFh/a$d;

    .line 4
    .line 5
    sget-object v2, LFh/a;->f:LFh/a$f;

    .line 6
    .line 7
    const/4 v3, 0x6

    .line 8
    invoke-direct {p0, v3}, Lde/f;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LLh/b;->b:LLh/c;

    .line 12
    .line 13
    iput-object v0, p0, LLh/b;->c:LFh/a$e;

    .line 14
    .line 15
    iput-object v0, p0, LLh/b;->d:LFh/a$e;

    .line 16
    .line 17
    iput-object v0, p0, LLh/b;->e:LFh/a$e;

    .line 18
    .line 19
    iput-object p2, p0, LLh/b;->f:LO7/f;

    .line 20
    .line 21
    iput-object v1, p0, LLh/b;->g:LFh/a$d;

    .line 22
    .line 23
    iput-object v0, p0, LLh/b;->h:LFh/a$e;

    .line 24
    .line 25
    iput-object v2, p0, LLh/b;->j:LFh/a$f;

    .line 26
    .line 27
    iput-object v1, p0, LLh/b;->k:LFh/a$d;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a1()I
    .locals 0

    .line 1
    iget-object p0, p0, LLh/b;->b:LLh/c;

    .line 2
    .line 3
    iget-object p0, p0, LLh/c;->b:LLh/a;

    .line 4
    .line 5
    iget p0, p0, LLh/a;->c:I

    .line 6
    .line 7
    return p0
.end method
