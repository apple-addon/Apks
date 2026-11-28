.class final Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBRule;
.super Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/threeten/bp/zone/TzdbZoneRulesCompiler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "TZDBRule"
.end annotation


# instance fields
.field endYear:I

.field savingsAmount:I

.field startYear:I

.field text:Ljava/lang/String;

.field final synthetic this$0:Lorg/threeten/bp/zone/TzdbZoneRulesCompiler;


# direct methods
.method public constructor <init>(Lorg/threeten/bp/zone/TzdbZoneRulesCompiler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBRule;->this$0:Lorg/threeten/bp/zone/TzdbZoneRulesCompiler;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;-><init>(Lorg/threeten/bp/zone/TzdbZoneRulesCompiler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public addToBuilder(Lorg/threeten/bp/zone/ZoneRulesBuilder;)V
    .locals 11

    .line 1
    const/16 v0, 0x7d4

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->adjustToFowards(I)V

    .line 4
    .line 5
    .line 6
    iget v2, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBRule;->startYear:I

    .line 7
    .line 8
    iget v3, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBRule;->endYear:I

    .line 9
    .line 10
    iget-object v4, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->month:Lorg/threeten/bp/Month;

    .line 11
    .line 12
    iget v5, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->dayOfMonth:I

    .line 13
    .line 14
    iget-object v6, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->dayOfWeek:Lorg/threeten/bp/DayOfWeek;

    .line 15
    .line 16
    iget-object v7, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->time:Lorg/threeten/bp/LocalTime;

    .line 17
    .line 18
    iget-boolean v8, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->endOfDay:Z

    .line 19
    .line 20
    iget-object v9, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBMonthDayTime;->timeDefinition:Lorg/threeten/bp/zone/ZoneOffsetTransitionRule$TimeDefinition;

    .line 21
    .line 22
    iget v10, p0, Lorg/threeten/bp/zone/TzdbZoneRulesCompiler$TZDBRule;->savingsAmount:I

    .line 23
    .line 24
    move-object v1, p1

    .line 25
    invoke-virtual/range {v1 .. v10}, Lorg/threeten/bp/zone/ZoneRulesBuilder;->addRuleToWindow(IILorg/threeten/bp/Month;ILorg/threeten/bp/DayOfWeek;Lorg/threeten/bp/LocalTime;ZLorg/threeten/bp/zone/ZoneOffsetTransitionRule$TimeDefinition;I)Lorg/threeten/bp/zone/ZoneRulesBuilder;

    .line 26
    .line 27
    .line 28
    return-void
.end method
