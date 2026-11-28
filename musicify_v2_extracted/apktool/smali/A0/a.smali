.class public final LA0/a;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final b:LA0/h;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, LA0/h;

    .line 6
    .line 7
    invoke-direct {v0}, LA0/h;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LA0/a;->b:LA0/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final h1(Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LA0/a;->b:LA0/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LA0/h;->i1(Lz0/c;Lz0/o1;LH0/o;LA0/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
