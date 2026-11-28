.class public final Lye/a;
.super Lke/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lke/f<",
        "Lke/a$d$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final l:Lke/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lke/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lke/a;

    .line 7
    .line 8
    new-instance v2, LJe/U;

    .line 9
    .line 10
    invoke-direct {v2}, Lke/a$a;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v3, "Fido.FIDO2_API"

    .line 14
    .line 15
    invoke-direct {v1, v3, v2, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 16
    .line 17
    .line 18
    sput-object v1, Lye/a;->l:Lke/a;

    .line 19
    .line 20
    return-void
.end method
