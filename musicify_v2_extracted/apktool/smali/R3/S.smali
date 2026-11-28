.class public final LR3/S;
.super LR3/o;
.source "MusicApp"


# static fields
.field public static final synthetic g:I


# instance fields
.field public final f:Lz3/w;


# direct methods
.method public constructor <init>(Lz3/M;Lz3/w;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LR3/o;-><init>(Lz3/M;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LR3/S;->f:Lz3/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final m(ILz3/M$d;J)Lz3/M$d;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, LR3/o;->m(ILz3/M$d;J)Lz3/M$d;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LR3/S;->f:Lz3/w;

    .line 5
    .line 6
    iput-object p0, p2, Lz3/M$d;->c:Lz3/w;

    .line 7
    .line 8
    iget-object p0, p0, Lz3/w;->b:Lz3/w$g;

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    iput-object p0, p2, Lz3/M$d;->b:Ljava/lang/Object;

    .line 12
    .line 13
    return-object p2
.end method
