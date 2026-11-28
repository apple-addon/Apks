package com.apple.android.svgroupactivities.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/svgroupactivities/generated/GroupSessionParticipantProtobufKt$Dsl;", "", "block", "Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;", "groupSessionParticipantProtobuf", "(Loi/l;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;", "copy", "(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;Loi/l;)Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;", "SV_GroupActivities_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GroupSessionParticipantProtobufKtKt {
    public static final /* synthetic */ MRGroupSessions.GroupSessionParticipantProtobuf copy(MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf, l<? super GroupSessionParticipantProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(groupSessionParticipantProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        GroupSessionParticipantProtobufKt.Dsl.Companion companion = GroupSessionParticipantProtobufKt.Dsl.INSTANCE;
        MRGroupSessions.GroupSessionParticipantProtobuf.Builder builder = groupSessionParticipantProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        GroupSessionParticipantProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ MRGroupSessions.GroupSessionParticipantProtobuf groupSessionParticipantProtobuf(l<? super GroupSessionParticipantProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        GroupSessionParticipantProtobufKt.Dsl.Companion companion = GroupSessionParticipantProtobufKt.Dsl.INSTANCE;
        MRGroupSessions.GroupSessionParticipantProtobuf.Builder builderNewBuilder = MRGroupSessions.GroupSessionParticipantProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        GroupSessionParticipantProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
