.class public final Lׅ/ms;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/google/android/material/datepicker/y;

.field public final synthetic B:J


# direct methods
.method public constructor <init>(Lcom/google/android/material/datepicker/y;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ms;->A:Lcom/google/android/material/datepicker/y;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/ms;->B:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/ms;->A:Lcom/google/android/material/datepicker/y;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/material/datepicker/y;->B:Lcom/google/android/material/textfield/TextInputLayout;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/google/android/material/datepicker/y;->x:Ljava/lang/String;

    .line 6
    .line 7
    iget-wide v3, p0, Lׅ/ms;->B:J

    .line 8
    .line 9
    invoke-static {v3, v4}, Lׅ/rl1;->Н(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x1

    .line 14
    new-array v4, v4, [Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    aput-object v3, v4, v5

    .line 18
    .line 19
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Lcom/google/android/material/textfield/TextInputLayout;->p(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/google/android/material/datepicker/y;->В()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
