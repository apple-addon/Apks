.class public final Le1/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Le1/b;


# instance fields
.field public final a:Lz0/C0;


# direct methods
.method public constructor <init>(ILandroidx/compose/ui/platform/a$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance p2, Le1/a;

    .line 5
    .line 6
    invoke-direct {p2, p1}, Le1/a;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Le1/c;->a:Lz0/C0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, Le1/c;->a:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Le1/a;

    .line 8
    .line 9
    iget p0, p0, Le1/a;->a:I

    .line 10
    .line 11
    return p0
.end method
