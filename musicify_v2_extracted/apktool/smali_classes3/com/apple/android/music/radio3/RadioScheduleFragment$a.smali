.class public final Lcom/apple/android/music/radio3/RadioScheduleFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio3/RadioScheduleFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio3/RadioScheduleFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$a;->a:Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/radio3/RadioScheduleFragment;->d:I

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$a;->b:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/apple/android/music/radio3/e;

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$a;->a:Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 37
    .line 38
    const/4 p2, 0x0

    .line 39
    invoke-virtual {p0, p1, v5, p2}, Lcom/apple/android/music/radio3/RadioScheduleFragment;->t1(Lcom/apple/android/music/radio3/e;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object v0, LBa/C;->a:LBa/C;

    .line 43
    .line 44
    const/16 v6, 0x6000

    .line 45
    .line 46
    const/16 v7, 0xf

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    const/4 v2, 0x0

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x0

    .line 52
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 53
    .line 54
    .line 55
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
