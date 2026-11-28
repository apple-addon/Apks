.class public final synthetic Lׅ/jd0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/md0;

.field public final synthetic X:I


# direct methods
.method public synthetic constructor <init>(Lׅ/md0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/jd0;->B:Lׅ/md0;

    .line 5
    .line 6
    iput p2, p0, Lׅ/jd0;->A:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/jd0;->X:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/jd0;->B:Lׅ/md0;

    .line 2
    .line 3
    iget v1, p0, Lׅ/jd0;->A:I

    .line 4
    .line 5
    iget v2, p0, Lׅ/jd0;->X:I

    .line 6
    .line 7
    :try_start_0
    iget-object v3, v0, Lׅ/md0;->f:Lׅ/ud0;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-virtual {v3, v1, v2, v4}, Lׅ/ud0;->Х(IIZ)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v1

    .line 15
    sget-object v2, Lׅ/t10;->x:Lׅ/t10;

    .line 16
    .line 17
    invoke-virtual {v0, v2, v2, v1}, Lׅ/md0;->В(Lׅ/t10;Lׅ/t10;Ljava/io/IOException;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 21
    .line 22
    return-object v0
.end method
