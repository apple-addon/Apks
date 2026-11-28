.class public final LH1/i$a;
.super Landroidx/emoji2/text/c$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH1/i;->a()Lz0/D1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lz0/C0;

.field public final synthetic b:LH1/i;


# direct methods
.method public constructor <init>(Lz0/C0;LH1/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH1/i$a;->a:Lz0/C0;

    .line 2
    .line 3
    iput-object p2, p0, LH1/i$a;->b:LH1/i;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/emoji2/text/c$e;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, LH1/l;->a:LH1/m;

    .line 2
    .line 3
    iget-object p0, p0, LH1/i$a;->b:LH1/i;

    .line 4
    .line 5
    iput-object v0, p0, LH1/i;->a:Lz0/D1;

    .line 6
    .line 7
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object v1, p0, LH1/i$a;->a:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LH1/m;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {v0, v1}, LH1/m;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LH1/i$a;->b:LH1/i;

    .line 15
    .line 16
    iput-object v0, p0, LH1/i;->a:Lz0/D1;

    .line 17
    .line 18
    return-void
.end method
