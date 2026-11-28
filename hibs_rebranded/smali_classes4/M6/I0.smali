.class public final synthetic LM6/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:LM6/K0;

.field public final synthetic b:LM6/K0$n;


# direct methods
.method public synthetic constructor <init>(LM6/K0;LM6/K0$n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/I0;->a:LM6/K0;

    .line 5
    .line 6
    iput-object p2, p0, LM6/I0;->b:LM6/K0$n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/I0;->a:LM6/K0;

    .line 2
    .line 3
    iget-object v1, p0, LM6/I0;->b:LM6/K0$n;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2}, LM6/K0;->A1(LM6/K0;LM6/K0$n;Landroid/widget/CompoundButton;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
