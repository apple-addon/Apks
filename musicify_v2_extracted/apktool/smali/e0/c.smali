.class public final Le0/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final b:Le0/c;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Le0/c;

    .line 2
    .line 3
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Le0/c;-><init>(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Le0/c;->b:Le0/c;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Le0/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le0/c;->a:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object p0, p0, Le0/c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    const-string v0, "\n\t"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0x38

    .line 7
    .line 8
    invoke-static {p0, v0, v1, v2}, LQ1/a;->b(Ljava/util/List;Ljava/lang/String;LI/U0;I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "TextContextMenuData(components="

    .line 13
    .line 14
    const/16 v1, 0x29

    .line 15
    .line 16
    invoke-static {v1, v0, p0}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
