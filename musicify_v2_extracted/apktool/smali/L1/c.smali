.class public final LL1/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LL1/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LL1/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LH0/h;

    .line 8
    .line 9
    const v2, -0x196a52c7    # -3.53414E23f

    .line 10
    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 14
    .line 15
    .line 16
    sput-object v1, LL1/c;->a:LH0/h;

    .line 17
    .line 18
    return-void
.end method
