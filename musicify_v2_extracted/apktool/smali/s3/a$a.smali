.class public final Ls3/a$a;
.super Ls3/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final b:Ls3/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ls3/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ls3/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ls3/a$a;->b:Ls3/a$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ls3/a$b;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ls3/a$b<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method
