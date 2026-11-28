.class public final LW/H$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public c:I

.field public d:LH0/h;

.field public final synthetic e:LW/H;


# direct methods
.method public constructor <init>(LW/H;ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/H$a;->e:LW/H;

    .line 5
    .line 6
    iput-object p3, p0, LW/H$a;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p4, p0, LW/H$a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    iput p2, p0, LW/H$a;->c:I

    .line 11
    .line 12
    return-void
.end method
