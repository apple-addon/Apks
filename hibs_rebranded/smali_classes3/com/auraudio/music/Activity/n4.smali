.class public final synthetic Lcom/auraudio/music/Activity/n4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/n4;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/n4;->a:Lcom/auraudio/music/Activity/UsbHidActivity;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/Activity/UsbHidActivity;->G3(Lcom/auraudio/music/Activity/UsbHidActivity;Landroid/widget/CompoundButton;Z)V

    return-void
.end method
