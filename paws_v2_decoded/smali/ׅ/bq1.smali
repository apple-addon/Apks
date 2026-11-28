.class public final synthetic Lׅ/bq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/String;

.field public final synthetic B:Lׅ/cq1;

.field public final synthetic X:Lcom/maxmpz/audioplayer/preference/ButtonPref;

.field public final synthetic x:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic y:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public synthetic constructor <init>(Lׅ/cq1;Ljava/lang/String;Lcom/maxmpz/audioplayer/preference/ButtonPref;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/bq1;->B:Lׅ/cq1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/bq1;->A:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/bq1;->X:Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/bq1;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/bq1;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    iget-object v0, p0, Lׅ/bq1;->B:Lׅ/cq1;

    .line 6
    .line 7
    iput-wide p1, v0, Lׅ/no1;->l:J

    .line 8
    .line 9
    sget-object p1, Lׅ/z10;->Н:Lׅ/z10;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lׅ/z10;->h()Lׅ/m20;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p0, Lׅ/bq1;->A:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Lׅ/l20;->K(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, v0, Lׅ/cq1;->E:Z

    .line 25
    .line 26
    new-instance p1, Lׅ/kk;

    .line 27
    .line 28
    const/4 p2, 0x5

    .line 29
    iget-object v1, p0, Lׅ/bq1;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 30
    .line 31
    iget-object v2, p0, Lׅ/bq1;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 32
    .line 33
    invoke-direct {p1, v0, v1, v2, p2}, Lׅ/kk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lׅ/bq1;->X:Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->animateRemoval(Lkotlin/jvm/functions/Function0;)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method
