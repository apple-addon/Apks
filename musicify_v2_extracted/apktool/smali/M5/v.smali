.class public interface abstract LM5/v;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM5/v$a;
    }
.end annotation


# static fields
.field public static final a:LM5/v$a$c;

.field public static final b:LM5/v$a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LM5/v$a$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LM5/v;->a:LM5/v$a$c;

    .line 7
    .line 8
    new-instance v0, LM5/v$a$b;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LM5/v;->b:LM5/v$a$b;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract getResult()LZf/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LZf/q<",
            "LM5/v$a$c;",
            ">;"
        }
    .end annotation
.end method
