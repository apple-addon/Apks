.class public final LC9/b;
.super Ljava/lang/Exception;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC9/b$a;,
        LC9/b$b;
    }
.end annotation


# static fields
.field public static final Companion:LC9/b$b;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LC9/b$b;

    .line 2
    .line 3
    invoke-direct {v0}, LC9/b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LC9/b;->Companion:LC9/b$b;

    .line 7
    .line 8
    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;)V
    .locals 2

    and-int/lit8 v0, p1, 0x3

    const/4 v1, 0x3

    if-ne v1, v0, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    iput p2, p0, LC9/b;->a:I

    iput-object p3, p0, LC9/b;->b:Ljava/lang/String;

    return-void

    :cond_0
    sget-object p0, LC9/b$a;->a:LC9/b$a;

    invoke-virtual {p0}, LC9/b$a;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v1, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 2

    const-string v0, "errorBody"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "HTTP Error "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput p1, p0, LC9/b;->a:I

    iput-object p2, p0, LC9/b;->b:Ljava/lang/String;

    return-void
.end method
