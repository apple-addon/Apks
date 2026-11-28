.class public final LLh/a;
.super Lde/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLh/a$a;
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
.field public final b:LIh/j;

.field public final c:I

.field public final d:I


# direct methods
.method public constructor <init>(LIh/j;II)V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LLh/a;->b:LIh/j;

    .line 6
    .line 7
    iput p2, p0, LLh/a;->c:I

    .line 8
    .line 9
    iput p3, p0, LLh/a;->d:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a1()I
    .locals 0

    .line 1
    iget p0, p0, LLh/a;->c:I

    .line 2
    .line 3
    return p0
.end method
