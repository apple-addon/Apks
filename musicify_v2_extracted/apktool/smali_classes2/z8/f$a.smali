.class public Lz8/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz8/f$a$a;
    }
.end annotation


# instance fields
.field public final a:Lz8/f$a$a;

.field public final b:LH8/b;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lz8/f$a$a;LH8/b;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lz8/f$a;->a:Lz8/f$a$a;

    .line 10
    .line 11
    iput-object p2, p0, Lz8/f$a;->b:LH8/b;

    .line 12
    .line 13
    iput-object p3, p0, Lz8/f$a;->c:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method
