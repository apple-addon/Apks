.class public final synthetic Lc0/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/content/pm/ResolveInfo;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/CharSequence;

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Landroid/content/pm/ResolveInfo;ZLjava/lang/CharSequence;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc0/c;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lc0/c;->b:Landroid/content/pm/ResolveInfo;

    .line 7
    .line 8
    iput-boolean p3, p0, Lc0/c;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lc0/c;->d:Ljava/lang/CharSequence;

    .line 11
    .line 12
    iput-wide p5, p0, Lc0/c;->e:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Le0/g;

    .line 2
    .line 3
    sget-object v0, Lc0/b;->b:Lc0/a;

    .line 4
    .line 5
    iget-boolean v1, p0, Lc0/c;->c:Z

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    new-instance v5, Lz1/W;

    .line 12
    .line 13
    iget-wide v1, p0, Lc0/c;->e:J

    .line 14
    .line 15
    invoke-direct {v5, v1, v2}, Lz1/W;-><init>(J)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lc0/c;->b:Landroid/content/pm/ResolveInfo;

    .line 19
    .line 20
    iget-object v4, p0, Lc0/c;->d:Ljava/lang/CharSequence;

    .line 21
    .line 22
    iget-object v1, p0, Lc0/c;->a:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual/range {v0 .. v5}, Lc0/a;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    invoke-interface {p1}, Le0/g;->close()V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
