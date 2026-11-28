.class public final Li0/j;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/T;

.field public static final b:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LO/H;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LO/H;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/T;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Li0/j;->a:Lz0/T;

    .line 13
    .line 14
    new-instance v0, LO/H;

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    invoke-direct {v0, v1}, LO/H;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lz0/T;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Li0/j;->b:Lz0/T;

    .line 26
    .line 27
    return-void
.end method
