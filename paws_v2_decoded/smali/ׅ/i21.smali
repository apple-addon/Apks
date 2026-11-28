.class public final synthetic Lׅ/i21;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnMultiChoiceClickListener;


# instance fields
.field public final synthetic B:[Z

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>([ZI)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/i21;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/i21;->B:[Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;IZ)V
    .locals 1

    .line 1
    iget p1, p0, Lׅ/i21;->В:I

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/i21;->B:[Z

    .line 4
    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p1, Lcom/maxmpz/audioplayer/preference/TagsPreference;->o:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    aput-boolean p3, v0, p1

    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    aput-boolean p3, v0, p2

    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
