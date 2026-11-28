.class public final Lyi/l$d;
.super Lyi/l;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyi/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Lyi/j$e;

.field public final b:Lyi/j$e;


# direct methods
.method public constructor <init>(Lyi/j$e;Lyi/j$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lyi/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/l$d;->a:Lyi/j$e;

    .line 5
    .line 6
    iput-object p2, p0, Lyi/l$d;->b:Lyi/j$e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/l$d;->a:Lyi/j$e;

    .line 2
    .line 3
    iget-object p0, p0, Lyi/j$e;->b:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method
