.class public final LV/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/r$a;


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "LV/x;",
            "Ljava/lang/Integer;",
            "LV/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LH0/h;


# direct methods
.method public constructor <init>(Loi/l;Loi/p;Loi/l;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/i;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LV/i;->b:Loi/p;

    .line 7
    .line 8
    iput-object p3, p0, LV/i;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, LV/i;->d:LH0/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final getKey()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LV/i;->a:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LV/i;->c:Loi/l;

    .line 2
    .line 3
    return-object p0
.end method
