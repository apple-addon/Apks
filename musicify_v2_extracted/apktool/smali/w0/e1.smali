.class public final synthetic Lw0/e1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Lui/f;

.field public final synthetic e:Lw0/Z3;

.field public final synthetic f:Ljava/util/Locale;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lui/f;Lw0/Z3;Ljava/util/Locale;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/e1;->a:Ljava/lang/Long;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/e1;->b:Ljava/lang/Long;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/e1;->c:Ljava/lang/Long;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/e1;->d:Lui/f;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/e1;->e:Lw0/Z3;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/e1;->f:Ljava/util/Locale;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    new-instance v0, Lw0/p1;

    .line 2
    .line 3
    iget-object v6, p0, Lw0/e1;->e:Lw0/Z3;

    .line 4
    .line 5
    iget-object v7, p0, Lw0/e1;->f:Ljava/util/Locale;

    .line 6
    .line 7
    iget-object v1, p0, Lw0/e1;->a:Ljava/lang/Long;

    .line 8
    .line 9
    iget-object v2, p0, Lw0/e1;->b:Ljava/lang/Long;

    .line 10
    .line 11
    iget-object v3, p0, Lw0/e1;->c:Ljava/lang/Long;

    .line 12
    .line 13
    iget-object v4, p0, Lw0/e1;->d:Lui/f;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, Lw0/p1;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lui/f;ILw0/Z3;Ljava/util/Locale;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
