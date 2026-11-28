.class public final synthetic Lׅ/j21;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:[Z

.field public final synthetic B:Lׅ/n21;

.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic x:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lׅ/n21;[ZLandroid/net/Uri;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/j21;->B:Lׅ/n21;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/j21;->A:[Z

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/j21;->X:Landroid/net/Uri;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/j21;->x:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 9

    .line 1
    new-instance v0, Lׅ/su1;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/su1;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lׅ/j21;->B:Lׅ/n21;

    .line 7
    .line 8
    iget-object v1, p2, Lׅ/n21;->B:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string v2, "__AAProvider"

    .line 15
    .line 16
    invoke-virtual {p2, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.bitmaps.AAProvider"

    .line 21
    .line 22
    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    check-cast p2, Lׅ/i;

    .line 26
    .line 27
    invoke-virtual {p2}, Lׅ/i;->А()V

    .line 28
    .line 29
    .line 30
    iput-object p2, v0, Lׅ/su1;->В:Lׅ/i;

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    iget-object v2, p0, Lׅ/j21;->A:[Z

    .line 34
    .line 35
    aget-boolean v4, v2, p2

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    aget-boolean v5, v2, p2

    .line 39
    .line 40
    const/4 p2, 0x2

    .line 41
    aget-boolean v6, v2, p2

    .line 42
    .line 43
    new-instance v8, Lׅ/pi;

    .line 44
    .line 45
    const/4 p2, 0x4

    .line 46
    invoke-direct {v8, v0, p2, p1}, Lׅ/pi;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lׅ/j21;->X:Landroid/net/Uri;

    .line 50
    .line 51
    iget-object v3, p0, Lׅ/j21;->x:Ljava/lang/String;

    .line 52
    .line 53
    const/4 v7, 0x1

    .line 54
    invoke-virtual/range {v0 .. v8}, Lׅ/su1;->B(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
